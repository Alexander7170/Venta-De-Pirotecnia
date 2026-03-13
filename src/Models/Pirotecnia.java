/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.NumeroNegativoException;
import Models.Interfaces.ComparablePorValor;
import Enums.EMarcaFabricadoras;
import Enums.ETipoPirotecnia;
import Exceptions.ParametroNuloException;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;

/**
 *
 * @author Alexander
 */
public abstract class Pirotecnia implements ComparablePorValor<Double>, SerializableJson, Identificable{
    public static final String separador = " ";
    private EMarcaFabricadoras marcaFabricadora;
    private String nombre;
    private String numeroDeProducto;
    private ETipoPirotecnia tipoPirotecnia;
    private double puntuacionCalidad;
    private String imgURL;
    
    public Pirotecnia(EMarcaFabricadoras marcaFabricadora, String nombre, String numeroDeProducto, ETipoPirotecnia tipoPirotecnia, String imgURL, double puntuacionCalidad){
        this.setMarcaFabricadora(marcaFabricadora);
        this.setNombre(nombre);
        this.setNumeroDeProducto(numeroDeProducto);
        this.setTipoPirotecnia(tipoPirotecnia);
        this.setImgURL(imgURL);
        this.setPuntuacionCalidad(puntuacionCalidad);
    }

    public Pirotecnia() {
    }
    public EMarcaFabricadoras getMarcaFabricadora() {
        return marcaFabricadora;
    }

    public void setMarcaFabricadora(EMarcaFabricadoras marcaFabricadora){
        if(marcaFabricadora == null){
            throw new ParametroNuloException("Marca Fabricadora");
        }
        else{
            this.marcaFabricadora = marcaFabricadora;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre){
        if(nombre == null || nombre.isEmpty()){
            throw new ParametroNuloException("Nombre pirotecnia");
        }
        else{
            this.nombre = nombre;
        }
        
    }
    public void setNumeroDeProducto(String numeroDeProducto){
        if(numeroDeProducto == null || numeroDeProducto.isEmpty()){
            throw new ParametroNuloException("Numero de producto");
        }
        else{
            this.numeroDeProducto = numeroDeProducto;
        }
    }
    
    public void setImgURL(String imgURL){
        if(imgURL == null){
            throw new ParametroNuloException("URL de la imagen");
        }
        else{
            this.imgURL = imgURL;
        }
    }

    public ETipoPirotecnia getTipoPirotecnia() {
        return tipoPirotecnia;
    }

    public void setTipoPirotecnia(ETipoPirotecnia tipoPirotecnia){
        if(tipoPirotecnia == null){
            throw new ParametroNuloException("Tipo de pirotecnia");
        }
        else{
            this.tipoPirotecnia = tipoPirotecnia;
        }
    }

    public double getPuntuacionCalidad() {
        return puntuacionCalidad;
    }

    public void setPuntuacionCalidad(double puntuacionCalidad){
        this.puntuacionCalidad = puntuacionCalidad;
    }
    public String getImgURL() {
        return imgURL;
    }
    
    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }
    
    public String getNumeroDeProducto(){
        return this.numeroDeProducto;
    }

    @Override
    public String getId() {
        return this.getMarcaFabricadora().toString() + " - " + this.numeroDeProducto;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj)return true;
        if(!(obj instanceof Pirotecnia)) return false;
        Pirotecnia otro = (Pirotecnia) obj;
        return this.getId().equals(otro.getId());
    }
    
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.getMarcaFabricadora().getNombreMarcaFabricadora()).append(Pirotecnia.separador);
        sb.append(this.getNombre()).append(Pirotecnia.separador);
        return sb.toString();
    }
    
    
    // Filtraciones 
    
    @Override
    public boolean esMayorA(Double valor) {
        return this.getPuntuacionCalidad() > valor;
    }

    @Override
    public boolean esMenorA(Double valor) {
        return this.getPuntuacionCalidad() < valor;
    }

    @Override
    public boolean estaAlrededorDe(Double valor, Double diferencia) {
        return this.getPuntuacionCalidad() + diferencia >= valor || getPuntuacionCalidad() - diferencia <= valor;
    }
}
