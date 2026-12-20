package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.bean.PagamentoBean;
import org.musichub.com.bean.PrenotazioneBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.enumerator.TipoUtente;
import org.musichub.com.model.*;
import org.musichub.com.utils.GestoreSessione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PrenotaLezioniController {


    public List<LezioneBean> getLezioni(FiltriBean filtriBean) {
        if (filtriBean == null) {
            return List.of();
        }

        List<Lezione> lezioni = getLezioniDAO().cercaLezione(
                filtriBean.getData(),
                filtriBean.getStrumento(),
                filtriBean.getGenere()
        );

        List<LezioneBean> lezioneBeanList = new ArrayList<>();
        for (Lezione lezione : lezioni) {
            if ((lezione != null && lezione.haOrariDisponibili()) &&
                    !verificaLezionePrenotata(GestoreSessione.getInstance().getStudente(), lezione.getLezioneID())) {
                lezioneBeanList.add(convertiLezioneBean(lezione));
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

        return convertiLezioneBean(lezione);
    }

    public void eseguiPrenotazione(PagamentoBean pagamentoBean, LezioneBean lezioneBean) {
        if (pagamentoBean == null) {
            throw new IllegalArgumentException("Dati di pagamento mancanti");
        }

        if (lezioneBean == null || lezioneBean.getId() == null) {
            throw new IllegalStateException("Nessuna lezione selezionata");
        }

        LocalTime orarioScelto = lezioneBean.getOrario();
        if (orarioScelto == null) {
            throw new IllegalArgumentException("Seleziona un orario prima di procedere al pagamento");
        }

        LocalDate dataScelta = lezioneBean.getData();


        Lezione lezione = getLezioniDAO().cercaLezionePerId(lezioneBean.getId());
        if (lezione == null) {
            throw new IllegalStateException("Lezione non trovata.");
        }

        Studente studenteCorrente = GestoreSessione.getInstance().getStudente();
        if (studenteCorrente == null) {
            throw new IllegalStateException("Nessuno studente autenticato in sessione.");
        }

        Pagamento nuovoPagamento = new Pagamento(LocalDate.now(), lezione.getCosto());
        if (!this.eseguiPagamento(nuovoPagamento, pagamentoBean)) {
            throw new IllegalStateException("Pagamento rifiutato. Riprova.");
        }

        this.salvaPrenotazione(studenteCorrente, lezione, orarioScelto, dataScelta);
    }

    // ============================ METODI PRENOTAZIONE =====================================

    public List<PrenotazioneBean> getPrenotazioniAttive() {
        Utente utente = GestoreSessione.getInstance().getUtente();
        if (utente == null || utente.getUserID() == null) {
            return List.of();
        }

        List<Prenotazione> prenotazioni = getPrenotazioniDAO().cercaPrenotazioni(utente.getUserID());
        List<PrenotazioneBean> prenotazioniBean = new ArrayList<>();


        if (prenotazioni == null) {
            return prenotazioniBean;
        }

        for (Prenotazione p : prenotazioni) {
            System.out.println(p);
            System.out.println(p.isPrenotazioneAncoraValida());
            System.out.println(utente.miaPrenotazione(p));
            if (p != null && p.isPrenotazioneAncoraValida() && utente.miaPrenotazione(p)) {
                System.out.println(p);
                prenotazioniBean.add(convertiPrenotazioneBean(p));
            }
        }
        return prenotazioniBean;
    }

    // ============================ METODI PRIVATI ==========================================

    // ============================ METODI PRIVATI PRENOTAZIONE =============================

    private boolean eseguiPagamento(Pagamento pagamento, PagamentoBean datiCarta) {
        if (pagamento == null || pagamento.getImporto() == null || pagamento.getImporto() <= 0) {
            return false;
        }
        return datiCarta.getNumeroCarta() != null
                && !"0000000000000000".equals(datiCarta.getNumeroCarta());
    }

    private void salvaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto, LocalDate data) {
        PrenotazioniDAO prenotazioniDAO = FactoryDAO.getInstance().creaPrenotazioniDAO();
        if (prenotazioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la PrenotazioniDAO.");
        }

        Prenotazione nuovaPrenotazione = new Prenotazione(studente, lezione, orarioScelto, data);
        prenotazioniDAO.salvaPrenotazione(nuovaPrenotazione);
        lezione.prenotaOrario(orarioScelto);
        studente.aggiungiPrenotazione(nuovaPrenotazione);
    }

    private LezioneBean convertiLezioneBean(Lezione lezione) {
        LezioneBean bean = new LezioneBean();

        bean.setId(lezione.getLezioneID());
        bean.setNomeInsegnante(lezione.getNomeInsegnante());
        bean.setData(lezione.getData());
        bean.setCosto(lezione.getCosto());
        bean.setStrumento(lezione.getStrumento());

        if (lezione.getOrariDisponibili() != null) {
            bean.setOrariDisponibili(new ArrayList<>(lezione.getOrariDisponibili()));
        } else {
            bean.setOrariDisponibili(new ArrayList<>());
        }

        return bean;
    }

    private PrenotazioneBean convertiPrenotazioneBean(Prenotazione prenotazione) {
        PrenotazioneBean bean = new PrenotazioneBean();

        bean.setPrenotazioneID(prenotazione.getPrenotazioneID());
        bean.setInsegnante(prenotazione.getNomeInsegnante());
        bean.setData(prenotazione.getDataPrenotazione());
        bean.setOra(prenotazione.getOrarioScelto());
        bean.setStatoPrenotazione(prenotazione.getStatoPrenotazione());
        bean.setLezioneID(prenotazione.getLezione().getLezioneID());


        if (prenotazione.isPrenotazioneAncoraValida()) {
            bean.setData(prenotazione.getDataPrenotazione());
        }
        return bean;
    }

    private Boolean verificaLezionePrenotata(Studente studente, Integer lezioneID) {
        List<Prenotazione> prenotazioni = studente.getPrenotazioniEffettuate();
        if (prenotazioni != null) {
            for (Prenotazione p : prenotazioni) {
                if (Objects.equals(p.getLezione().getLezioneID(), lezioneID)) {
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
            throw new IllegalStateException("Impossibile creare la LezioniDAO.");
        }
        return prenotazioniDAO;
    }
    // =========================================================================================
}
