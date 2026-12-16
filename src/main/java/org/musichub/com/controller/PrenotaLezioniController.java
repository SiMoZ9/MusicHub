package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.model.Lezione;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PrenotaLezioniController {
    private static Integer idLezioneCorrente;

    public PrenotaLezioniController() {
    }

    public List<LezioneBean> getLezioni(FiltriBean filtriBean) {
        LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
        if (lezioniDAO == null) {
            throw new IllegalStateException("Non è possibile creare la dao");
        }
        List<Lezione> lezioni = lezioniDAO.cercaLezione(filtriBean.getData(), filtriBean.getStrumento(), filtriBean.getGenere());
        if (lezioni == null) {
            throw new IllegalStateException("Errore");
        }
        List<LezioneBean> lezioneBeanList = new ArrayList<>();

        for (Lezione lezione : lezioni) {
            LezioneBean bean = new LezioneBean();
            bean.setId(lezione.getLezioneID());
            bean.setNomeInsegnante(lezione.getNomeInsegnante());
            bean.setData(lezione.getData());
            bean.setCosto(lezione.getCosto());
            bean.setOrariDisponibili(lezione.getOrariDisponibili());
            lezioneBeanList.add(bean);
        }

        return lezioneBeanList;
    }

    public void selezionaLezione(LezioneBean lezioneBean) {
        if (lezioneBean != null) {
            idLezioneCorrente = lezioneBean.getId();
        }
    }

    public List<LocalTime> getOrari() {
        // 3. Usa idLezioneCorrente al posto di lezioneBean
        if (idLezioneCorrente == null) {
            return List.of();
        }
        LezioniDAO lezioniDAO = FactoryDAO.getInstance().creaLezioniDAO();
        Lezione lezione = lezioniDAO.cercaLezionePerId(idLezioneCorrente);

        if (lezione != null && lezione.getOrariDisponibili() != null) {
            return new ArrayList<>(lezione.getOrariDisponibili()); // Copia difensiva[span_0](start_span)[span_0](end_span)
        }
        return List.of();
    }
}