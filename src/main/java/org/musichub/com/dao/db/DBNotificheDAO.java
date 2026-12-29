package org.musichub.com.dao.db;

import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.TipoUtente;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Notifica;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;
import org.musichub.com.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class DBNotificheDAO implements NotificheDAO {

    private static final ZoneId ZONA_ITALIA = ZoneId.of("Europe/Rome");

    private static final String SALVA_NOTIFICA_QUERY =
            "INSERT INTO notifiche (destinatario_id, messaggio, data_notifica) " +
                    "VALUES (?, ?, ?)";

    private static final String CARICA_NOTIFICHE_QUERY =
            "SELECT n.id, n.messaggio, n.data_notifica, " +
                    "u.id AS dest_id, u.username, u.nome, u.cognome, u.tipo " +
                    "FROM notifiche n " +
                    "JOIN utenti u ON n.destinatario_id = u.id " +
                    "WHERE n.destinatario_id = ? " +
                    "ORDER BY n.id DESC";

    @Override
    public void salvaNotifica(Notifica notifica) {
        if (notifica == null
                || notifica.getDestinatario() == null
                || notifica.getDestinatario().getUserID() == null
                || notifica.getMessaggio() == null) {
            throw new IllegalArgumentException("Notifica non valida");
        }

        if (notifica.getNotificaID() != null) {
            return;
        }

        LocalDate dataNotifica = notifica.getData() != null
                ? notifica.getData()
                : LocalDate.now(ZONA_ITALIA);

        try (PreparedStatement ps = getConnection().prepareStatement(
                SALVA_NOTIFICA_QUERY, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, notifica.getDestinatario().getUserID());
            ps.setString(2, notifica.getMessaggio());
            ps.setObject(3, dataNotifica);

            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    notifica.setNotificaID(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il salvataggio della notifica", e);
        }
    }

    @Override
    public List<Notifica> caricaNotifiche(Integer userID) {
        List<Notifica> notifiche = new ArrayList<>();
        if (userID == null) {
            return notifiche;
        }

        try (PreparedStatement ps = getConnection().prepareStatement(CARICA_NOTIFICHE_QUERY)) {
            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                Utente destinatario = null;
                while (rs.next()) {
                    if (destinatario == null) {
                        destinatario = costruisciDestinatario(rs);
                    }
                    Notifica notifica = new Notifica(
                            destinatario,
                            rs.getString("messaggio"),
                            rs.getObject("data_notifica", LocalDate.class)
                    );
                    notifica.setNotificaID(rs.getInt("id"));
                    notifiche.add(notifica);
                }
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il caricamento delle notifiche", e);
        }

        return notifiche;
    }

    private Notifica costruisciNotifica(ResultSet rs) throws SQLException {
        Utente destinatario = costruisciDestinatario(rs);
        Notifica notifica = new Notifica(
                destinatario,
                rs.getString("messaggio"),
                rs.getObject("data_notifica", LocalDate.class)
        );
        notifica.setNotificaID(rs.getInt("id"));
        return notifica;
    }

    private Utente costruisciDestinatario(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("dest_id");
        String username = rs.getString("username");
        String nome = rs.getString("nome");
        String cognome = rs.getString("cognome");
        TipoUtente tipo = TipoUtente.valueOf(rs.getString("tipo"));

        return switch (tipo) {
            case STUDENTE -> new Studente(id, username);
            case INSEGNANTE -> new Insegnante(id, username, nome, cognome);
        };
    }

    private Connection getConnection() throws DBNonRaggiungibile {
        return DBConnection.getConnection();
    }
}
