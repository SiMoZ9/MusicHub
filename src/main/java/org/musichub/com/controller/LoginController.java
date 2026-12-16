package org.musichub.com.controller;

import org.musichub.com.bean.LoginBean;
import org.musichub.com.bean.UserBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.UserDAO;
import org.musichub.com.eccezioni.CredenzialiNonValide;
import org.musichub.com.model.Utente;

public class LoginController {
    public UserBean auth(LoginBean loginBean) {
        if (loginBean == null) {
            throw new CredenzialiNonValide("Dati mancanti");
        }
        UserDAO userDAO = FactoryDAO.getInstance().creaUserDAO();
        if (userDAO == null) {
            throw new IllegalStateException("Non è possibile istanziale la dao");
        }
        Utente utente = userDAO.login(loginBean.getUserName(), loginBean.getPassword());
        if (utente == null) {
            throw new CredenzialiNonValide("Username o password errati");
        }
        return new UserBean(utente.getUserName(), utente.getUserID(), utente.getTipo());
    }

}
