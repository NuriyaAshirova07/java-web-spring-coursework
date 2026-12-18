// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.mapper;

import az.khazar.library.dto.*;
import az.khazar.library.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public Book toEntity(CreateBookRequest request) {
        return new Book(request.title(), request.author(), request.isbn(), request.pages());
    }
    public BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getPages(), book.isAvailable());
    }
}