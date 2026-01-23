/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.Items.ItemRepetidoException;
import Models.Enums.EErroresInteriores;
import Models.Enums.ETipoItem;
import Models.Interfaces.Identificable;
import Models.Interfaces.SerializableJson;
import Persistencia.ManipuladorArchivoJson;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Alexander
 */
public abstract class SistemaBase<T extends Identificable & SerializableJson> {
    private Map<String, T> mapa;
    private ManipuladorArchivoJson<T> archivoDeSistema;
    private ETipoItem tipoItem;
    private static final EErroresInteriores ErrorPorValorNulo = EErroresInteriores.ITEM_NULO;

    public SistemaBase(Class<T> clase, String nameFile, ETipoItem tipoItem) {
        this.inicializarArchivoDeSistema(nameFile, clase);
        this.inicializarTipoItem(tipoItem);
        this.inicializarMapa();
    }
    
    public void agregar(T value) throws ItemRepetidoException{
        verificarValorAAgregar(value);
        mapa.put(value.getIdentificador(), value);
        
    }
    
    public void modificar(T ViejoValor, T valorNuevo) throws ItemRepetidoException {
        verificarValorAAgregar(valorNuevo);
        verificarValorExisteEnSistema(ViejoValor);
        mapa.replace(ViejoValor.getIdentificador(), valorNuevo);
    }
    public void eliminar(T valorAEliminar){
        verificarValorExisteEnSistema(valorAEliminar);
        mapa.remove(valorAEliminar.getIdentificador());
    }
    public void guardarCambios(){
        this.archivoDeSistema.guardarJson(mapa);
    }
    
    // HELPERS
    
    private void verificarValorExisteEnSistema(T valor){
        if(valor == null){
            throw new IllegalArgumentException(getMensajeDe(ErrorPorValorNulo));
        }
        else if(mapa.containsKey(valor.getIdentificador()) == false){
            throw new IllegalArgumentException(getMensajeDe(EErroresInteriores.ITEM_NO_EXISTE_EN_SISTEMA));
        }
    }
    private void verificarValorAAgregar(T value)throws ItemRepetidoException{
        if(value == null){
            throw new IllegalArgumentException(getMensajeDe(ErrorPorValorNulo));
        }
        else if(mapa.containsKey(value.getIdentificador())){
            throw new ItemRepetidoException(getMensajeDe(EErroresInteriores.ITEM_REPETIDO));
        }
    }
    private String getMensajeDe(EErroresInteriores tipoDeError){
        return tipoDeError.getMensajeDeErrorDetallado(tipoItem);
    }
    
    // INICIALIZACIONES 

    private void inicializarTipoItem(ETipoItem tipoItem) {
        if(tipoItem == null){
            throw new IllegalArgumentException(ErrorPorValorNulo.getMensajeDeErrorDetallado(ETipoItem.ENUM));
        }
        else{
            this.tipoItem = tipoItem;
        }
    }
    
    private void inicializarArchivoDeSistema(String nombreArchivo, Class<T> clase){
        if(nombreArchivo == null || nombreArchivo.isEmpty()){
            throw new IllegalArgumentException(ErrorPorValorNulo.getMensajeDeErrorDetallado(ETipoItem.NOMBRE_ARCHIVO));
        }
        else if(clase == null){
            throw new IllegalArgumentException(ErrorPorValorNulo.getMensajeDeErrorDetallado(ETipoItem.CLASE));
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
            this.mapa = this.getArchivoDeSistema().cargarMapaJson();
        }
    }
    
    // GETTERS
    public Map<String, T> getMapa() {
        return mapa;
    }

    public ManipuladorArchivoJson<T> getArchivoDeSistema() {
        return archivoDeSistema;
    }


    public ETipoItem getTipoItem() {
        return tipoItem;
    }
}
