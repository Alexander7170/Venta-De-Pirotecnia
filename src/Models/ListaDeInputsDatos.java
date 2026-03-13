/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ParametroNuloException;
import java.util.ArrayList;
import java.util.List;
import Models.Interfaces.EsInputDeUsuario;

/**
 *
 * @author Alexander
 */
public class ListaDeInputsDatos {
    List<EsInputDeUsuario> listaDeDatosUsuario;
    public ListaDeInputsDatos(){
        this.listaDeDatosUsuario = new ArrayList<>();
    }
    public void agregarInputUsuarioALista(EsInputDeUsuario inputUsuario){
        if(inputUsuario == null){
            throw new ParametroNuloException("Input De usuario a agregar a la lista de datos");
        }
        listaDeDatosUsuario.add(inputUsuario);
    }
    public boolean verificarTodosLosDatos(){
        boolean sonValidosTodosLosDatos = true;
        for(EsInputDeUsuario item: listaDeDatosUsuario){
            if(verificarInput(item) == false){
                sonValidosTodosLosDatos = false;
            }
        }
        return sonValidosTodosLosDatos;
    }
    public boolean verificarSoloEstosDatos(List<String> listaIDs){
        boolean todosLosDatosSonCorrectos = true;
        List<EsInputDeUsuario> listaInputs = getListaInputsDeUsuarios(listaIDs);
        for(EsInputDeUsuario item: listaInputs){
            if(verificarInput(item) == false){
                todosLosDatosSonCorrectos = false;
            }
        }
        return todosLosDatosSonCorrectos;
    }
    public boolean verificarTodosLosDatosMenos(String id){
        boolean todosLosDatosSonValidos = true;
        EsInputDeUsuario input = getItemPorId(id);
        for(EsInputDeUsuario item: listaDeDatosUsuario){
            if(item != input){
                if(verificarInput(item) == false)
                    todosLosDatosSonValidos = false;
            }
        }
        return todosLosDatosSonValidos;
    }
    public boolean verificarSoloUnDato(String id){
        EsInputDeUsuario input = getItemPorId(id);
        return verificarInput(input);
    }
    public boolean verificarTodosLosDatosMenos(List<String> listaIDS){
        boolean sonCorrectosLosDatos = true;
        List<EsInputDeUsuario> inputsAObviar = getListaInputsDeUsuarios(listaIDS);
        for(EsInputDeUsuario itemAleatorio: this.listaDeDatosUsuario){
            boolean hayQueVerificarlo = true;
            for(EsInputDeUsuario itemANoVerificar: inputsAObviar){
                if(itemAleatorio == itemANoVerificar){
                    hayQueVerificarlo = false;
                    break;
                }
            }
            if(hayQueVerificarlo && verificarInput(itemAleatorio) == false){
                    sonCorrectosLosDatos = false;
            }
        }
        return sonCorrectosLosDatos;
    }
    
    private List<EsInputDeUsuario> getListaInputsDeUsuarios(List<String> listaIDs){
        List<EsInputDeUsuario> listaInputDeUsuarios = new ArrayList<>();
        for(String item: listaIDs){
            listaInputDeUsuarios.add(this.getItemPorId(item));
        }
        return listaInputDeUsuarios;
    }
    
        
    private EsInputDeUsuario getItemPorId(String id){
        EsInputDeUsuario inputValido = null;
        for(EsInputDeUsuario item: this.listaDeDatosUsuario){
            if(item.getIdInput().equals(id)){
                inputValido = item;
                break;
            }
        }
        if(inputValido == null){
            throw  new ObjetoInexistenteEnSistemaException("IdDelInput");
        }
        return inputValido;
    }
    private boolean verificarInput(EsInputDeUsuario input){
       boolean esInputValido = false;
       if(input.esInputValido()){
           input.resetearMensajeInputInvalido();
           esInputValido = true;
       }
       return esInputValido;
    }
    
    public void resetearMensajesInputInvalido(){
        for(EsInputDeUsuario item: listaDeDatosUsuario){
            item.resetearMensajeInputInvalido();
        }
    }
}
