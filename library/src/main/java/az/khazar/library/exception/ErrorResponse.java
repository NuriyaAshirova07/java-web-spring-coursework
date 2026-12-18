// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.exception;

import java.util.Map;

public record ErrorResponse(int status, String message, Map<String, String> fieldErrors) {}