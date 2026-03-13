/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.NumeroNegativoException;
import Exceptions.ParametroNuloException;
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
    private int precio;
    private int precioConIva;
    public Producto(String idPirotecnia, String idMarcaDistribuidora, int precio, boolean incluyeIVA){
        this.setIdPirotecnia(idPirotecnia);
        this.setIdMarcaDistribuidora(idMarcaDistribuidora);
        this.setPrecio(precio);
        if(!incluyeIVA){
            precioConIva = (int) Math.round(precio * 1.21);
        }
        else{
            precioConIva = precio;
        }
    }

    public void setIdPirotecnia(String pirotecnia){
        if(pirotecnia == null){
            throw new ParametroNuloException("Pirotecnia");
        }
        else{
            this.idPirotecnia = pirotecnia;
        }
    }

    public String getIdDistribuidora() {
        return this.idDistribuidora;
    }

    public void setIdMarcaDistribuidora(String idMarca){
        if(idMarca == null || idMarca.isEmpty()){
            throw new ParametroNuloException("Marca");
        }
        else{
            this.idDistribuidora = idMarca;
        }
    }

    public int getPrecio() {
        return precio;
    }
    public int getPrecioConIVA(){
        return precioConIva;
    }
    public String getPrecioFacilDeLeer(){
        StringBuilder textoPrecioFacilDeLeer = new StringBuilder();
        String SprecioConIva = String.valueOf(this.precioConIva);
        int contador = 0;
        for(int i = SprecioConIva.length() -1; i >= 0; i--){
            contador += 1;
            textoPrecioFacilDeLeer.append(SprecioConIva.charAt(i));
            if(contador == 3 && i != 0){
                textoPrecioFacilDeLeer.append(".");
                contador = 0;
            }
        }
        return textoPrecioFacilDeLeer.reverse().toString();
    }
    public void setPrecio(int precioTotal){
        if(precioTotal < 0){
            throw new NumeroNegativoException("Precio");
        }
        else{
            this.precio = precioTotal;
        }
    }
    public boolean esMarcaDe(String  idMarca){
        return this.idDistribuidora.equals(idMarca);
    }
    public boolean esModeloPirotecniaDe(String idPirotecnia){
        return this.idPirotecnia.equals(idPirotecnia);
    }
    
    public String getIdPirotecnia(){
        return idPirotecnia;
    }

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }

    @Override
    public String getId() {
        return this.getIdDistribuidora() + " - " + this.getIdPirotecnia();
    }
    
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("id producto: ").append(this.getIdPirotecnia()).append(Producto.separador);
        sb.append("Precio con iva: ").append(this.getPrecioFacilDeLeer()).append(Producto.separador);
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Producto)) return false;
        Producto otro = (Producto)obj;
        return otro.getId().equals(this.getId());
    }
}
