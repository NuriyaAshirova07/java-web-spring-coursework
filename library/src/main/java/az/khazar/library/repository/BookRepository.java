// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.repository;

import az.khazar.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);
}