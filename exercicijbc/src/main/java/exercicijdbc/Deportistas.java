package exercicijdbc;

public class Deportistas {
    int codDeporista=0;
    String nomDeporista="";
    int codEsport=0;

    public Deportistas(String pnomDeporista, int pcodEsport) {
        nomDeporista = pnomDeporista;
        codEsport = pcodEsport;
    }

    public Deportistas(int pcodDeporista, String pnomDeporista, int pcodEsport) {
        codDeporista = pcodDeporista;
        nomDeporista = pnomDeporista;
        codEsport = pcodEsport;
    }

    public int getCodDeporista() { return codDeporista; }
    public String getnNomDeporista() { return nomDeporista; }
    public int getcodEsport() { return codEsport; }

    @Override
    public String toString() {
        return codDeporista + " - " + nomDeporista;
    }
}
