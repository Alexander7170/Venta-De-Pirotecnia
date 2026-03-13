/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ObjetoRepetidoException;
import Exceptions.ParametroNuloException;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;
import Persistencia.ManipuladorArchivoJson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Alexander
 */
public abstract class SistemaBase<T extends Identificable & SerializableJson> {
    private Map<String, T> mapa;
    private ManipuladorArchivoJson<T> archivoDeSistema;
    private String nombreObjeto;
    
    public SistemaBase(Class<T> clase, String nameFile, String nombreObjecto) {
        this.inicializarArchivoDeSistema(nameFile, clase);
        this.inicializarMapa();
        this.nombreObjeto = nombreObjecto;
    }
    
    public void agregar(T value){
        verificarValorNoNulo(value);
        if(existeYa(value)){
            throw new ObjetoRepetidoException(nombreObjeto);
        }
        else{
             mapa.put(value.getId(), value);
        }
    }
    
    public void modificar(T viejoValor, T valorNuevo) {
        verificarValorNoNulo(valorNuevo);
        verificarValorNoNulo(viejoValor);
        if(existeYa(viejoValor)){
            mapa.replace(viejoValor.getId(), valorNuevo);
        }
        else{
            throw new ObjetoInexistenteEnSistemaException(nombreObjeto);
        }
        
    }
    public void eliminar(T valorAEliminar){
        verificarValorNoNulo(valorAEliminar);
        if(existeYa(valorAEliminar)){
            mapa.remove(valorAEliminar.getId());
        }
        else{
            throw new ObjetoInexistenteEnSistemaException(nombreObjeto);
        }
    }
    public void cargarDatosDeArchivoAMapa(){
        this.mapa = this.archivoDeSistema.cargarMapaJson();
    }
    
    public void guardarCambios(){
        this.archivoDeSistema.guardarJson(mapa);
    }
    public T buscarObjectoEnSistema(T objeto){
        return this.buscarObjectoEnSistema(objeto.getId());
    }
    public T buscarObjectoEnSistema(String key){
        if(!this.existeYa(key)){
            throw new ObjetoInexistenteEnSistemaException(nombreObjeto);
        }
        return mapa.get(key);
    }
    public boolean existeYa(T valor){
       return this.existeYa(valor.getId());
    }
    public boolean existeYa(String key){
        return mapa.containsKey(key);
    }
    // HELPERS
    private void verificarValorNoNulo(T value){
        if(value == null){
            throw new ParametroNuloException(nombreObjeto);
        }
    }
    
    
    // INICIALIZACIONES 
    private void inicializarArchivoDeSistema(String nombreArchivo, Class<T> clase){
        if(nombreArchivo == null || nombreArchivo.isEmpty()){
            throw new ParametroNuloException("nombreArchivo");
        }
        else if(clase == null){
            throw new ParametroNuloException("Clase");
        }
        else{
            this.archivoDeSistema = new ManipuladorArchivoJson<>(clase,nombreArchivo);
        }
    }
    
    private void inicializarMapa(){
        if(this.getArchivoDeSistema().estaVacioArchivo()){
            this.mapa = new HashMap<>();
        }
        else{
            this.cargarDatosDeArchivoAMapa();
        }
    }
    
    // GETTERS
    public Map<String, T> getMapa() {
        return mapa;
    }
    public List<T> getDatosDelSistema(){
        return new ArrayList<>(mapa.values());
    }

    public ManipuladorArchivoJson<T> getArchivoDeSistema() {
        return archivoDeSistema;
    }
    
    public String getNombreObjecto(){
        return this.nombreObjeto;
    }
}
