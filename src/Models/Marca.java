/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Models.Interfaces.SerializableJson;
import Exceptions.NumeroNegativoException;
import Exceptions.ParametroNuloException;
import Models.Interfaces.Identificable;
import java.util.UUID;

/**
 *
 * @author Alexander
 */
public class Marca implements SerializableJson, Identificable{
    public static final String separador = "-";
    private String idMarca;
    private String nombre;
    private String sitioWeb;
    private int compraMinima;
    private boolean incluyeIVA;
    
    public Marca(String nombre, String sitioWeb,int compraMinima, boolean incluyeIVA){
        this(UUID.randomUUID().toString(), nombre, sitioWeb, compraMinima, incluyeIVA);
    }
    public Marca(String id, String nombre, String sitioWeb,int compraMinima, boolean incluyeIVA){
        this.setNombre(nombre);
        this.idMarca = id;
        this.setCompraMinima(compraMinima);
        this.setSitioWeb(sitioWeb);
        this.incluyeIVA = incluyeIVA;
    }
    public Marca(){}

    public String getSitioWeb() {
        return sitioWeb;
    }
    public void setNombre(String nombre){
        if(nombre == null || nombre.isEmpty())
            throw new ParametroNuloException("Nombre marca");
        else{
            this.nombre = nombre;
        }
    }
    public void setID(String id){
        if(id == null || id.isEmpty()){
            throw new ParametroNuloException("ID marca");
        }
        else{
            UUID.fromString(id);
            this.idMarca = id;
        }
    }

    
    public void setSitioWeb(String sitioWeb) {
        if(sitioWeb == null){
            throw new ParametroNuloException("Sitio web");
        }
        else{
            this.sitioWeb = sitioWeb;
        }
    }
    public int getCompraMinima() {
        return compraMinima;
    }

    public void setCompraMinima(int compraMinima){
        if(compraMinima < 0){
            throw new NumeroNegativoException("Compra minima");
        }
        else{
            this.compraMinima = compraMinima;
        }
    }

    public void setIncluyeIva(boolean incluyeIva){
        this.incluyeIVA = incluyeIva;
    }
    public boolean incluyeIVA() {
        return incluyeIVA;
    }
    
    public String getNombre() {
        return nombre;
    }

    public String getIdMarca() {
        return idMarca;
    }

    @Override
    public String getId() {
        return idMarca;
    }
    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.getNombre());
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Marca)) return false;
        Marca otro = (Marca)obj;
        return this.getIdMarca().equals(otro.getIdMarca());
    }
    
}
