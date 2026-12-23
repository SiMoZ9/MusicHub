package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.LoginBean;
import org.musichub.com.bean.UserBean;
import org.musichub.com.controller.LoginController;
import org.musichub.com.eccezioni.CredenzialiNonValide;


public class LoginControllerGrafico {

    @FXML
    private TextField userField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        errorLabel.setVisible(false);
    }

    @FXML
    private void onLoginClick() {

        errorLabel.setVisible(false);

        String username;
        String password;

        username = userField.getText();
        password = passwordField.getText();



        LoginBean loginBean = new LoginBean(username, password);


        try {
            if ((username == null || username.isBlank()) || (password == null || password.isBlank())) {
                mostraErrore("Inserire nome utente o password");
                throw new IllegalArgumentException("Inserire nome utente o password");
            }

            LoginController loginController = new LoginController();
            UserBean userBean = loginController.auth(loginBean);

            System.out.println(userBean.getUsername());
            System.out.println(userBean.getTipo());

            switch (userBean.getTipo()) {
                case STUDENTE -> FxmlLoader.setPage("/fxml/HomepageStudent");
                case INSEGNANTE -> FxmlLoader.setPage("/fxml/HomepageInsegnante");
            }

        } catch (CredenzialiNonValide e) {
            mostraErrore(e.getMessage());
        }
    }

    private void mostraErrore(String messaggio) {
        errorLabel.setText(messaggio);
        errorLabel.setVisible(true);
    }
}
