package org.musichub.com.controllerGrafico;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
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

    @FXML
    private Button pagamento;

    private final PrenotaLezioniController controller = new PrenotaLezioniController();
    private LezioneBean lezioneBean;

    @FXML
    public void initialize() {
        if (erroreLabel != null) {
            erroreLabel.setText("");
        }
    }

    public void setLezione(LezioneBean lezioneBean) {
        if (lezioneBean == null) {
            throw new IllegalStateException("Lezione non trovata");
        }

        this.lezioneBean = lezioneBean;
        if (lezioneIdLabel != null && lezioneBean.getId() != null) {
            lezioneIdLabel.setText("ID Lezione: " + lezioneBean.getId());
        }
    }

    @FXML
    public void paga() {
        erroreLabel.setText("");
        if (!verificaDatiBean()) {
            erroreLabel.setText("Inserisci i dati");
            return;
        }

        PagamentoBean pagamentoBean = new PagamentoBean(numero.getText(), scadenza.getText(), cvv.getText());
        pagamento.setDisable(false);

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
        FXMLLoader loader = FxmlLoader.setPage("/fxml/Prenotazione");
        PrenotaControllerGrafico prenotaController = loader.getController();
        if (prenotaController != null && lezioneBean != null) {
            prenotaController.setLezione(lezioneBean);
        }
    }

    private boolean verificaDatiBean() {
        return !numero.getText().isEmpty()
                && !scadenza.getText().isEmpty()
                && !cvv.getText().isEmpty();
    }
}
