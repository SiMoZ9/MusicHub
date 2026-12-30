package org.musichub.com.dao.db;

import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Lezione;
import org.musichub.com.utils.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DBLezioniDAO implements LezioniDAO {

    private static final String BASE_SELECT =
            "SELECT l.id, l.data, l.durata, l.costo, l.strumento, l.genere, " +
                    "u.id AS ins_id, u.username, u.nome, u.cognome, u.password_hash " +
                    "FROM lezioni l " +
                    "JOIN utenti u ON l.insegnante_id = u.id ";

    private static final String CERCA_LEZIONI_QUERY =
            BASE_SELECT + "WHERE l.data = ? AND l.strumento = ? AND l.genere = ? AND l.costo >= ?";

    private static final String CERCA_LEZIONE_PER_ID_QUERY =
            BASE_SELECT + "WHERE l.id = ?";

    private static final String ORARI_LEZIONE_QUERY =
            "SELECT orario " +
                    "FROM lezione_orari_disponibili " +
                    "WHERE lezione_id = ? " +
                    "ORDER BY orario ASC";

    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere, double prezzo) {
        List<Lezione> lezioni = new ArrayList<>();


        if (data == null || strumento == null || genere == null) {
            return lezioni;
        }

        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_LEZIONI_QUERY)) {
            ps.setObject(1, data);
            ps.setString(2, strumento.name());
            ps.setString(3, genere.name());
            ps.setString(4, String.valueOf(prezzo));

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lezioni.add(costruisciLezione(rs));
            }
        } catch (SQLException | DBNonRaggiungibile | IOException e) {
            throw new RuntimeException("Errore durante la ricerca delle lezioni sul database", e);
        }

        for (Lezione lezione : lezioni) {
            lezione.getOrariDisponibili().addAll(caricaOrariDisponibili(lezione.getLezioneID()));
        }

        return lezioni;
    }

    @Override
    public Lezione cercaLezionePerId(Integer lezioneId) {
        if (lezioneId == null) {
            return null;
        }

        Lezione lezione = null;

        try (PreparedStatement ps = getConnection().prepareStatement(CERCA_LEZIONE_PER_ID_QUERY)) {
            ps.setInt(1, lezioneId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lezione = costruisciLezione(rs);
            }
        } catch (SQLException | DBNonRaggiungibile | IOException e) {
            throw new RuntimeException("Errore durante il recupero della lezione per ID sul database", e);
        }

        if (lezione != null) {
            lezione.getOrariDisponibili().addAll(caricaOrariDisponibili(lezione.getLezioneID()));
        }

        return lezione;
    }

    private Lezione costruisciLezione(ResultSet rs) throws SQLException {
        Insegnante insegnante = new Insegnante(
                rs.getInt("ins_id"),
                rs.getString("username"),
                rs.getString("nome"),
                rs.getString("cognome"),
                rs.getString("password_hash"),
                new ArrayList<>()
        );

        Lezione lezione = new Lezione(
                rs.getInt("durata"),
                new ArrayList<>(),
                rs.getDouble("costo"),
                Generi.valueOf(rs.getString("genere"))
        );

        lezione.setLezioneID(rs.getInt("id"));
        lezione.setData(rs.getObject("data", LocalDate.class));
        lezione.setInsegnante(insegnante);
        lezione.setStrumento(Strumenti.valueOf(rs.getString("strumento")));

        return lezione;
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
        } catch (SQLException | DBNonRaggiungibile | IOException e) {
            throw new RuntimeException("Errore durante il caricamento degli orari disponibili", e);
        }

        return orari;
    }

    private Connection getConnection() throws DBNonRaggiungibile, SQLException, IOException {
        DBConnection.init();
        return DBConnection.getConnection();
    }
}
