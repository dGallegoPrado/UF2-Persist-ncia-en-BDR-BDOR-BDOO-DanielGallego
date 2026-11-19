package exercicijdbc;

public class Esports {
    String nomEsport="";
    int codEsport=0;

    public Esports(String pnomEsport){
        nomEsport=pnomEsport;
    }

    public Esports(int codEsport, String nomEsport) {
        this.codEsport = codEsport;
        this.nomEsport = nomEsport;
    }

    public int getCodEsport() { return codEsport; }
    public void setCodEsport(int codEsport) { this.codEsport = codEsport; }
    public String getNomEsport() { return nomEsport; }
    public void setNomEsport(String nomEsport) { this.nomEsport = nomEsport; }

    @Override
    public String toString() {
        return codEsport + " - " + nomEsport;
    }
}
