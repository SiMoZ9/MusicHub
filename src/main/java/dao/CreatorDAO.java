package dao;

import dao.db.DBDaoFactory;
import dao.demo.DemoDAOFactory;
import dao.filesystem.FileSystemDAOFactory;
import enumerator.ModalitaPrersistenza;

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
