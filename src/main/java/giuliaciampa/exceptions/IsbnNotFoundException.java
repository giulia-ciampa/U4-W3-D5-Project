package giuliaciampa.exceptions;

public class IsbnNotFoundException extends RuntimeException {
    public IsbnNotFoundException(String isbn) {
        super(isbn);
    }
}
