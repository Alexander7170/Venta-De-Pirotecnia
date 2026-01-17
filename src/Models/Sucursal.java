/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Models.Interfaces.ComparablePorValor;
import Exceptions.FormatoNumeroException;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;

/**
 *
 * @author Alexander
 */
public class Sucursal implements Identificable, SerializableJson{
    private String ubicacion;
    private String id;
    private String zona;
    private String idMarca;
    private HorarioAtencion fs;
    private HorarioAtencion ds;
    private HorarioAtencion feriados;
    private String telefono;

    public Sucursal(String ubicacion, String zona, String idMarca, HorarioAtencion fs, HorarioAtencion ds, HorarioAtencion feriados, String telefono) 
    throws IllegalArgumentException{
        this(ubicacion, zona, fs, ds, feriados, telefono);
        this.idMarca = idMarca;
    }
    
    public Sucursal(String ubicacion, String zona, HorarioAtencion fs, HorarioAtencion ds, HorarioAtencion feriados, String telefono)
            throws IllegalArgumentException{
        this.setUbicacion(ubicacion);
        this.setFs(fs);
        this.setDs(ds);
        this.setFeriados(feriados);
        this.setZona(zona);
        this.setTelefono(telefono);
        this.idMarca = null;
    }

    
    public void setFs(HorarioAtencion fs) throws IllegalArgumentException{
        if(fs == null){
            throw new IllegalArgumentException("Error al setear el horario de atencion los fines de semana, el valor es nulo");
        }
        else{
            this.fs = fs;
        }
    }
    public void setDs(HorarioAtencion ds) throws IllegalArgumentException{
        if(ds == null){
            throw new IllegalArgumentException("Error al setear el horario de atencion los dias de seman, el valor es nulo");
        }
        else{
            this.ds = ds;
        }
    }
    public void setFeriados(HorarioAtencion feriados) throws IllegalArgumentException{
        if(feriados == null){
            throw new IllegalArgumentException("Error al setear el horario de atencion los feriados, es nulo");
        }
        else{
            this.feriados = feriados;
        }
    }
    public void setTelefono(String telefono) throws IllegalArgumentException{
        if(telefono == null || telefono.isEmpty()){
            throw new IllegalArgumentException("Error al setear el telefono, es nulo");
        }
        else{
            this.telefono = telefono;
        }
    }
    public void setUbicacion(String ubicacion) throws IllegalArgumentException{
        if(ubicacion == null || ubicacion.isEmpty()){
            throw new IllegalArgumentException("Error al setear la ubicacion, es nulo");
        }
        else{
            this.ubicacion = ubicacion;
        }
    }
    public void setIdMarca(String marca) throws IllegalArgumentException{
        if(marca == null){
            throw new IllegalArgumentException("Error al setear el id de la marca, es nulo");
        }
        else{
            this.idMarca = marca;
        }
    }
    
    public void setZona(String zona) throws IllegalArgumentException{
        if(zona == null || zona.isEmpty()){
            throw new IllegalArgumentException("Error al setear la zona, es nulo");
        }
        else{
            this.zona = zona;
        }
    }

    private String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getZona() {
        return zona;
    }
    
    public String getUbicacion() {
        return ubicacion;
    }

    public HorarioAtencion getFs() {
        return fs;
    }

    public HorarioAtencion getDs() {
        return ds;
    }

    public HorarioAtencion getFeriados() {
        return feriados;
    }

    public String getTelefono() {
        return telefono;
    }
    
    public String getIdMarca(){
        return this.idMarca;
    }
    public boolean esIdMarcaIgualA(String idMarca){
        return this.getIdMarca().equals(idMarca);
    }

    @Override
    public String getNombreClase() {
        return this.getClass().getCanonicalName();
    }
    

    @Override
    public String getIdentificador() {
        return this.getId();
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Ubicacion: ").append(this.getUbicacion()).append("/n");
        sb.append("Id Marca: ").append(this.getIdMarca());
        sb.append("Dias Dias de Semana: ").append(this.getDs().toString()).append("/n");
        sb.append("Horario Fines de Semana: ").append(this.getFs().toString()).append("/n");
        sb.append("Horario Feriados: ").append(this.getFeriados().toString()).append("/n");
        sb.append("Telefono: ").append(this.getTelefono()).append("/n");
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Sucursal))return false;
        Sucursal otro = (Sucursal) obj;
        return otro.getUbicacion().equals(this.getUbicacion());
    }
    
}
