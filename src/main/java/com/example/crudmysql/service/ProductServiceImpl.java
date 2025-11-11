package com.example.crudmysql.service;// ProductServiceImpl.java
import com.example.crudmysql.model.Product;
import com.example.crudmysql.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> getProductById(Integer id) {
        return productRepository.findById(id);
    }

    @Override
    public void deleteProductById(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProducts();
        }
        return productRepository.searchProducts(keyword.trim());
    }

    @Override
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> findByAuthor(String author) {
        return productRepository.findByAuthorContainingIgnoreCase(author);
    }

    @Override
    public List<Product> findByPublisher(String publisher) {
        return productRepository.findByPublisherContainingIgnoreCase(publisher);
    }

    @Override
    public Optional<Product> findByIsbn(String isbn) {
        return productRepository.findByIsbn(isbn);
    }

    @Override
    public List<Product> findByPriceRange(float minPrice, float maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public List<Product> findNewBooks(Integer year) {
        return productRepository.findByPublicationYearGreaterThanEqual(year);
    }

    @Override
    public List<Product> findAvailableBooks() {
        return productRepository.findByStockQuantityGreaterThan(0);
    }

    @Override
    public List<Product> findByCategories(List<String> categories) {
        return productRepository.findByCategoryIn(categories);
    }

    @Override
    public boolean updateStock(Integer productId, Integer quantity) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            if (product.getStockQuantity() >= quantity) {
                product.setStockQuantity(product.getStockQuantity() - quantity);
                productRepository.save(product);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<String> getAllCategories() {
        return productRepository.findAll().stream()
                .map(Product::getCategory)
                .filter(category -> category != null && !category.isEmpty())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
