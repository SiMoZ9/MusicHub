package org.musichub.com.eccezioni;

public class ConfigurazionePersistenzaException extends RuntimeException {
    public ConfigurazionePersistenzaException(String message, Throwable causa) {
        super(message, causa);
    }
}
