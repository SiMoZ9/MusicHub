package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.model.Lezione;

import java.util.ArrayList;
import java.util.List;

public class PrenotaLezioniController {

    private static Integer idLezioneCorrente;

    public PrenotaLezioniController() {}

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
}
