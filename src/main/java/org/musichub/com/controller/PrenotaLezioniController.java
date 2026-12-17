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

public class PrenotaLezioniController {

    private static Integer idLezioneCorrente;

    public PrenotaLezioniController() {}

    // ==========================================================================
    public List<LezioneBean> getLezioni(FiltriBean filtriBean) {

        LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
        if (lezioniDAO == null) {
            throw new NullPointerException("Non è possibile creare la dao");
        }
        List<Lezione> lezioni = lezioniDAO.cercaLezione(
                filtriBean.getData(),
                filtriBean.getStrumento(),
                filtriBean.getGenere()
        );

        List<LezioneBean> lezioneBeanList = new ArrayList<>();
        for (Lezione lezione : lezioni) {
            lezioneBeanList.add(convertiInBean(lezione));
        }

        return lezioneBeanList;
    }

    public void selezionaLezione(LezioneBean lezioneBean) {
        if (lezioneBean != null) {
            idLezioneCorrente = lezioneBean.getId();
        }
    }

    public LezioneBean getLezioneSelezionata() {
        if (idLezioneCorrente == null) {
            return null;
        }

        LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
        if (lezioniDAO == null) {
            throw new NullPointerException("Non è possibile creare la dao");
        }

        Lezione lezione = lezioniDAO.cercaLezionePerId(idLezioneCorrente);

        if (lezione == null) {
            return null;
        }

        return convertiInBean(lezione);
    }
    // ==========================================================================

    private LezioneBean convertiInBean(Lezione lezione) {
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

    // ==========================================================================

    public void eseguiPrenotazione(PagamentoBean pagamentoBean, LezioneBean lezioneBean) {
        LezioniDAO lezioneDao = FactoryDAO.getInstance().creaLezioniDAO();
        Lezione lezione = lezioneDao.cercaLezionePerId(idLezioneCorrente);

        Pagamento nuovoPagamento = new Pagamento(LocalDate.now(), lezione.getCosto());
        boolean pagamentoRiuscito = this.eseguiPagamento(nuovoPagamento, pagamentoBean);
        if (!pagamentoRiuscito) {
            throw new IllegalStateException("Pagamento rifiutato. Riprova.");
        }
        Studente studenteCorrente = GestoreSessione.getInstance().getStudente();
        LocalTime orarioScelto = lezioneBean.getOrario();

        this.salvaPrenotazione(studenteCorrente, lezione, orarioScelto, nuovoPagamento);
    }

    private boolean eseguiPagamento(Pagamento pagamento, PagamentoBean datiCarta) {
        if (pagamento == null || pagamento.getImporto() == null || pagamento.getImporto() <= 0) {
            return false;
        }
        return !"0000000000000000".equals(datiCarta.getNumeroCarta());
    }

    private void salvaPrenotazione(Studente studente, Lezione lezione, LocalTime orarioScelto, Pagamento pagamento) {
        PrenotazioniDAO prenotazioniDAO = FactoryDAO.getInstance().creaPrenotazioniDAO();
        if (prenotazioniDAO == null) {
            throw new IllegalStateException("Impossibile creare la PrenotazioniDAO.");
        }

        Prenotazione nuovaPrenotazione = new Prenotazione(studente, lezione, orarioScelto);

        prenotazioniDAO.salvaPrenotazione(nuovaPrenotazione);
        System.out.println(prenotazioniDAO.cercaPrenotazioni(studente.getUserID()));
    }
}
