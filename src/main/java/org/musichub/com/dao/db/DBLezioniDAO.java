package org.musichub.com.dao.db;

import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.Generi;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Lezione;
import org.musichub.com.utils.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DBLezioniDAO implements LezioniDAO {

    @Override
    public List<Lezione> cercaLezione(LocalDate data, Strumenti strumento, Generi genere) {
        List<Lezione> lezioni = new ArrayList<>();

        if (data == null || strumento == null || genere == null) {
            return lezioni;
        }

        try {
            Connection conn = DBConnection.getConnection();

            try (CallableStatement cs = conn.prepareCall("{call cerca_lezioni(?, ?, ?)}")) {
                cs.setObject(1, data);
                cs.setString(2, strumento.name());
                cs.setString(3, genere.name());

                try (ResultSet rs = cs.executeQuery()) {
                    while (rs.next()) {
                        lezioni.add(costruisciLezione(rs));
                    }
                }
            }

            for (Lezione lezione : lezioni) {
                lezione.getOrariDisponibili().addAll(caricaOrariDisponibili(conn, lezione.getLezioneID()));
            }

            return lezioni;
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante la ricerca delle lezioni tramite stored procedure", e);
        }
    }

    @Override
    public Lezione cercaLezionePerId(Integer lezioneId) {
        if (lezioneId == null) {
            return null;
        }

        try {
            Connection conn = DBConnection.getConnection();
            Lezione lezione = null;

            try (CallableStatement cs = conn.prepareCall("{call cerca_lezioni_per_id(?)}")) {
                cs.setInt(1, lezioneId);

                try (ResultSet rs = cs.executeQuery()) {
                    if (rs.next()) {
                        lezione = costruisciLezione(rs);
                    }
                }
            }

            if (lezione != null) {
                lezione.getOrariDisponibili().addAll(caricaOrariDisponibili(conn, lezione.getLezioneID()));
            }

            return lezione;
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il recupero della lezione per ID tramite stored procedure", e);
        }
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

    private List<LocalTime> caricaOrariDisponibili(Connection conn, int lezioneId) throws SQLException {
        List<LocalTime> orari = new ArrayList<>();

        try (CallableStatement cs = conn.prepareCall("{call orari_lezioni(?)}")) {
            cs.setInt(1, lezioneId);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    LocalTime orario = rs.getObject("orario", LocalTime.class);
                    if (orario != null) {
                        orari.add(orario);
                    }
                }
            }
        }
        return orari;
    }
}
