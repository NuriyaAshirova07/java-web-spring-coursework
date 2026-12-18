// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library;

import az.khazar.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LibraryIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired BookRepository repository;
    private static final String BOOK = """
        {"title":"1984","author":"George Orwell","isbn":"9780451524935","pages":328}
        """;
    @BeforeEach void clean() { repository.deleteAll(); }

    @Test void createAndRead() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(BOOK))
            .andExpect(status().isOk()).andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.available").value(true)).andExpect(jsonPath("$.isbn").doesNotExist());
        mvc.perform(get("/api/books")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        Long id = repository.findAll().getFirst().getId();
        mvc.perform(get("/api/books/" + id)).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("1984"));
    }
    @Test void invalidInput() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON)
            .content(""" 
                {"title":"","author":"","isbn":"123","pages":0}
                """))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.message").value("Check your data"))
            .andExpect(jsonPath("$.fieldErrors.title").exists())
            .andExpect(jsonPath("$.fieldErrors.author").exists())
            .andExpect(jsonPath("$.fieldErrors.isbn").exists())
            .andExpect(jsonPath("$.fieldErrors.pages").exists());
    }
    @Test void missingAndDuplicate() throws Exception {
        mvc.perform(get("/api/books/999")).andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("Book not found: 999"));
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(BOOK)).andExpect(status().isOk());
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(BOOK))
            .andExpect(status().isConflict()).andExpect(jsonPath("$.status").value(409));
    }
    @Test void pagesAndForm() throws Exception {
        mvc.perform(get("/books")).andExpect(status().isOk()).andExpect(content().string(containsString("There are no books yet.")));
        mvc.perform(get("/books/new")).andExpect(status().isOk()).andExpect(view().name("book-form"));
        mvc.perform(post("/books").param("title", "").param("author", "").param("isbn", "123").param("pages", "0"))
            .andExpect(status().isOk()).andExpect(view().name("book-form")).andExpect(model().attributeHasFieldErrors("book", "title", "isbn", "pages"));
        mvc.perform(post("/books").param("title", "A long book").param("author", "Author")
            .param("isbn", "9780451524935").param("pages", "600"))
            .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/books"))
            .andExpect(flash().attribute("message", "The book was saved."));
        Long id = repository.findAll().getFirst().getId();
        mvc.perform(get("/books")).andExpect(content().string(containsString("Long read")));
        mvc.perform(get("/books/" + id)).andExpect(status().isOk()).andExpect(content().string(containsString("A long book")));
        mvc.perform(get("/css/style.css")).andExpect(status().isOk());
        mvc.perform(get("/images/logo.png")).andExpect(status().isOk());
    }
}