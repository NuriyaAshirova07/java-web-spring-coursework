// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.controller;

import az.khazar.library.dto.*;
import az.khazar.library.service.BookService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookRestController {
    private final BookService service;
    public BookRestController(BookService service) { this.service = service; }

    @PostMapping
    public BookResponse create(@Valid @RequestBody CreateBookRequest request) {
        return service.create(request);
    }
    @GetMapping
    public List<BookResponse> list() { return service.findAll(); }
    @GetMapping("/{id}")
    public BookResponse get(@PathVariable Long id) { return service.findById(id); }
}