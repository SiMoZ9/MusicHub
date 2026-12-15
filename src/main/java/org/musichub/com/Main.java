package org.musichub.com;

import org.musichub.com.dao.CreatorDAO;
import org.musichub.com.dao.FactoryDAO;
import org.musichub.com.enumerator.ModalitaPrersistenza;

public class Main {
    static void main(String[] args) {
        ModalitaPrersistenza per = ModalitaPrersistenza.DEMO;


        FactoryDAO f = CreatorDAO.creaFactory(per);
    }
}
