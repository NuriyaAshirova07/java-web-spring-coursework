// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "book", uniqueConstraints = @UniqueConstraint(columnNames = "isbn"))
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false)
    private String author;
    @Column(nullable = false, length = 13)
    private String isbn;
    @Column(nullable = false)
    private int pages;
    @Column(nullable = false)
    private boolean available = true;

    public Book() {}
    public Book(String title, String author, String isbn, int pages) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
        this.available = true;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPages() { return pages; }
    public boolean isAvailable() { return available; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setPages(int pages) { this.pages = pages; }
    public void setAvailable(boolean available) { this.available = available; }
}