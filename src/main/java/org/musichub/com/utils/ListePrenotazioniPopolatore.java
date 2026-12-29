package org.musichub.com.utils;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.musichub.com.bean.NotificheBean;
import org.musichub.com.bean.PrenotazioneBean;

import java.util.List;
import java.util.function.Function;

public final class ListePrenotazioniPopolatore {

    private static final String STILE_RIGA =
            "-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 6; " +
                    "-fx-background-color: #ffffff; -fx-background-radius: 6;";

    private ListePrenotazioniPopolatore() {
        // Classe di utilità
    }

    public static void mostraPrenotazioni(
            VBox contenitore,
            List<PrenotazioneBean> prenotazioni,
            Function<PrenotazioneBean, String> nomeControparte,
            Function<PrenotazioneBean, Node> azioni) {

        contenitore.getChildren().clear();

        if (prenotazioni == null || prenotazioni.isEmpty()) {
            contenitore.getChildren().add(new Label("Nessuna prenotazione attiva al momento."));
            return;
        }

        for (PrenotazioneBean p : prenotazioni) {
            contenitore.getChildren().add(
                    creaRigaPrenotazione(p, nomeControparte.apply(p), azioni.apply(p))
            );
        }
    }

    public static void mostraMessaggioPrenotazioni(VBox contenitore, String messaggio) {
        contenitore.getChildren().clear();
        contenitore.getChildren().add(new Label(messaggio));
    }

    private static HBox creaRigaPrenotazione(PrenotazioneBean p, String controparte, Node azioni) {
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

    public static void mostraNotifiche(MenuButton menu, List<NotificheBean> lista) {
        if (menu == null) {
            return;
        }
        menu.getItems().clear();

        if (lista == null || lista.isEmpty()) {
            mostraNotificaDisabilitata(menu, "Nessuna notifica.");
            return;
        }

        for (NotificheBean n : lista) {
            if (n != null && n.getMessaggio() != null) {
                menu.getItems().add(new MenuItem(n.getMessaggio()));
            }
        }
    }

    public static void mostraNotificaDisabilitata(MenuButton menu, String testo) {
        if (menu == null) {
            return;
        }
        menu.getItems().clear();
        MenuItem item = new MenuItem(testo);
        item.setDisable(true);
        menu.getItems().add(item);
    }
}
