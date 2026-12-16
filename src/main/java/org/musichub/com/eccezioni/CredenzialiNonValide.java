package org.musichub.com.eccezioni;

public class CredenzialiNonValide extends RuntimeException {
    public CredenzialiNonValide(String message) {
        super(message);
    }
}
