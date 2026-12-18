// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.dto;

import jakarta.validation.constraints.*;

public record CreateBookRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title is too long") String title,
        @NotBlank(message = "Author is required") String author,
        @NotBlank(message = "ISBN is required")
        @Pattern(regexp = "[0-9]{13}", message = "ISBN must have 13 digits") String isbn,
        @Min(value = 1, message = "A book must have at least 1 page") int pages) {}