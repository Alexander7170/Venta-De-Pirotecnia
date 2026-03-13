/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.ParametroNuloException;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;
import java.util.UUID;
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
    
    public Sucursal(String ubicacion, String idMarca, String zona, HorarioAtencion fs, HorarioAtencion ds, HorarioAtencion feriados, String telefono){
        this.setUbicacion(ubicacion);
        this.setFs(fs);
        this.setDs(ds);
        this.setFeriados(feriados);
        this.setZona(zona);
        this.setTelefono(telefono);
        this.setIdMarca(idMarca);
        this.id = UUID.randomUUID().toString();
    }

    
    public void setFs(HorarioAtencion fs) throws IllegalArgumentException{
        if(fs == null){
            throw new ParametroNuloException("Fines de semana");        }
        else{
            this.fs = fs;
        }
    }
    public void setDs(HorarioAtencion ds){
        if(ds == null){
            throw new ParametroNuloException("Dias de semana");
        }
        else{
            this.ds = ds;
        }
    }
    public void setFeriados(HorarioAtencion feriados){
        if(feriados == null){
            throw new ParametroNuloException("Feriados");
        }
        else{
            this.feriados = feriados;
        }
    }
    public void setTelefono(String telefono){
        if(telefono == null || telefono.isEmpty()){
            throw new ParametroNuloException("Telefono");
        }
        else{
            this.telefono = telefono;
        }
    }
    public void setIdMarca(String idMarca){
        if(idMarca == null || idMarca.isEmpty()){
            throw new ParametroNuloException("idMarca");
        }
        else{
            this.idMarca = idMarca;
        }
    }
    public void setUbicacion(String ubicacion) throws IllegalArgumentException{
        if(ubicacion == null || ubicacion.isEmpty()){
            throw new ParametroNuloException("Ubicacion");
        }
        else{
            this.ubicacion = ubicacion;
        }
    }
    public void setZona(String zona) throws IllegalArgumentException{
        if(zona == null || zona.isEmpty()){
            throw new ParametroNuloException("Zona");
        }
        else{
            this.zona = zona;
        }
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
    public String getId() {
        return this.id;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.getUbicacion());
        sb.append(" Telefono: ").append(this.getTelefono());
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Sucursal))return false;
        Sucursal otro = (Sucursal) obj;
        return otro.getId().equals(this.getId());
    }
    
}
