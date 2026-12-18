// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.controller;

import az.khazar.library.dto.BookForm;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookPageController {
    private final BookService service;
    public BookPageController(BookService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pageTitle", "Books");
        model.addAttribute("books", service.findAll());
        return "books";
    }
    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.details(id));
        return "book-details";
    }
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("book", new BookForm());
        return "book-form";
    }
    @PostMapping
    public String save(@Valid @ModelAttribute("book") BookForm form, BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) return "book-form";
        try {
            service.create(form.toRequest());
        } catch (DuplicateIsbnException ex) {
            result.rejectValue("isbn", "duplicate", ex.getMessage());
            return "book-form";
        }
        redirect.addFlashAttribute("message", "The book was saved.");
        return "redirect:/books";
    }
}