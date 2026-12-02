package hibernate;
import java.util.List;
import java.util.Scanner;
/**
 * Hello world!
 *
 */
public class App {
    Scanner sc= new Scanner(System.in);
    /**
     * @return
     */
   public int mainMenu() {
    System.out.println("1. Afegir esport\n2. Afegir atleta\n3. Llistar els atletes per esport\n4. Modificar esport\n0. Sortir");
    return Integer.parseInt(sc.nextLine());
}

    public Esports esportForm() {
        System.out.println("---Afegir esport---");
        System.out.println("Introdueix el nom del nou esport: ");
        String nom = sc.nextLine();
        return new Esports(nom);
    }

    public int demanaEsport() {
    System.out.println("Introdueix l'ID de l'esport: ");
    return Integer.parseInt(sc.nextLine());
    }
    
    public void llistaEsports(List<Esports> esports) {
        System.out.println("---Esports---");
        for (Esports e : esports) {
            System.out.println(e); 
        }
    }
    public Deportistas atletaForm(int idEsport) {
    System.out.println("---Afegir atleta---");
    System.out.println("Introdueix el nom de l'atleta: ");
    String nom = sc.nextLine();
    return new Deportistas(nom, idEsport);
}

    public void llistaAtletes(List<Deportistas> atletes) {
        System.out.println("---Atletes---");
        if (atletes.isEmpty()) {
            System.out.println("No hi ha atletes en aquest esport.");
        }
        for (Deportistas a : atletes) {
            System.out.println(a);
        }
}
}
