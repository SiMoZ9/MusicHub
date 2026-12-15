package org.musichub.com.controller;

import org.musichub.com.bean.FiltriBean;
import org.musichub.com.bean.LezioneBean;
import org.musichub.com.dao.CreatorDAO;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.dao.LezioniDAO;
import org.musichub.com.enumerator.ModalitaPrersistenza;
import org.musichub.com.model.Lezione;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PrenotaLezioniController {
    public PrenotaLezioniController() {}

    public List<LezioneBean> getLezioni(FiltriBean filtriBean) {
        FactoryDAO factoryDAO = CreatorDAO.creaFactory(ModalitaPrersistenza.DEMO);
        LezioniDAO lezioniDAO = factoryDAO.creaLezioniDAO();
        List<Lezione> lezioni = lezioniDAO.cercaLezione(filtriBean.getData(), filtriBean.getStrumento(), filtriBean.getGenere());
        List<LezioneBean> lezioneBeanList = new ArrayList<>();

        for (Lezione lezione: lezioni) {
            LezioneBean bean = new LezioneBean();
            bean.setId(lezione.getLezioneID());
            bean.setNomeInsegnante(lezione.getInsegnante().getNome());
            bean.setData(lezione.getData());
            bean.setCosto(lezione.getCosto());
            bean.setOrariDisponibili(lezione.getOrariDisponibili());
            lezioneBeanList.add(bean);
        }

        System.out.println(lezioneBeanList);

        return lezioneBeanList;
    }

    public List<LocalTime> getOrari() {
        return List.of();
    }
}
