package com.example.crudmysql.service;// ProductService.java
import com.example.crudmysql.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();
    Product saveProduct(Product product);
    Optional<Product> getProductById(Integer id);
    void deleteProductById(Integer id);
    List<Product> searchProducts(String keyword);

    // Các phương thức mới cho sách
    List<Product> findByCategory(String category);
    List<Product> findByAuthor(String author);
    List<Product> findByPublisher(String publisher);
    Optional<Product> findByIsbn(String isbn);
    List<Product> findByPriceRange(float minPrice, float maxPrice);
    List<Product> findNewBooks(Integer year);
    List<Product> findAvailableBooks();
    List<Product> findByCategories(List<String> categories);

    // Phương thức kiểm tra và cập nhật kho
    boolean updateStock(Integer productId, Integer quantity);

    // Phương thức lấy các thể loại sách độc nhất
    List<String> getAllCategories();
}
