
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String pesan) {
        super(pesan);
    }

    // Konstruktor opsional dengan cause
    public InvalidAgeException(String pesan, Throwable cause) {
        super(pesan, cause);
    }
}