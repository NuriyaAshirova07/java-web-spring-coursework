// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library;

import az.khazar.library.dto.RegisterRequest;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {
    @Test void rejectsInvalidEmailAndShortPassword() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            assertEquals(2, validator.validate(new RegisterRequest("invalid", "short")).size());
            assertTrue(validator.validate(new RegisterRequest("reader@example.com", "example-password")).isEmpty());
        }
    }
}