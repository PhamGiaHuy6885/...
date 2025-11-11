package com.example.crudmysql.repository;

import com.example.crudmysql.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Spring Data JPA provides standard CRUD methods automatically

    // Tìm kiếm sách theo nhiều tiêu chí (tên, tác giả, nhà xuất bản, isbn, thể loại)
    @Query("SELECT p FROM Product p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.author) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.publisher) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.isbn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);

    // Tìm sách theo thể loại
    List<Product> findByCategory(String category);

    // Tìm sách theo tác giả
    List<Product> findByAuthorContainingIgnoreCase(String author);

    // Tìm sách theo nhà xuất bản
    List<Product> findByPublisherContainingIgnoreCase(String publisher);

    // Tìm sách theo ISBN
    Optional<Product> findByIsbn(String isbn);

    // Tìm sách theo khoảng giá
    List<Product> findByPriceBetween(float minPrice, float maxPrice);

    // Tìm sách mới xuất bản (theo năm)
    List<Product> findByPublicationYearGreaterThanEqual(Integer year);

    // Tìm sách còn trong kho
    List<Product> findByStockQuantityGreaterThan(Integer quantity);

    // Tìm sách theo nhiều thể loại
    List<Product> findByCategoryIn(List<String> categories);
}
