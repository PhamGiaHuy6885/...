package com.example.crudmysql.controller;

import com.example.crudmysql.model.Product;
import com.example.crudmysql.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Calendar;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public String listBooks(Model model,
                          @RequestParam(required = false) String keyword,
                          @RequestParam(required = false) String category,
                          @RequestParam(required = false) String author,
                          @RequestParam(required = false) Float minPrice,
                          @RequestParam(required = false) Float maxPrice) {

        List<Product> books;
        if (keyword != null && !keyword.trim().isEmpty()) {
            books = productService.searchProducts(keyword);
        } else if (category != null && !category.isEmpty()) {
            books = productService.findByCategory(category);
        } else if (author != null && !author.isEmpty()) {
            books = productService.findByAuthor(author);
        } else if (minPrice != null && maxPrice != null) {
            books = productService.findByPriceRange(minPrice, maxPrice);
        } else {
            books = productService.getAllProducts();
        }

        model.addAttribute("books", books);
        model.addAttribute("categories", productService.getAllCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        return "book_list";
    }

    @GetMapping("/new")
    public String showNewBookForm(Model model) {
        model.addAttribute("book", new Product());
        model.addAttribute("categories", productService.getAllCategories());
        return "book_form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Product book, RedirectAttributes ra) {
        productService.saveProduct(book);
        ra.addFlashAttribute("success", "Sách đã được lưu thành công!");
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Optional<Product> book = productService.getProductById(id);
        if (book.isEmpty()) {
            ra.addFlashAttribute("error", "Không tìm thấy sách với ID: " + id);
            return "redirect:/books";
        }
        model.addAttribute("book", book.get());
        model.addAttribute("categories", productService.getAllCategories());
        return "book_form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Integer id, RedirectAttributes ra) {
        try {
            productService.deleteProductById(id);
            ra.addFlashAttribute("success", "Sách đã được xóa thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa sách này!");
        }
        return "redirect:/books";
    }

    @GetMapping("/detail/{id}")
    public String viewBookDetail(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        Optional<Product> book = productService.getProductById(id);
        if (book.isEmpty()) {
            ra.addFlashAttribute("error", "Không tìm thấy sách với ID: " + id);
            return "redirect:/books";
        }
        model.addAttribute("book", book.get());
        return "book_detail";
    }

    @GetMapping("/category/{category}")
    public String listBooksByCategory(@PathVariable String category, Model model) {
        model.addAttribute("books", productService.findByCategory(category));
        model.addAttribute("categories", productService.getAllCategories());
        model.addAttribute("selectedCategory", category);
        return "book_list";
    }

    @GetMapping("/author/{author}")
    public String listBooksByAuthor(@PathVariable String author, Model model) {
        model.addAttribute("books", productService.findByAuthor(author));
        model.addAttribute("categories", productService.getAllCategories());
        return "book_list";
    }

    @GetMapping("/new-releases")
    public String listNewReleases(Model model) {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        model.addAttribute("books", productService.findNewBooks(currentYear - 1));
        model.addAttribute("categories", productService.getAllCategories());
        return "book_list";
    }

    @GetMapping("/available")
    public String listAvailableBooks(Model model) {
        model.addAttribute("books", productService.findAvailableBooks());
        model.addAttribute("categories", productService.getAllCategories());
        return "book_list";
    }
}
