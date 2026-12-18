// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package az.khazar.library.exception;

public class DuplicateIsbnException extends RuntimeException {
    public DuplicateIsbnException() { super("A book with this ISBN already exists"); }
}