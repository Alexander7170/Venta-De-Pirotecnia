/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.NumeroNegativoException;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;

/**
 *
 * @author Alexander
 */

public class Producto implements SerializableJson, Identificable{
    public static final String separador = " - ";
    private String idPirotecnia;
    private String idDistribuidora;
    private double precio;

    public Producto(Pirotecnia pirotecnia, Marca idVendedor, double precio)
    throws NumeroNegativoException{
        this.setIdPirotecnia(pirotecnia);
        this.setIdDistribuidora(idVendedor);
        this.setPrecio(precio);
    }

    public String getIdPirotecnia(){
        return idPirotecnia;
    }

    public void setIdPirotecnia(Pirotecnia pirotecnia) throws IllegalArgumentException{
        if(pirotecnia == null){
            throw new IllegalArgumentException("No se a podido setear la pirotecnia porque es valor es nulo");
        }
        else{
            this.setIdPirotecnia(pirotecnia.getIdPirotecnia());
        }
    }
    
    public void setIdPirotecnia(String idUniversal) throws IllegalArgumentException{
        if(idUniversal == null || idUniversal.isEmpty()){
            throw new IllegalArgumentException("Error el set de Id Universal es nulo");
        }
        else{
            this.idPirotecnia = idUniversal;
        }
    }

    public String getIdDistribuidora() {
        return this.idDistribuidora;
    }

    public void setIdDistribuidora(Marca marca) throws IllegalArgumentException{
        if(marca == null){
            throw new IllegalArgumentException("Error, la marca distribuidora es nula");
        }
        else{
            this.setIdDistribuidora(marca.getIdMarca());
        }
    }
    
    public void setIdDistribuidora(String idDistribuidora) throws IllegalArgumentException{
        if(idDistribuidora == null || idDistribuidora.isEmpty()){
            throw new IllegalArgumentException("Error, el id de la distribuidora es nulo");
        }
        else{
            this.idDistribuidora = idDistribuidora;
        }
    }

    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precioTotal) throws NumeroNegativoException{
        if(precioTotal < 0){
            throw new NumeroNegativoException("Precio");
        }
        else{
            this.precio = precioTotal;
        }
    }
    
    public String getIdProductoVenta(){
        return this.getIdDistribuidora() + " - " + this.getIdPirotecnia();
    }

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }

    @Override
    public String getIdentificador() {
        return getIdProductoVenta();
    }
    
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("id producto: ").append(this.getIdPirotecnia()).append(Producto.separador);
        sb.append("Id vendedor: ").append(this.getIdDistribuidora()).append(Producto.separador);
        sb.append("Precio total: ").append(this.getPrecio()).append(Producto.separador);
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Producto)) return false;
        Producto otro = (Producto)obj;
        return otro.getIdProductoVenta().equals(this.getIdProductoVenta());
    }
}
