// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Validation exercise DTO. No registration endpoint is exposed by this lab. */
public record RegisterRequest(
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8, max = 72) String password) {}