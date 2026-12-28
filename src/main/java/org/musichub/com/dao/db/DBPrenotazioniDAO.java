package org.musichub.com.dao.db;

import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.StatoPrenotazione;
import org.musichub.com.model.Lezione;
import org.musichub.com.model.Prenotazione;
import org.musichub.com.model.Studente;
import org.musichub.com.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class DBPrenotazioniDAO implements PrenotazioniDAO {

    private static final String CERCA_PRENOTAZIONI_QUERY =
            "SELECT id, stato, data_prenotazione, orario_scelto, studente_id, lezione_id " +
                    "FROM prenotazioni " +
                    "WHERE studente_id = ? OR lezione_id IN (SELECT id FROM lezioni WHERE insegnante_id = ?)";

    private static final String CERCA_STUDENTE_QUERY =
            "SELECT id, username, nome, cognome, password_hash FROM utenti WHERE id = ?";

    private static final String SALVA_PRENOTAZIONE_QUERY =
            "INSERT INTO prenotazioni (stato, data_prenotazione, orario_scelto, studente_id, lezione_id) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String RIMUOVI_ORARIO_QUERY =
            "DELETE FROM lezione_orari_disponibili WHERE lezione_id = ? AND orario = ?";

    private static final String AGGIORNA_STATO_PRENOTAZIONE_QUERY =
            "UPDATE prenotazioni SET stato = ? WHERE id = ?";


    private final DBLezioniDAO lezioniDAO = new DBLezioniDAO();

    @Override
    public List<Prenotazione> cercaPrenotazioni(Integer userID) {
        if (userID == null) {
            throw new IllegalStateException("User id non valido");
        }

        List<Prenotazione> prenotazioni = new ArrayList<>();

        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_PRENOTAZIONI_QUERY)) {
            ps.setInt(1, userID);
            ps.setInt(2, userID);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                prenotazioni.add(costruisciPrenotazione(rs));
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il caricamento delle prenotazioni", e);
        }

        return prenotazioni;
    }


    @Override
    public void salvaPrenotazione(Prenotazione prenotazione) {
        if (prenotazione == null
                || prenotazione.getStudente() == null
                || prenotazione.getStudente().getUserID() == null
                || prenotazione.getLezione() == null
                || prenotazione.getLezione().getLezioneID() == null) {
            throw new IllegalArgumentException("Prenotazione non valida");
        }

        if (prenotazione.getStatoPrenotazione() == null) {
            throw new IllegalStateException("Stato della prenotazione mancante");
        }

        // Caso 1: prenotazione già persistita (es. conferma o rifiuto) -> solo UPDATE
        if (prenotazione.getPrenotazioneID() != null) {
            try (PreparedStatement ps = getConnection().prepareStatement(AGGIORNA_STATO_PRENOTAZIONE_QUERY)) {
                ps.setString(1, prenotazione.getStatoPrenotazione().name());
                ps.setInt(2, prenotazione.getPrenotazioneID());

                if (ps.executeUpdate() == 0) {
                    throw new IllegalStateException(
                            "Nessuna prenotazione trovata con ID " + prenotazione.getPrenotazioneID());
                }
            } catch (SQLException | DBNonRaggiungibile e) {
                throw new RuntimeException("Errore durante l'aggiornamento della prenotazione", e);
            }
            return;
        }

        // Caso 2: nuova prenotazione lato studente -> INSERT con tutti e 5 i parametri
        LocalDate dataPrenotazione = prenotazione.getDataPrenotazione() != null
                ? prenotazione.getDataPrenotazione()
                : LocalDate.now(ZoneId.of("Europe/Rome"));

        try (PreparedStatement ps = getConnection().prepareStatement(
                SALVA_PRENOTAZIONE_QUERY, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, prenotazione.getStatoPrenotazione().name());
            ps.setObject(2, dataPrenotazione);
            ps.setObject(3, prenotazione.getOrarioScelto());
            ps.setInt(4, prenotazione.getStudente().getUserID());
            ps.setInt(5, prenotazione.getLezione().getLezioneID());

            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    prenotazione.setPrenotazioneID(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il salvataggio della prenotazione", e);
        }

        if (prenotazione.getOrarioScelto() != null) {
            rimuoviOrarioDisponibile(
                    prenotazione.getLezione().getLezioneID(),
                    prenotazione.getOrarioScelto());
        }
    }


    private Prenotazione costruisciPrenotazione(ResultSet rs) throws SQLException {
        Studente studente = caricaStudente(rs.getInt("studente_id"));
        Lezione lezione = lezioniDAO.cercaLezionePerId(rs.getInt("lezione_id"));

        Prenotazione prenotazione = new Prenotazione(
                StatoPrenotazione.valueOf(rs.getString("stato")),
                rs.getObject("data_prenotazione", LocalDate.class),
                rs.getInt("id"),
                lezione,
                studente
        );
        prenotazione.setOrarioScelto(rs.getObject("orario_scelto", LocalTime.class));

        return prenotazione;
    }

    private Studente caricaStudente(int studenteId) {
        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_STUDENTE_QUERY)) {
            ps.setInt(1, studenteId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Studente(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("password_hash"),
                        new ArrayList<>(),
                        new ArrayList<>()
                );
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il caricamento dello studente", e);
        }

        return null;
    }

    private void rimuoviOrarioDisponibile(int lezioneId, LocalTime orario) {
        try (PreparedStatement ps = getConnection().prepareStatement(RIMUOVI_ORARIO_QUERY)) {
            ps.setInt(1, lezioneId);
            ps.setObject(2, orario);
            ps.executeUpdate();
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante l'aggiornamento degli orari disponibili", e);
        }
    }

    private Connection getConnection() throws DBNonRaggiungibile {
        return DBConnection.getConnection();
    }
}
