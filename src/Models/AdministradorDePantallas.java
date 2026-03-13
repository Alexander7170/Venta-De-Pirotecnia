/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.ParametroNuloException;
import Enums.ESolucionesAExcepciones;
import Enums.VistasURLS;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ObjetoRepetidoException;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Alexander
 */
public class AdministradorDePantallas {
    private ManipuladorDeVentana ventanaPrincipal;
    private ManipuladorDeVentana ventanaModal;
    private Map<VistasURLS, ArbolDeNodos> arbolesDeNodos;
    public AdministradorDePantallas(ManipuladorDeVentana ventanaPrincipal, ManipuladorDeVentana ventanaModal){
        this.ventanaPrincipal = ventanaPrincipal;
        this.ventanaModal = ventanaModal;
        this.arbolesDeNodos = new HashMap<>();
    }
    public <T> void agregarNuevoArbolDeNodos(ArbolDeNodos arbolDeNodos){
        if(arbolDeNodos == null){
            throw new ParametroNuloException("arbolDeNodos");
        }
        else if(this.getVistas().containsKey(arbolDeNodos.getTipoVista()))
            throw new ObjetoRepetidoException("arbolDeNodos");
        else{
            this.getVistas().put(arbolDeNodos.getTipoVista(), arbolDeNodos);
        }
    }

    public void navegarAVentanaModal(VistasURLS tipoVista){
        ArbolDeNodos vista = this.buscarVista(tipoVista);
        if(vista == null){
            throw new ParametroNuloException("Vista nula");
        }
        this.ventanaModal.configurarTitulo(tipoVista.getTituloDeVentana());
        this.ventanaModal.setArbolDeNodos(vista);
        this.ventanaModal.mostrarEstaVentanaYEsperar();
    }
    public void mostrarVentanaPrincipal(){
        this.ventanaPrincipal.mostrarEstaVentana();
    }
    public void cerrarVentanaModal(){
        this.ventanaModal.cerrarEstaVentana();
    }
    public void cerrarVentanaPrincipal(){
        this.ventanaPrincipal.cerrarEstaVentana();
    }
    
    public void navegarEnVentanaPrincipal(VistasURLS tipoVista){
        ArbolDeNodos vista = this.buscarVista(tipoVista);
        if(vista == null){
            throw new ObjetoInexistenteEnSistemaException("Vista");
        }
        else{
            this.ventanaPrincipal.setArbolDeNodos(vista);
        }
    }
    public void retrocederAtras(){
        if(this.ventanaPrincipal.buscarAnteriorArbolDeNodos() == null){
            throw new ObjetoInexistenteEnSistemaException("Anterior arbol de nodos");
        }
        this.ventanaPrincipal.setArbolDeNodos(this.ventanaPrincipal.buscarAnteriorArbolDeNodos());
    }
    
    public <T extends ArbolDeNodos> T buscarVista(VistasURLS eVista){
        return (T)this.getVistas().get(eVista);
    }
    public Map<VistasURLS, ArbolDeNodos> getVistas() {
        return arbolesDeNodos;
    }
}
