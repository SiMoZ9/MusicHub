import controller.PrenotaLezioniController;
import dao.CreatorDAO;
import dao.FactoryDAO;
import dao.demo.DemoDAOFactory;
import enumerator.ModalitaPrersistenza;

public class Main {
    static void main(String[] args) {
        ModalitaPrersistenza per = ModalitaPrersistenza.DEMO;


        FactoryDAO f = CreatorDAO.creaFactory(per);
    }
}
