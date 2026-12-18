// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.dto;

import az.khazar.library.entity.Book;

public record BookDetails(Long id, String title, String author, String isbn, int pages, boolean available) {
    public static BookDetails from(Book book) {
        return new BookDetails(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(), book.getPages(), book.isAvailable());
    }
}