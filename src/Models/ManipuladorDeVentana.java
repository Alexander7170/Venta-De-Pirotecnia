/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.ParametroNuloException;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author Alexander
 */
public class ManipuladorDeVentana {
    private Stage ventana;
    private Scene escena;
    private boolean estaVentanaMostrandose;
    private Historial<ArbolDeNodos> historialDeLaVentana;
    public ManipuladorDeVentana(Stage ventana){
        this.validarStage(ventana);
        this.escena = new Scene(new AnchorPane(),1200,750);
        this.ventana.setScene(escena);
        this.estaVentanaMostrandose = false;
        this.historialDeLaVentana = new Historial();
    }
    public ManipuladorDeVentana(){
        this(new Stage());
    }
    public ManipuladorDeVentana(Modality modalidadVentana){
        this();
        this.validarModalidad(modalidadVentana);
    }
    public void validarStage(Stage stage){
        if(stage == null){
            throw new ParametroNuloException("Stage");
        }
        this.ventana = stage;
    }
    public void validarModalidad(Modality modalidadVentana){
        if(modalidadVentana == null){
            throw new ParametroNuloException("Modalidad de la ventana");
        }
        this.ventana.initModality(modalidadVentana);
    }
    public void configurarTitulo(String nombreVentana){
        this.ventana.setTitle(nombreVentana);
        }
    public void mostrarEstaVentana(){
        this.estaVentanaMostrandose = true;
        this.ventana.show();
    }
    public void mostrarEstaVentanaYEsperar(){
        this.estaVentanaMostrandose = true;
        this.ventana.showAndWait();
    }
    public void cerrarEstaVentana(){
        this.ventana.close();
        this.estaVentanaMostrandose = false;
    }
    public void setArbolDeNodos(ArbolDeNodos arbolDeNodos){
        this.escena.setRoot(arbolDeNodos.getArbolDeNodos());
        historialDeLaVentana.agregaAlHistorial(arbolDeNodos);
    }
    public ArbolDeNodos buscarAnteriorArbolDeNodos(){
        return historialDeLaVentana.AnteriorObjeto();
    }
}
