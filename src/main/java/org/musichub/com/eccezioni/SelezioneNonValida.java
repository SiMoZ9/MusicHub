package org.musichub.com.eccezioni;

public class SelezioneNonValida extends RuntimeException {
    public SelezioneNonValida(String message) {
        super(message);
    }
}
