package hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "deportistas")

public class Deportistas {
    //int codDeporista=0;
    //String nomDeporista="";
    //int codEsport=0;

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    
    @Column (name = "cod")
    private int cod;

    @Column (name = "nombre")
    private String nombre;

    @Column (name = "cod_deporte")
    private int codEsport;

    public Deportistas() {}

    public Deportistas(String nombre, int codEsport) {
        this.nombre = nombre;
        this.codEsport = codEsport;
    }

    public int getCodDeportistas() { return cod; }
    public String getNomDeportistas() { return nombre; }
    public Integer getCodEsport() { return codEsport; }

    public void setNombreDeportistas(String nombre) { this.nombre = nombre; }
    public void setCodEsport(Integer codEsport) { this.codEsport = codEsport; }

    @Override
    public String toString() {
        return cod + " - " + nombre;
    }
}
