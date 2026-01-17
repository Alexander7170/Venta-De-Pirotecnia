/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Models.Interfaces.SerializableJson;
import Exceptions.NumeroNegativoException;
import Models.Interfaces.Identificable;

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

    public Marca(String nombre, String idMarca, int compraMinima, boolean incluyeIVA)
            throws IllegalArgumentException, NumeroNegativoException{
        this.setNombre(nombre);
        this.setIdMarca(idMarca);
        this.setCompraMinima(compraMinima);
        this.sitioWeb = null;
        this.incluyeIVA = incluyeIVA;
    }
    public Marca(String nombre, String sitioWeb, String idMarca, int compraMinima, boolean incluyeIVA)
            throws IllegalArgumentException, NumeroNegativoException{
        this(nombre, idMarca, compraMinima, incluyeIVA);
        this.sitioWeb = sitioWeb;
    }
    
    public Marca(){}
    
    public String getNombre() {
        return nombre;
    }

    public String getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(String idMarca) throws IllegalArgumentException{
        if(idMarca == null || idMarca.isEmpty()){
            throw new IllegalArgumentException("EL id es nulo o esta vacio");
        }
        else{
            this.idMarca = idMarca;
        }
    }
    public String getSitioWeb() {
        return sitioWeb;
    }
    public void setNombre(String nombre) throws IllegalArgumentException{
        if(nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("El nombre es nulo o esta vacio");
        else{
            this.nombre = nombre;
        }
    }

    
    public void setSitioWeb(String sitioWeb) throws IllegalArgumentException{
        if(sitioWeb == null){
            throw new IllegalArgumentException("El sitio web es nulo");
        }
        else{
            this.sitioWeb = sitioWeb;
        }
    }
    public int getCompraMinima() {
        return compraMinima;
    }

    public void setCompraMinima(int compraMinima) throws NumeroNegativoException{
        if(compraMinima < 0){
            throw new NumeroNegativoException("Compra minima");
        }
        else{
            this.compraMinima = compraMinima;
        }
    }

    public boolean incluyeIVA() {
        return incluyeIVA;
    }

    @Override
    public String getIdentificador() {
        return this.getIdMarca();
    }
    
    

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Id: ").append(this.getIdMarca()).append(Marca.separador);
        sb.append("Nombre: ").append(this.getNombre()).append(Marca.separador);
        sb.append("Sitio Web: : ").append(this.getSitioWeb()).append(Marca.separador);
        sb.append("Compra minima: ").append(this.getCompraMinima());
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
