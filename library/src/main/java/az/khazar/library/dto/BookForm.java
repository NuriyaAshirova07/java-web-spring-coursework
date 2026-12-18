// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.dto;

import jakarta.validation.constraints.*;

public class BookForm {
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title is too long")
    private String title;
    @NotBlank(message = "Author is required")
    private String author;
    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "[0-9]{13}", message = "ISBN must have 13 digits")
    private String isbn;
    @Min(value = 1, message = "A book must have at least 1 page")
    private int pages;
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
    public CreateBookRequest toRequest() { return new CreateBookRequest(title, author, isbn, pages); }
}