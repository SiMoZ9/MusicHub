DROP PROCEDURE IF EXISTS login;
DROP PROCEDURE IF EXISTS strumenti_utente;
DROP PROCEDURE IF EXISTS cerca_lezioni;
DROP PROCEDURE IF EXISTS cerca_lezioni_per_id;
DROP PROCEDURE IF EXISTS orari_lezioni;

CREATE PROCEDURE login(
    IN p_username VARCHAR(50),
    IN p_password_hash VARCHAR(255)
)
BEGIN
    SELECT id, username, nome, cognome, password_hash, tipo
    FROM utenti
    WHERE username = p_username
      AND password_hash = p_password_hash;
END;

CREATE PROCEDURE strumenti_utente(
    IN p_utente_id INT
)
BEGIN
    SELECT strumento
    FROM utente_strumenti
    WHERE utente_id = p_utente_id;
END;

CREATE PROCEDURE cerca_lezioni(
    IN p_data DATE,
    IN p_strumento VARCHAR(50),
    IN p_genere VARCHAR(50)
)
BEGIN
    SELECT l.id, l.data, l.durata, l.costo, l.strumento, l.genere,
           u.id AS ins_id, u.username, u.nome, u.cognome, u.password_hash
    FROM lezioni l
             JOIN utenti u ON l.insegnante_id = u.id
    WHERE l.data = p_data
      AND l.strumento = p_strumento
      AND l.genere = p_genere;
END;

CREATE PROCEDURE cerca_lezioni_per_id(
    IN p_lezione_id INT
)
BEGIN
    SELECT l.id, l.data, l.durata, l.costo, l.strumento, l.genere,
           u.id AS ins_id, u.username, u.nome, u.cognome, u.password_hash
    FROM lezioni l
             JOIN utenti u ON l.insegnante_id = u.id
    WHERE l.id = p_lezione_id;
END;

CREATE PROCEDURE orari_lezioni(
    IN p_lezione_id INT
)
BEGIN
    SELECT orario
    FROM lezione_orari_disponibili
    WHERE lezione_id = p_lezione_id
    ORDER BY orario ASC;
END;
