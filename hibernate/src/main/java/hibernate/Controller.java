package hibernate;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Controller {

    private SessionFactory factory;

    public static void main(String[] args) {
        new Controller().init();
    }

    private void init() {
        factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        App mainView = new App();
        boolean sortir = false;

        while (!sortir) {
            switch (mainView.mainMenu()) {
                case 1:
                    guardar(mainView.esportForm());
                    break;
                case 2:
                    mainView.llistaEsports(getEsports());
                    int idEsp = mainView.demanaEsport();
                    guardar(mainView.atletaForm(idEsp));
                    break;
                case 3:
                    mainView.llistaEsports(getEsports());
                    int idEsport = mainView.demanaEsport();
                    mainView.llistaAtletes(getAtletesPerEsport(idEsport));
                    break;
                case 4:
                    mainView.llistaEsports(getEsports());
                    int id = mainView.demanaEsport();
                    String nouNom = mainView.esportForm().getNombreEsport();
                    modificarEsport(id, nouNom);
                    break;
                case 0:
                    sortir = true;
                    factory.close();
                    break;
                default:
                    System.out.println("Opció no vàlida");
            }
        }
    }

    // ---------- INSERT ----------
    private void guardar(Object entitat) {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(entitat);   // aquí se genera el INSERT
                tx.commit();
            } catch (RuntimeException e) {
                tx.rollback();
                throw e;
            }
        }
    }

    // ---------- SELECT todos los depportes ----------
    private List<Esports> getEsports() {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM Esports ORDER BY cod", Esports.class)
                          .getResultList();
        }
    }

    // ----------  atletas de un deporte SELECT con filtro ----------
    private List<Deportistas> getAtletesPerEsport(int idEsport) {
        try (Session session = factory.openSession()) {
            return session.createQuery(
                    "FROM Deportistas WHERE codEsport = :id ORDER BY nombre", Deportistas.class)
                    .setParameter("id", idEsport)
                    .getResultList();
        }
    }

    // ---------- UPDATE ----------
    private void modificarEsport(int id, String nouNom) {
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();
            Esports e = session.get(Esports.class, id);   
            if (e != null) {
                e.setNombreEsport(nouNom);                
            }
            tx.commit();                                  
        }
    }
}