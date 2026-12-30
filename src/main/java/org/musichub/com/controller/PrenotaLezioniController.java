package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.bean.NotificheBean;
import org.musichub.com.bean.PagamentoBean;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.dao.NotificheDAO;
import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.model.Lezione;
import org.musichub.com.model.Notifica;
import org.musichub.com.model.Pagamento;
import org.musichub.com.model.Prenotazione;
import org.musichub.com.model.Studente;
import org.musichub.com.model.Utente;
import org.musichub.com.utils.GestoreSessione;
import org.musichub.com.model.ModelFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PrenotaLezioniController {

    private static final ZoneId ZONA_ITALIA = ZoneId.of("Europe/Rome");

    private final FactoryDAO factoryDAO;
    private final GestoreSessione gestoreSessione;
    private final ModelFactory modelFactory;

    public PrenotaLezioniController() {
        this.factoryDAO = FactoryDAO.getInstance();
        this.gestoreSessione = GestoreSessione.getInstance();
        this.modelFactory = new ModelFactory();
    }

    public List<LezioneBean> getLezioni(FiltriBean filtriBean) {
        if (filtriBean == null || filtriBean.getData() == null) {
            return new ArrayList<>();
        }

        LocalDateTime adesso = adesso();
        if (filtriBean.getData().isBefore(adesso.toLocalDate())) {
            return new ArrayList<>();
        }

        List<Lezione> lezioni = getLezioniDAO().cercaLezione(
                filtriBean.getData(),
                filtriBean.getStrumento(),
                filtriBean.getGenere(),
                filtriBean.getPrezzo()
        );
        if (lezioni == null) {
            return new ArrayList<>();
        }

        Studente studenteCorrente = gestoreSessione.getStudente();
        List<LezioneBean> lezioneBeanList = new ArrayList<>();

        for (Lezione lezione : lezioni) {
            if (lezione == null) {
                continue;
            }

            List<LocalTime> orariPrenotabili = lezione.getOrariPrenotabili(adesso);
            if (orariPrenotabili != null
                    && !orariPrenotabili.isEmpty()
                    && !studenteCorrente.haGiaPrenotato(lezione.getLezioneID())) {
                lezioneBeanList.add(convertiLezioneBean(lezione, orariPrenotabili));
            }
        }
        return lezioneBeanList;
    }

    public LezioneBean getLezionePerId(Integer idLezione) {
        if (idLezione == null) {
            return null;
        }

        Lezione lezione = getLezioniDAO().cercaLezionePerId(idLezione);
        if (lezione == null) {
            return null;
        }

        List<LocalTime> orariPrenotabili = lezione.getOrariPrenotabili(adesso());
        return convertiLezioneBean(lezione, orariPrenotabili);
    }

    public void eseguiPrenotazione(PagamentoBean pagamentoBean, LezioneBean lezioneBean) {
        if (pagamentoBean == null) {
            throw new IllegalArgumentException("Dati di pagamento mancanti.");
        }
        if (lezioneBean == null || lezioneBean.getId() == null) {
            throw new IllegalStateException("Nessuna lezione selezionata.");
        }

        LocalTime orarioScelto = lezioneBean.getOrario();
        if (orarioScelto == null) {
            throw new IllegalArgumentException("Seleziona un orario prima di procedere al pagamento.");
        }

        Lezione lezione = getLezioniDAO().cercaLezionePerId(lezioneBean.getId());
        if (lezione == null) {
            throw new IllegalStateException("Lezione non trovata.");
        }

        Studente studenteCorrente = gestoreSessione.getStudente();
        if (studenteCorrente == null) {
            throw new IllegalStateException("Nessuno studente autenticato in sessione.");
        }

        if (studenteCorrente.haGiaPrenotato(lezione.getLezioneID())) {
            throw new IllegalStateException("Hai già prenotato questa lezione.");
        }

        LocalDateTime adesso = adesso();
        if (!lezione.isOrarioPrenotabile(orarioScelto, adesso)) {
            throw new IllegalStateException("La fascia oraria selezionata non è più prenotabile.");
        }

        Pagamento nuovoPagamento = modelFactory.creaPagamento(adesso.toLocalDate(), lezione.getCosto());
        if (!eseguiPagamento(nuovoPagamento, pagamentoBean)) {
            throw new IllegalStateException("Pagamento rifiutato. Riprova.");
        }

        salvaPrenotazione(studenteCorrente, lezione, orarioScelto);
    }

    // ============================ METODI PRENOTAZIONE =====================================

    public List<PrenotazioneBean> getPrenotazioniAttive() {
        Utente utente = getUtenteAutenticato();
        if (utente == null) {
            return new ArrayList<>();
        }

        List<Prenotazione> prenotazioni = getPrenotazioniDAO().cercaPrenotazioni(utente.getUserID());
        List<PrenotazioneBean> prenotazioniBean = new ArrayList<>();
        if (prenotazioni == null) {
            return prenotazioniBean;
        }

        for (Prenotazione p : prenotazioni) {
            if (p != null && p.isPrenotazioneAncoraValida() && utente.miaPrenotazione(p)) {
                prenotazioniBean.add(convertiPrenotazioneBean(p));
            }
        }
        return prenotazioniBean;
    }

    public List<NotificheBean> getNotifiche() {
        Utente utente = getUtenteAutenticato();
        if (utente == null) {
            return new ArrayList<>();
        }

        List<Notifica> notifiche = getNotificheDAO().caricaNotifiche(utente.getUserID());
        List<NotificheBean> notificheBean = new ArrayList<>();
        if (notifiche == null) {
            return notificheBean;
        }

        for (Notifica n : notifiche) {
            if (n != null) {
                notificheBean.add(convertiNotificheBean(n));
            }
        }
        return notificheBean;
    }

    public void confermaPrenotazione(PrenotazioneBean p) {
        if (p == null || p.getPrenotazioneID() == null) {
            throw new IllegalArgumentException("Prenotazione non valida.");
        }

        Utente utente = getUtenteAutenticato();

        if (utente == null || !(utente.puoConfermare())) {
            throw new IllegalStateException("Solo un insegnante autenticato può confermare la prenotazione.");
        }

        PrenotazioniDAO prenotazioniDAO = getPrenotazioniDAO();
        Prenotazione prenotazione = trovaPrenotazionePerId(prenotazioniDAO, utente.getUserID(), p.getPrenotazioneID());
        if (prenotazione == null) {
            throw new IllegalStateException("Prenotazione non trovata.");
        }

        if (!utente.miaPrenotazione(prenotazione) || !prenotazione.isPrenotazioneAncoraValida()) {
            throw new IllegalStateException("Prenotazione non confermabile.");
        }

        prenotazione.conferma();
        prenotazioniDAO.salvaPrenotazione(prenotazione);

        if (prenotazione.getStudente() != null) {
            Integer idLezione = prenotazione.getLezione() != null
                    ? prenotazione.getLezione().getLezioneID()
                    : null;
            String rifLezione = idLezione != null ? " " + idLezione : "";
            String msg = "Prenotazione per la lezione" + rifLezione + ": " + prenotazione.getStatoPrenotazione();
            inviaNotifica(prenotazione.getStudente(), msg);
        }
    }

    // ============================ METODI PRIVATI ==========================================

    private boolean eseguiPagamento(Pagamento pagamento, PagamentoBean datiCarta) {
        if (pagamento == null || datiCarta == null
                || pagamento.getImporto() == null || pagamento.getImporto() <= 0) {
            return false;
        }
        return datiCarta.getNumeroCarta() != null;
    }

    private void salvaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto) {
        Prenotazione nuovaPrenotazione = modelFactory.creaPrenotazione(studente, lezione, orarioScelto, lezione.getData());

        getPrenotazioniDAO().salvaPrenotazione(nuovaPrenotazione);
        lezione.prenotaOrario(orarioScelto);
        studente.setPrenotazioni(nuovaPrenotazione);

        if (lezione.getInsegnante() != null) {
            String msg = "Prenotazione di " + studente.getUserName()
                    + " per la lezione " + lezione.getLezioneID();
            inviaNotifica(lezione.getInsegnante(), msg);
        }
    }

    private Prenotazione trovaPrenotazionePerId(PrenotazioniDAO prenotazioniDAO,
                                                Integer userID,
                                                Integer prenotazioneID) {
        List<Prenotazione> prenotazioni = prenotazioniDAO.cercaPrenotazioni(userID);
        if (prenotazioni == null) {
            return null;
        }
        for (Prenotazione prenotazione : prenotazioni) {
            if (prenotazione != null
                    && Objects.equals(prenotazione.getPrenotazioneID(), prenotazioneID)) {
                return prenotazione;
            }
        }
        return null;
    }


    private LezioneBean convertiLezioneBean(Lezione lezione, List<LocalTime> orariValidi) {
        LezioneBean bean = new LezioneBean();
        bean.setId(lezione.getLezioneID());
        bean.setNomeInsegnante(lezione.getNomeInsegnante());
        bean.setData(lezione.getData());
        bean.setCosto(lezione.getCosto());
        bean.setStrumento(lezione.getStrumento());
        bean.setOrariDisponibili(orariValidi != null ? new ArrayList<>(orariValidi) : new ArrayList<>());
        return bean;
    }

    private PrenotazioneBean convertiPrenotazioneBean(Prenotazione prenotazione) {
        PrenotazioneBean bean = new PrenotazioneBean();
        bean.setPrenotazioneID(prenotazione.getPrenotazioneID());
        bean.setInsegnante(prenotazione.getNomeInsegnante());
        bean.setData(prenotazione.getDataPrenotazione());
        bean.setOra(prenotazione.getOrarioScelto());
        bean.setStatoPrenotazione(prenotazione.getStatoPrenotazione());
        bean.setStudente(prenotazione.getStudente() != null
                ? prenotazione.getStudente().getUserName()
                : "");

        if (prenotazione.getLezione() != null) {
            bean.setLezioneID(prenotazione.getLezione().getLezioneID());
        }
        return bean;
    }

    private NotificheBean convertiNotificheBean(Notifica notifica) {
        NotificheBean bean = new NotificheBean();
        bean.setNotificheID(notifica.getNotificaID());
        bean.setDestinatario(notifica.getDestinatario() != null
                ? notifica.getDestinatario().getUserName()
                : "");
        bean.setMessaggio(notifica.getMessaggio());
        return bean;
    }

    private LocalDateTime adesso() {
        return LocalDateTime.now(ZONA_ITALIA);
    }

    private LocalDate oggi() {
        return LocalDate.now(ZONA_ITALIA);
    }

    private Utente getUtenteAutenticato() {
        Utente utente = gestoreSessione.getUtente();
        if (utente == null || utente.getUserID() == null) {
            return null;
        }
        return utente;
    }

    private void inviaNotifica(Utente destinatario, String messaggio) {
        if (destinatario == null) {
            return;
        }
        getNotificheDAO().salvaNotifica(modelFactory.creaNotifica(destinatario, messaggio, oggi()));
    }

    private LezioniDAO getLezioniDAO() {
        LezioniDAO lezioniDAO = factoryDAO.creaLezioniDAO();
        if (lezioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la LezioniDAO.");
        }
        return lezioniDAO;
    }

    private PrenotazioniDAO getPrenotazioniDAO() {
        PrenotazioniDAO prenotazioniDAO = factoryDAO.creaPrenotazioniDAO();
        if (prenotazioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la PrenotazioniDAO.");
        }
        return prenotazioniDAO;
    }

    private NotificheDAO getNotificheDAO() {
        NotificheDAO notificheDAO = factoryDAO.creaNotificheDAO();
        if (notificheDAO == null) {
            throw new IllegalStateException("Impossibile creare la NotificheDAO.");
        }
        return notificheDAO;
    }
}
