package org.musichub.com.utils;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import org.musichub.com.bean.PrenotazioneBean;

public class CreatoreListaPrenotazioni {

    private static final String STILE_RIGA =
            "-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 6; " +
                    "-fx-background-color: #ffffff; -fx-background-radius: 6;";

    private CreatoreListaPrenotazioni() {}

    public static HBox creaRigaPrenotazioneStudente(PrenotazioneBean p) {
        Button btnAnnulla = new Button("Annulla");
        return creaRigaBase(p, p.getInsegnante(), btnAnnulla);
    }

    public static HBox creaRigaPrenotazioneInsegnante(
            PrenotazioneBean p,
            EventHandler<ActionEvent> onConferma) {

        MenuButton btnAzioni = new MenuButton("Azioni");
        MenuItem conferma = new MenuItem("Conferma");
        MenuItem annulla = new MenuItem("Annulla");

        conferma.setOnAction(onConferma);
        btnAzioni.getItems().addAll(conferma, annulla);

        return creaRigaBase(p, p.getStudente(), btnAzioni);
    }

    private static HBox creaRigaBase(PrenotazioneBean p, String controparte, Node azioni) {
        HBox riga = new HBox(15);
        riga.setAlignment(Pos.CENTER_LEFT);
        riga.setStyle(STILE_RIGA);

        riga.getChildren().addAll(
                creaLabel(p.getLezioneID() != null ? "ID: " + p.getLezioneID() : null),
                creaLabel(controparte),
                creaLabel(p.getData()),
                creaLabel(p.getOra()),
                creaLabel(p.getStatoPrenotazione()),
                azioni
        );
        return riga;
    }

    private static Label creaLabel(Object valore) {
        Label label = new Label(valore != null ? valore.toString() : "-");
        label.setPrefWidth(70);
        return label;
    }
}
