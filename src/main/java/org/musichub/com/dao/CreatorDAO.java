package org.musichub.com.dao;

import org.musichub.com.dao.db.DBDaoFactory;
import org.musichub.com.dao.demo.DemoDAOFactory;
import org.musichub.com.dao.filesystem.FileSystemDAOFactory;
import org.musichub.com.enumerator.ModalitaPrersistenza;

public class CreatorDAO {
    private CreatorDAO() {}

    public static FactoryDAO creaFactory(ModalitaPrersistenza tipo) {
        return switch (tipo) {
            case DEMO -> new DemoDAOFactory();
            case DB -> new DBDaoFactory();
            case FILESYSTEM -> new FileSystemDAOFactory();
        };
    }
}
