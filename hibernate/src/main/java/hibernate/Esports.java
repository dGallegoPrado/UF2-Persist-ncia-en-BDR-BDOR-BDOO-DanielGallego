package hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity 
@Table(name = "deportes")

public class Esports {
    ///String nomEsport="";
    //private int codEsport=0;

    @Id
    //id autocremental
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column (name= "cod")
    private  int cod;
    
    @Column (name="nombre")
    private String nombre;

    public Esports(){}

    public Esports(String nombre){
        this.nombre=nombre;
    }
    public int getCodEsport() { return cod; }
    public String getNombreEsport() { return nombre; }
    public void setNombreEsport(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return cod + " - " + nombre;
    }
}
