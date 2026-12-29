    package org.musichub.com.controller;

    import org.musichub.com.bean.*;
    import org.musichub.com.dao.FactoryDAO;
    import org.musichub.com.dao.LezioniDAO;
    import org.musichub.com.dao.NotificheDAO;
    import org.musichub.com.dao.PrenotazioniDAO;
    import org.musichub.com.model.*;
    import org.musichub.com.observer.PrenotazioneSubject;
    import org.musichub.com.observer.PrenotazioneSubjectFactory;
    import org.musichub.com.utils.GestoreSessione;

    import java.time.LocalDateTime;
    import java.time.LocalTime;
    import java.time.ZoneId;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Objects;

    public class PrenotaLezioniController {

        private static final ZoneId ZONA_ITALIA = ZoneId.of("Europe/Rome");

        public List<LezioneBean> getLezioni(FiltriBean filtriBean) {
            if (filtriBean == null || filtriBean.getData() == null) {
                return new ArrayList<>();
            }

            LocalDateTime adesso = LocalDateTime.now(ZONA_ITALIA);

            if (filtriBean.getData().isBefore(adesso.toLocalDate())) {
                return new ArrayList<>();
            }

            List<Lezione> lezioni = getLezioniDAO().cercaLezione(
                    filtriBean.getData(),
                    filtriBean.getStrumento(),
                    filtriBean.getGenere()
            );
            if (lezioni == null) {
                return new ArrayList<>();
            }

            Studente studenteCorrente = GestoreSessione.getInstance().getStudente();
            List<LezioneBean> lezioneBeanList = new ArrayList<>();

            for (Lezione lezione : lezioni) {
                if (lezione == null) {
                    continue;
                }

                List<LocalTime> orariPrenotabili = lezione.getOrariPrenotabili(adesso);

                if (!orariPrenotabili.isEmpty()
                        && !verificaLezionePrenotata(studenteCorrente, lezione.getLezioneID())) {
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

            List<LocalTime> orariPrenotabili = lezione.getOrariPrenotabili(LocalDateTime.now(ZONA_ITALIA));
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

            Studente studenteCorrente = GestoreSessione.getInstance().getStudente();
            if (studenteCorrente == null) {
                throw new IllegalStateException("Nessuno studente autenticato in sessione.");
            }

            if (verificaLezionePrenotata(studenteCorrente, lezione.getLezioneID())) {
                throw new IllegalStateException("Hai già prenotato questa lezione.");
            }

            LocalDateTime adesso = LocalDateTime.now(ZONA_ITALIA);
            if (!lezione.isOrarioPrenotabile(orarioScelto, adesso)) {
                throw new IllegalStateException("La fascia oraria selezionata non è più prenotabile.");
            }

            Pagamento nuovoPagamento = new Pagamento(adesso.toLocalDate(), lezione.getCosto());
            if (!this.eseguiPagamento(nuovoPagamento, pagamentoBean)) {
                throw new IllegalStateException("Pagamento rifiutato. Riprova.");
            }

            this.salvaPrenotazione(studenteCorrente, lezione, orarioScelto);
        }

        // ============================ METODI PRENOTAZIONE =====================================

        public List<PrenotazioneBean> getPrenotazioniAttive() {
            Utente utente = GestoreSessione.getInstance().getUtente();
            if (utente == null || utente.getUserID() == null) {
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
            Utente utente = GestoreSessione.getInstance().getUtente();
            if (utente == null || utente.getUserID() == null) {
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

            Utente utente = GestoreSessione.getInstance().getUtente();
            if (!(utente instanceof Insegnante) || utente.getUserID() == null) {
                throw new IllegalStateException("Solo un insegnante autenticato può confermare la prenotazione.");
            }

            PrenotazioniDAO prenotazioniDAO = getPrenotazioniDAO();
            List<Prenotazione> prenotazioni = prenotazioniDAO.cercaPrenotazioni(utente.getUserID());
            if (prenotazioni == null) {
                throw new IllegalStateException("Prenotazione non trovata.");
            }

            for (Prenotazione prenotazione : prenotazioni) {
                if (prenotazione != null
                        && Objects.equals(prenotazione.getPrenotazioneID(), p.getPrenotazioneID())) {

                    if (!utente.miaPrenotazione(prenotazione) || !prenotazione.isPrenotazioneAncoraValida()) {
                        throw new IllegalStateException("Prenotazione non confermabile.");
                    }

                    prenotazione.conferma();
                    prenotazioniDAO.salvaPrenotazione(prenotazione);
                    PrenotazioneSubject subject = PrenotazioneSubjectFactory.creaPrenotazioneSubject();
                    subject.notificaAggiornamentoStato(prenotazione);

                    return;
                }
            }

            throw new IllegalStateException("Prenotazione non trovata.");
        }

        // ============================ METODI PRIVATI ==========================================

        private boolean eseguiPagamento(Pagamento pagamento, PagamentoBean datiCarta) {
            if (pagamento == null || pagamento.getImporto() == null || pagamento.getImporto() <= 0) {
                return false;
            }
            return datiCarta.getNumeroCarta() != null;
        }

        private void salvaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto) {
            PrenotazioniDAO prenotazioniDAO = getPrenotazioniDAO();

            Prenotazione nuovaPrenotazione = new Prenotazione(studente, lezione, orarioScelto, lezione.getData());
            prenotazioniDAO.salvaPrenotazione(nuovaPrenotazione);
            lezione.prenotaOrario(orarioScelto);
            studente.setPrenotazioni(nuovaPrenotazione);

            PrenotazioneSubject subject = PrenotazioneSubjectFactory.creaPrenotazioneSubject();
            subject.notificaNuovaPrenotazione(nuovaPrenotazione);
        }

        private LezioneBean convertiLezioneBean(Lezione lezione, List<LocalTime> orariValidi) {
            LezioneBean bean = new LezioneBean();

            bean.setId(lezione.getLezioneID());
            bean.setNomeInsegnante(lezione.getNomeInsegnante());
            bean.setData(lezione.getData());
            bean.setCosto(lezione.getCosto());
            bean.setStrumento(lezione.getStrumento());
            bean.setOrariDisponibili(new ArrayList<>(orariValidi));

            return bean;
        }

        private PrenotazioneBean convertiPrenotazioneBean(Prenotazione prenotazione) {
            PrenotazioneBean bean = new PrenotazioneBean();

            bean.setPrenotazioneID(prenotazione.getPrenotazioneID());
            bean.setInsegnante(prenotazione.getNomeInsegnante());
            bean.setData(prenotazione.getDataPrenotazione());
            bean.setOra(prenotazione.getOrarioScelto());
            bean.setStatoPrenotazione(prenotazione.getStatoPrenotazione());
            bean.setStudente(prenotazione.getStudente().getUserName());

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

        private boolean verificaLezionePrenotata(Studente studente, Integer lezioneID) {
            if (studente == null || lezioneID == null) {
                return false;
            }

            List<Prenotazione> prenotazioni = studente.getPrenotazioniEffettuate();
            if (prenotazioni != null) {
                for (Prenotazione p : prenotazioni) {
                    if (p != null
                            && p.getLezione() != null
                            && Objects.equals(p.getLezione().getLezioneID(), lezioneID)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private LezioniDAO getLezioniDAO() {
            LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
            if (lezioniDAO == null) {
                throw new IllegalStateException("Impossibile creare la LezioniDAO.");
            }
            return lezioniDAO;
        }

        private PrenotazioniDAO getPrenotazioniDAO() {
            PrenotazioniDAO prenotazioniDAO = FactoryDAO.getInstance().creaPrenotazioniDAO();
            if (prenotazioniDAO == null) {
                throw new IllegalStateException("Impossibile creare la PrenotazioniDAO.");
            }
            return prenotazioniDAO;
        }

        private NotificheDAO getNotificheDAO() {
            NotificheDAO notificheDAO = FactoryDAO.getInstance().creaNotificheDAO();
            if (notificheDAO == null) {
                throw new IllegalStateException("Impossibile creare la NotificheDAO.");
            }
            return notificheDAO;
        }
    }
