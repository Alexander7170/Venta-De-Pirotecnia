/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.NumeroNegativoException;
import Models.Interfaces.ComparablePorValor;
import Models.Enums.EMarcaFabricadoras;
import Models.Enums.ETipoPirotecnia;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;

/**
 *
 * @author Alexander
 */
public abstract class Pirotecnia implements ComparablePorValor<Double>, SerializableJson, Identificable{
    public static final String separador = " - ";
    private EMarcaFabricadoras marcaFabricadora;
    private String nombre;
    private String id;
    private ETipoPirotecnia tipoPirotecnia;
    private double puntuacionCalidad;
    private String imgURL;

    public Pirotecnia(EMarcaFabricadoras marcaFabricadora, String nombre, String id, ETipoPirotecnia tipoPirotecnia, String imgURL, double puntuacionCalidad) 
            throws IllegalArgumentException, NumeroNegativoException
    {
        this.setMarcaFabricadora(marcaFabricadora);
        this.setNombre(nombre);
        this.setId(id);
        this.setTipoPirotecnia(tipoPirotecnia);
        this.setImgURL(imgURL);
        this.setPuntuacionCalidad(puntuacionCalidad);
    }

    public Pirotecnia() {
    }

    
    public EMarcaFabricadoras getMarcaFabricadora() {
        return marcaFabricadora;
    }

    public void setMarcaFabricadora(EMarcaFabricadoras marcaFabricadora) throws IllegalArgumentException{
        if(marcaFabricadora == null){
            throw new IllegalArgumentException("El valor de Marca fabricadora es nulo");
        }
        else{
            this.marcaFabricadora = marcaFabricadora;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws IllegalArgumentException{
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El valor de Nombre en Pirotecnia, es nulo");
        }
        else{
            this.nombre = nombre;
        }
        
    }

    public String getId() {
        return id;
    }

    public void setId(String id) throws IllegalArgumentException{
        if(id == null || id.isEmpty()){
            throw new IllegalArgumentException("El valor de ID en Pirotecnia es nulo");
        }
        else{
            this.id = id;
        }
    }
    
    public String getIdPirotecnia(){
        return this.getMarcaFabricadora().getNombreMarcaFabricadora() + " - " + this.getId();
    }
    

    public ETipoPirotecnia getTipoPirotecnia() {
        return tipoPirotecnia;
    }

    public void setTipoPirotecnia(ETipoPirotecnia tipoPirotecnia) throws IllegalArgumentException{
        if(tipoPirotecnia == null){
            throw new IllegalArgumentException("El valor de Tipo pirotecnia en Clase pirotecnia, es nulo");
        }
        else{
            this.tipoPirotecnia = tipoPirotecnia;
        }
    }

    public double getPuntuacionCalidad() {
        return puntuacionCalidad;
    }

    public void setPuntuacionCalidad(double puntuacionCalidad) throws NumeroNegativoException{
        if (puntuacionCalidad < 0){
            throw new NumeroNegativoException("Puntuacion Calidad");
        }
        else{
            this.puntuacionCalidad = puntuacionCalidad;
        }
    }

    public String getImgURL() {
        return imgURL;
    }

    public void setImgURL(String imgURL) throws IllegalArgumentException{
        if(imgURL == null || imgURL.isEmpty()){
            throw new IllegalArgumentException("El valor de: imgURL en la clas Pirotecnia es nulo");
        }
        else{
            this.imgURL = imgURL;
        }
    }

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }

    @Override
    public String getIdentificador() {
        return this.getIdPirotecnia();
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj)return true;
        if(!(obj instanceof Pirotecnia)) return false;
        Pirotecnia otro = (Pirotecnia) obj;
        return this.getIdPirotecnia().equals(otro.getIdPirotecnia());
    }
    
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Marca fabricadora: ").append(this.getMarcaFabricadora().getNombreMarcaFabricadora()).append(Pirotecnia.separador);
        sb.append("ID: ").append(this.getId()).append(Pirotecnia.separador);
        sb.append("Nombre pirotecnia: ").append(this.getNombre()).append(Pirotecnia.separador);
        sb.append("Tipo pirotecnia: ").append(this.getTipoPirotecnia().name()).append(Pirotecnia.separador);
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
