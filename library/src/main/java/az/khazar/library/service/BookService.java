// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.service;

import az.khazar.library.dto.*;
import az.khazar.library.entity.Book;
import az.khazar.library.exception.*;
import az.khazar.library.mapper.BookMapper;
import az.khazar.library.repository.BookRepository;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;
    public BookService(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    public BookResponse create(CreateBookRequest request) {
        if (repository.existsByIsbn(request.isbn())) throw new DuplicateIsbnException();
        try {
            return mapper.toResponse(repository.saveAndFlush(mapper.toEntity(request)));
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateIsbnException();
        }
    }
    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }
    @Transactional(readOnly = true)
    public BookDetails details(Long id) {
        return BookDetails.from(repository.findById(id).orElseThrow(() -> new BookNotFoundException(id)));
    }
    @Transactional(readOnly = true)
    public BookResponse findById(Long id) {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
        return mapper.toResponse(book);
    }
}