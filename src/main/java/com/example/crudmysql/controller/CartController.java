package com.example.crudmysql.controller;

import com.example.crudmysql.model.CartItem;
import com.example.crudmysql.model.Product;
import com.example.crudmysql.service.CartService;
import com.example.crudmysql.service.OrderService;
import com.example.crudmysql.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewCart(Model model, HttpSession session) {
        model.addAttribute("cartItems", cartService.getCartItems(session));
        model.addAttribute("total", cartService.getCartTotal(session));
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") Integer productId,
                          @RequestParam("quantity") int quantity,
                          HttpSession session,
                          RedirectAttributes ra) {
        Optional<Product> productOpt = productService.getProductById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            if (product.getStockQuantity() >= quantity) {
                cartService.addToCart(session, product, quantity);
                ra.addFlashAttribute("success", "Đã thêm sách vào giỏ hàng!");
            } else {
                ra.addFlashAttribute("error", "Số lượng sách trong kho không đủ!");
            }
        } else {
            ra.addFlashAttribute("error", "Không tìm thấy sách!");
        }
        return "redirect:/books";
    }

    @GetMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Integer productId,
                               HttpSession session,
                               RedirectAttributes ra) {
        cartService.removeFromCart(session, productId);
        ra.addFlashAttribute("success", "Đã xóa sách khỏi giỏ hàng!");
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart(HttpSession session, RedirectAttributes ra) {
        cartService.clearCart(session);
        ra.addFlashAttribute("success", "Đã xóa toàn bộ giỏ hàng!");
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam("productId") Integer productId,
                           @RequestParam("quantity") int quantity,
                           HttpSession session,
                           RedirectAttributes ra) {
        Optional<Product> productOpt = productService.getProductById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            if (product.getStockQuantity() >= quantity) {
                cartService.updateCartItemQuantity(session, productId, quantity);
                ra.addFlashAttribute("success", "Đã cập nhật số lượng!");
            } else {
                ra.addFlashAttribute("error", "Số lượng sách trong kho không đủ!");
            }
        }
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session,
                           @RequestParam(required = false) String customerName,
                           @RequestParam(required = false) String customerEmail,
                           @RequestParam(required = false) String customerPhone,
                           @RequestParam(required = false) String shippingAddress,
                           RedirectAttributes ra) {
        List<CartItem> cartItems = cartService.getCartItems(session);
        boolean success = true;

        // Kiểm tra số lượng tồn kho
        for (CartItem item : cartItems) {
            if (item.getQuantity() > item.getProduct().getStockQuantity()) {
                success = false;
                ra.addFlashAttribute("error",
                    "Sách '" + item.getProduct().getName() + "' không đủ số lượng trong kho!");
                break;
            }
        }

        if (success && !cartItems.isEmpty()) {
            // Create and persist the order
            orderService.createOrderFromCart(cartItems, customerName, customerEmail, customerPhone, shippingAddress);

            // Xóa giỏ hàng
            cartService.clearCart(session);

            ra.addFlashAttribute("success", "Đặt hàng thành công!");
            return "redirect:/books";
        }

        if (cartItems.isEmpty()) {
            ra.addFlashAttribute("error", "Giỏ hàng trống!");
        }

        return "redirect:/cart";
    }
}
