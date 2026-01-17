/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models.Enums;

/**
 *
 * @author Alexander
 */
public enum EErroresInteriores {
    ITEM_NULO("Este error ocurrio debido a que el item es nulo"),
    LLAVE_NULA("Este error ocurrio debido a que la llave del objeto es null"),
    VALOR_NULO("Este error ocurrio debido a que el valor a guardar es nulo"),
    ITEM_REPETIDO("Este error ocurrio debido a que el item es repetido"),
    ITEM_NO_EXISTE_EN_SISTEMA("Este error ocurrio debido a que el item no existe en el sistema"),
    MAPA_NULO("Este error ocurrio debido a que el mapa es nula"),
    LISTA_NULA("Este error ocurrio debido a que la lista es nula");
    private String mensajeDeError;
    private EErroresInteriores(String mensajeDeError){
        this.mensajeDeError = mensajeDeError;
    }

    public String getMensajeDeError() {
        return mensajeDeError;
    }
    
    public String getMensajeDeErrorDetallado(ETipoItem tipoItem){
        return mensajeDeError + " El item nulo es " + tipoItem.getNombreSimple();
    }
    
    
}
