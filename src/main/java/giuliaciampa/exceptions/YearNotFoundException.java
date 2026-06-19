package giuliaciampa.exceptions;

public class YearNotFoundException extends RuntimeException {
    public YearNotFoundException(int annoPubblicazione) {
        super(String.valueOf(annoPubblicazione));
    }
}
