package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.bean.PagamentoBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.dao.PrenotazioniDAO;
import org.musichub.com.model.Lezione;
import org.musichub.com.model.Pagamento;
import org.musichub.com.model.Prenotazione;
import org.musichub.com.model.Studente;
import org.musichub.com.utils.GestoreSessione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PrenotaLezioniController {

    private static Integer idLezioneCorrente;
    private static LocalTime orarioCorrente;

    public PrenotaLezioniController() {}

    private LezioniDAO getLezioniDAO() {
        LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
        if (lezioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la LezioniDAO.");
        }
        return lezioniDAO;
    }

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
                    !verificaLezionePrenotata(GestoreSessione.getInstance().getStudente(), lezione.getLezioneID()))
                lezioneBeanList.add(convertiInBean(lezione));
        }
        return lezioneBeanList;
    }

    public void selezionaLezione(LezioneBean lezioneBean) {
        if (lezioneBean != null) {
            idLezioneCorrente = lezioneBean.getId();
            orarioCorrente = lezioneBean.getOrario();
        }
    }


    public LezioneBean getLezioneSelezionata() {
        if (idLezioneCorrente == null) {
            return null;
        }

        Lezione lezione = getLezioniDAO().cercaLezionePerId(idLezioneCorrente);
        if (lezione == null) {
            return null;
        }

        LezioneBean bean = convertiInBean(lezione);
        bean.setOrario(orarioCorrente);
        return bean;
    }

    public void eseguiPrenotazione(PagamentoBean pagamentoBean, LezioneBean lezioneBean) {
        if (pagamentoBean == null) {
            throw new IllegalArgumentException("Dati di pagamento mancanti");
        }

        if (idLezioneCorrente == null) {
            throw new IllegalStateException("Nessuna lezione selezionata");
        }

        Lezione lezione = getLezioniDAO().cercaLezionePerId(idLezioneCorrente);
        if (lezione == null) {
            throw new IllegalStateException("Lezione non trovata.");
        }

        LocalTime orarioScelto = (lezioneBean != null && lezioneBean.getOrario() != null) ? lezioneBean.getOrario() : orarioCorrente;
        if (orarioScelto == null) {
            throw new IllegalArgumentException("Seleziona un orario prima di procedere al pagamento");
        }


        Studente studenteCorrente = GestoreSessione.getInstance().getStudente();
        if (studenteCorrente == null) {
            throw new IllegalStateException("Nessuno studente autenticato in sessione.");
        }

        Pagamento nuovoPagamento = new Pagamento(LocalDate.now(), lezione.getCosto());
        if (!this.eseguiPagamento(nuovoPagamento, pagamentoBean)) {
            throw new IllegalStateException("Pagamento rifiutato. Riprova.");
        }

        this.salvaPrenotazione(studenteCorrente, lezione, orarioScelto);
        orarioCorrente = null;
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

    private void salvaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto) {
        PrenotazioniDAO prenotazioniDAO = FactoryDAO.getInstance().creaPrenotazioniDAO();
        if (prenotazioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la PrenotazioniDAO.");
        }

        Prenotazione nuovaPrenotazione = new Prenotazione(studente, lezione, orarioScelto);
        prenotazioniDAO.salvaPrenotazione(nuovaPrenotazione);
        lezione.prenotaOrario(orarioScelto);
        studente.aggiungiPrenotazione(nuovaPrenotazione);

        System.out.println(prenotazioniDAO.cercaPrenotazioni(studente.getUserID()));
    }

    private LezioneBean convertiInBean(Lezione lezione) {
        LezioneBean bean = new LezioneBean();
        List<LocalTime> orariDispoinibili = new ArrayList<>(lezione.getOrariDisponibili());

        bean.setId(lezione.getLezioneID());
        bean.setNomeInsegnante(lezione.getNomeInsegnante());
        bean.setData(lezione.getData());
        bean.setCosto(lezione.getCosto());
        bean.setStrumento(lezione.getStrumento()) ;

        if (lezione.getOrariDisponibili() != null) {
            bean.setOrariDisponibili(orariDispoinibili);
        } else {
            bean.setOrariDisponibili(new ArrayList<>());
        }

        return bean;
    }

    private Boolean verificaLezionePrenotata(Studente studente, Integer lezioneID) {
        List<Prenotazione> prenotazioni = studente.getPrenotazioniEffettuate();
        if (prenotazioni != null)
            for (Prenotazione p: prenotazioni) {
                if (Objects.equals(p.getLezione().getLezioneID(), lezioneID)) {
                    return true;
                }
            }
        return false;
    }
    // =========================================================================================
}
