package exercicijdbc;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
public class Controller {
	Connection conn;


	public static void main(String[] args) { 
		System.out.println("Current directory (aquí heu de posar el XML): " + System.getProperty("user.dir"));
		Controller controller = new Controller();
		controller.init();
	}

	private void init() {
    boolean sortir = false;
	this.conn = ConnectionManager.getConnection("exercicijbc/database.xml");    if (conn == null) {
        System.out.println("No s'ha pogut connectar a la base de dades.");
        return;
    }
    App mainView = new App();
    EsportsDAO esportDAO = new EsportsDAO(conn);
    DeportistasDAO deportistaDAO = new DeportistasDAO(conn);

    while (!sortir) {
        int option = mainView.mainMenu();
        switch (option) {
            case 1:
                esportDAO.add(mainView.esportForm());
                break;
            case 2:
                mainView.llistaEsports(esportDAO.getAll());
                int idEsp = mainView.demanaEsport();
                deportistaDAO.add(mainView.atletaForm(idEsp));
                break;
            case 3:
                mainView.llistaEsports(esportDAO.getAll());
                int idEsport = mainView.demanaEsport();
                mainView.llistaAtletes(deportistaDAO.getByEsport(idEsport));
                break;
            case 0:
                sortir = true;
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                break;
            default:
                System.out.println("Opció no vàlida");
                break;
        }
    }
}
}