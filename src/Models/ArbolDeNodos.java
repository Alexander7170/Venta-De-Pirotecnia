/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.VistasURLS;
import Exceptions.ParametroNuloException;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
/**
 *
 * @author Alexander
 */
public class ArbolDeNodos{
    private Parent ArbolDeNodos;
    private VistasURLS tipoVista;
    public ArbolDeNodos(VistasURLS eVista, GestorDeControladores controlador){
        this.verificarEVista(eVista);
        this.verificarGestorDeControladores(controlador);
        this.tipoVista = eVista;
        FXMLLoader loader = new FXMLLoader(getClass().getResource(eVista.getUrl()));
        try {
            this.ArbolDeNodos = loader.load();
            controlador.inyectarUnControlador(eVista, loader.getController());
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        
    }
    public boolean esTipoVistaIgualA(VistasURLS eVista){
        return this.getTipoVista() == eVista;
    }
    
    public Parent getArbolDeNodos(){
        return this.ArbolDeNodos;
    }
    public VistasURLS getTipoVista() {
        return tipoVista;
    }
    private void verificarEVista(VistasURLS eVistasURLS){
        if(eVistasURLS == null){
            throw new ParametroNuloException("EVistaURLS");
        }
    }
    private void verificarGestorDeControladores(GestorDeControladores gestor){
        if(gestor == null){
            throw new ParametroNuloException("Gestor");
        }
    }
}
