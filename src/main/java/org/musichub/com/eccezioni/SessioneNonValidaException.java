package org.musichub.com.eccezioni;

public class SessioneNonValidaException extends RuntimeException {
    public SessioneNonValidaException(String message) {
        super(message);
    }
}
