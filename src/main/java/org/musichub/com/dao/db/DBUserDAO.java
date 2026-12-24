package org.musichub.com.dao.db;

import org.musichub.com.dao.UserDAO;
import org.musichub.com.eccezioni.DBNonRaggiungibile;
import org.musichub.com.enumerator.Strumenti;
import org.musichub.com.enumerator.TipoUtente;
import org.musichub.com.model.Insegnante;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;
import org.musichub.com.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DBUserDAO implements UserDAO {

    private static final String LOGIN_QUERY =
            "SELECT id, username, nome, cognome, password_hash, tipo " +
                    "FROM utenti " +
                    "WHERE username = ? AND password_hash = ?";

    private static final String STRUMENTI_UTENTE_QUERY =
            "SELECT strumento " +
                    "FROM utente_strumenti " +
                    "WHERE utente_id = ?";

    @Override
    public Utente login(String username, String password) {
        Integer id;
        String user;
        String nome;
        String cognome;
        String passHash;
        TipoUtente tipo;

        try (PreparedStatement ps = getConnection().prepareStatement(LOGIN_QUERY)) {
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }
            id = rs.getInt("id");
            user = rs.getString("username");
            nome = rs.getString("nome");
            cognome = rs.getString("cognome");
            passHash = rs.getString("password_hash");
            tipo = TipoUtente.valueOf(rs.getString("tipo"));
        } catch (SQLException e) {
            throw new RuntimeException("Errore durante il login sul database", e);
        }

        List<Strumenti> strumenti = caricaStrumenti(id);

        return switch (tipo) {
            case STUDENTE -> new Studente(
                    id, user, nome, cognome, passHash, strumenti, new ArrayList<>()
            );
            case INSEGNANTE -> new Insegnante(
                    id, user, nome, cognome, passHash, strumenti
            );
        };
    }

    private List<Strumenti> caricaStrumenti(int userId) {
        List<Strumenti> strumenti = new ArrayList<>();

        try (PreparedStatement ps = getConnection().prepareStatement(STRUMENTI_UTENTE_QUERY)) {
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                strumenti.add(Strumenti.valueOf(rs.getString("strumento")));
            }
        } catch (SQLException  e) {
            throw new RuntimeException("Errore durante il caricamento degli strumenti", e);
        }

        return strumenti;
    }

    private Connection getConnection() {
        return DBConnection.getConnection();
    }
}
