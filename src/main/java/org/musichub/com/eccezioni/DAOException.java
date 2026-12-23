package org.musichub.com.eccezioni;

public class DAOException extends RuntimeException {
    public DAOException(String message) {
        super(message);
    }
}
