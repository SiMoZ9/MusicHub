package org.musichub.com.utils;

import org.musichub.com.dao.FactoryDAO;


public class FactoryConfig {
    private FactoryConfig() {
    }


    private static FactoryDAO factoryDao;

    public static void impostaFactory(FactoryDAO newdaoFactory) {
        factoryDao = newdaoFactory;
    }

    public static FactoryDAO getDaoFactory(){
        return factoryDao;
    }
}