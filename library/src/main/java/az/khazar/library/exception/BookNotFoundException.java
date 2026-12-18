// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) { super("Book not found: " + id); }
}