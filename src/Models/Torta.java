/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.NumeroNegativoException;
import Enums.EMarcaFabricadoras;
import Enums.ESolucionesAExcepciones;
import Enums.ETiposCondiciones;
import Enums.ETipoPirotecnia;
import static Enums.ETiposCondiciones.ALREDEDOR;
import static Enums.ETiposCondiciones.ES_MAYOR;
import static Enums.ETiposCondiciones.ES_MENOR;

/**
 *
 * @author Alexander
 */
public class Torta extends Pirotecnia{
    private int numeroTiros;

    public Torta(int numeroTiros, EMarcaFabricadoras marcaFabricadora, String nombre, String id, ETipoPirotecnia tipoPirotecnia, String imgURL, double puntuacionCalidad){
        super(marcaFabricadora, nombre, id, tipoPirotecnia, imgURL, puntuacionCalidad);
        setNumeroTiros(numeroTiros);
    }

    public Torta() {
    }
 
    public int getNumeroTiros() {
        return numeroTiros;
    }

    public void setNumeroTiros(int numeroTiros){
        if(numeroTiros < 0){
            throw new NumeroNegativoException("Numero tiros");
        }
        else{
            this.numeroTiros = numeroTiros;
        }
    }

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Torta ");
        sb.append(super.toString());
        sb.append(this.getNumeroTiros()).append(" tiros. ");
        sb.append("ID: ").append(super.getNumeroDeProducto());
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj){
        if(!super.equals(obj))return false;
        Torta otro = (Torta)obj;
        return otro.getNumeroTiros() == otro.getNumeroTiros();
    }
    
    // Filtraciones 
    public boolean verificarCondicionTiros(ETiposCondiciones tipoComparacion,int numeroTiros, int variacion){
        boolean cumpleEstaTorta = false;
        switch (tipoComparacion){
            case ES_MAYOR:
                cumpleEstaTorta = this.esTirosMayorIgualA(numeroTiros);
                break;
            case ES_MENOR:
                cumpleEstaTorta = this.esTirosMenorIgualA(numeroTiros);
                break;
            case ALREDEDOR:
                cumpleEstaTorta = this.esTirosAlrededorDe(numeroTiros, variacion);
        }
        return cumpleEstaTorta;
    }
    
    private boolean esTirosMayorIgualA(int numeroTiros){
        return this.getNumeroTiros() >= numeroTiros;
    }
    private boolean esTirosMenorIgualA(int numeroTiros){
        return this.getNumeroTiros() <= numeroTiros ;
    }
    private boolean esTirosAlrededorDe(int numeroTiros, int variacion){
        return this.getNumeroTiros() + variacion >= numeroTiros && this.getNumeroTiros() - variacion <= numeroTiros;
    }
}
