package org.musichub.com.dao;

import org.musichub.com.model.Utente;

public interface UserDAO {
    Utente login(String username, String password);
}
