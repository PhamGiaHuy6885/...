package com.example.crudmysql.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; // Nếu dùng Spring Boot 3+
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table; // Đặt tên bảng nếu muốn khác với tên class


@Entity // Đánh dấu đây là một entity JPA
@Table(name = "books") // Tên bảng trong database (tuỳ chọn, nếu muốn tên khác 'product')
public class Product {
    @Id // Đánh dấu đây là khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng giá trị ID
    private Integer id;

    @Column(nullable = false)
    private String name; // Tên sách

    // New fields: brand and madein to match templates
    private String brand;
    private String madein;

    @Column(nullable = false)
    private String author; // Tác giả

    @Column(length = 13)
    private String isbn; // Mã ISBN

    @Column(nullable = false)
    private String publisher; // Nhà xuất bản

    @Column(length = 2000)
    private String description; // Mô tả sách

    @Column(nullable = false)
    private Integer pageCount; // Số trang

    @Column(nullable = false)
    private float price; // Giá bán

    @Column(name = "publication_year")
    private Integer publicationYear; // Năm xuất bản

    @Column(name = "stock_quantity")
    private Integer stockQuantity; // Số lượng trong kho

    private String category; // Thể loại sách

    @Column(name = "cover_image")
    private String coverImage; // URL ảnh bìa

    // --- Constructors ---
    public Product() {
        // Constructor mặc định là bắt buộc đối với JPA
    }

    public Product(String name, String brand, String madein, String author, String isbn, String publisher, String description, Integer pageCount, float price, Integer publicationYear, Integer stockQuantity, String category, String coverImage) {
        this.name = name;
        this.brand = brand;
        this.madein = madein;
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.description = description;
        this.pageCount = pageCount;
        this.price = price;
        this.publicationYear = publicationYear;
        this.stockQuantity = stockQuantity;
        this.category = category;
        this.coverImage = coverImage;
    }

    // --- Getters and Setters ---

    public Integer getId() {
        return id;
    }

    // Setter cho ID thường không cần thiết vì nó được tự động sinh ra
    // Tuy nhiên, trong một số trường hợp đặc biệt (như khi load dữ liệu từ DB), nó có thể cần.
    // Nếu bạn không muốn cho phép sửa ID, bạn có thể bỏ dòng này hoặc làm nó private.
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getMadein() {
        return madein;
    }

    public void setMadein(String madein) {
        this.madein = madein;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    // --- Optional: toString() method for easy debugging ---
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", madein='" + madein + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publisher='" + publisher + '\'' +
                ", description='" + description + '\'' +
                ", pageCount=" + pageCount +
                ", price=" + price +
                ", publicationYear=" + publicationYear +
                ", stockQuantity=" + stockQuantity +
                ", category='" + category + '\'' +
                ", coverImage='" + coverImage + '\'' +
                '}';
    }
}
