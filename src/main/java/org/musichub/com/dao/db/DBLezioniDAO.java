package org.musichub.com.dao.db;

import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Lezione;
import org.musichub.com.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DBLezioniDAO implements LezioniDAO {

    private static final String CERCA_LEZIONI_QUERY =
            "SELECT id, data, durata, costo, strumento, genere, insegnante_id FROM lezioni WHERE data = ? AND strumento = ? AND genere = ?";

    private static final String CERCA_LEZIONE_PER_ID_QUERY =
            "SELECT id, data, durata, costo, strumento, genere, insegnante_id FROM lezioni WHERE id = ?";

    private static final String CERCA_INSEGNANTE_QUERY =
            "SELECT id, username, nome, cognome, password_hash FROM utenti WHERE id = ?";

    private static final String ORARI_LEZIONE_QUERY =
            "SELECT orario FROM lezione_orari_disponibili WHERE lezione_id = ? ORDER BY orario ASC";

    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere) {
        List<Lezione> lezioni = new ArrayList<>();

        if (data == null || strumento == null || genere == null) {
            return lezioni;
        }

        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_LEZIONI_QUERY)) {
            ps.setObject(1, data);
            ps.setString(2, strumento.name());
            ps.setString(3, genere.name());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lezioni.add(costruisciLezione(rs));
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante la ricerca delle lezioni sul database", e);
        }

        return lezioni;
    }

    @Override
    public Lezione cercaLezionePerId(Integer lezioneId) {
        if (lezioneId == null) {
            return null;
        }

        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_LEZIONE_PER_ID_QUERY)) {
            ps.setInt(1, lezioneId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return costruisciLezione(rs);
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il recupero della lezione per ID sul database", e);
        }

        return null;
    }

    private Lezione costruisciLezione(ResultSet rs) throws SQLException {
        int lezioneId = rs.getInt("id");
        Insegnante insegnante = caricaInsegnante(rs.getInt("insegnante_id"));
        List<LocalTime> orari = caricaOrariDisponibili(lezioneId);

        Lezione lezione = new Lezione(
                rs.getInt("durata"),
                orari,
                rs.getDouble("costo"),
                Generi.valueOf(rs.getString("genere"))
        );

        lezione.setLezioneID(lezioneId);
        lezione.setData(rs.getObject("data", LocalDate.class));
        lezione.setInsegnante(insegnante);
        lezione.setStrumento(Strumenti.valueOf(rs.getString("strumento")));

        return lezione;
    }

    private Insegnante caricaInsegnante(int insegnanteId) {
        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_INSEGNANTE_QUERY)) {
            ps.setInt(1, insegnanteId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Insegnante(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("password_hash"),
                        new ArrayList<>()
                );
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il caricamento dell'insegnante", e);
        }

        return null;
    }

    private List<LocalTime> caricaOrariDisponibili(int lezioneId) {
        List<LocalTime> orari = new ArrayList<>();

        try (PreparedStatement ps = getConnection().prepareStatement(ORARI_LEZIONE_QUERY)) {
            ps.setInt(1, lezioneId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LocalTime orario = rs.getObject("orario", LocalTime.class);
                if (orario != null) {
                    orari.add(orario);
                }
            }
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il caricamento degli orari disponibili", e);
        }

        return orari;
    }

    private Connection getConnection() throws DBNonRaggiungibile {
        return DBConnection.getConnection();
    }
}
