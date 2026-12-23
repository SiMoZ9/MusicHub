package org.musichub.com.eccezioni;

public class DatiNonValidiException extends RuntimeException {
    public DatiNonValidiException(String message) {
        super(message);
    }
}
