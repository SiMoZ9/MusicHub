package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.musichub.com.FxmlLoader;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.bean.PagamentoBean;
import org.musichub.com.controller.PrenotaLezioniController;

public class PagamentoControllerGrafico {

    @FXML
    private TextField numero;

    @FXML
    private TextField scadenza;

    @FXML
    private TextField cvv;

    @FXML
    private Label erroreLabel;

    @FXML
    private Label lezioneIdLabel;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();
    private LezioneBean lezioneBean;

    @FXML
    public void initialize() {
        this.lezioneBean = controller.getLezioneSelezionata();
        if (lezioneBean == null) {
            throw new IllegalStateException("Lezione non trovata");
        }

        lezioneIdLabel.setText("ID Lezione: " + lezioneBean.getId().toString());
    }

    @FXML
    public void paga() {
        erroreLabel.setText("");
        PagamentoBean pagamentoBean = new PagamentoBean(numero.getText(), scadenza.getText(), cvv.getText());
        try {
            controller.eseguiPrenotazione(pagamentoBean, lezioneBean);
            System.out.println("Pagamento effettuato");
            FxmlLoader.setPage("/fxml/HomepageStudent");
        } catch (IllegalArgumentException | IllegalStateException e) {
            erroreLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void tornaIndietroClick() {
        FxmlLoader.setPage("/fxml/Prenotazione");
    }


}