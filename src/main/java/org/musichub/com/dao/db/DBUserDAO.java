package org.musichub.com.dao.db;

import org.musichub.com.dao.UserDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.musichub.com.utils.DBConnection.getConnection;

public class DBUserDAO implements UserDAO {

    @Override
    public Utente login(String username, String password) {
        Integer id;
        String user;
        String nome;
        String cognome;
        String passHash;
        TipoUtente tipo;

        try {
            Connection conn = getConnection();

            try (CallableStatement cs = conn.prepareCall("{call login(?, ?)}")) {
                cs.setString(1, username);
                cs.setString(2, password);

                try (ResultSet rs = cs.executeQuery()) {
                    if (!rs.next()) {
                        return null;
                    }
                    id = rs.getInt("id");
                    user = rs.getString("username");
                    nome = rs.getString("nome");
                    cognome = rs.getString("cognome");
                    passHash = rs.getString("password_hash");
                    tipo = TipoUtente.valueOf(rs.getString("tipo"));
                }
            }

            List<Strumenti> strumenti = caricaStrumenti(conn, id);

            return switch (tipo) {
                case STUDENTE -> new Studente(
                        id, user, nome, cognome, passHash, strumenti, new ArrayList<>()
                );
                case INSEGNANTE -> new Insegnante(
                        id, user, nome, cognome, passHash, strumenti
                );
            };
        } catch (SQLException | DBNonRaggiungibile e) {
            throw new RuntimeException("Errore durante il login tramite stored procedure", e);
        }
    }

    private List<Strumenti> caricaStrumenti(Connection conn, int userId) throws SQLException {
        List<Strumenti> strumenti = new ArrayList<>();

        try (CallableStatement cs = conn.prepareCall("{call strumenti_utente(?)}")) {
            cs.setInt(1, userId);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    strumenti.add(Strumenti.valueOf(rs.getString("strumento")));
                }
            }
        }
        return strumenti;
    }
}
