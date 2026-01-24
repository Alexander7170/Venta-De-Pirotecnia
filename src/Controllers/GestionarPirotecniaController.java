/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Exceptions.ItemRepetidoException;
import Models.Enums.EErroresExteriores;
import Models.Pirotecnia;
import Models.SistemaPirotecnia;
import Models.Enums.EEscenasUrl;
import Models.NavejadorDeVistas;
import Models.Vista;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class GestionarPirotecniaController implements Initializable {

    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnEliminar;
    @FXML
    private ListView<Pirotecnia> listaPirotecnia;
    @FXML
    private Button btnVolver;
    
    private SistemaPirotecnia sistemaPirotecnia;
    private Vista vistaAnterior;
    private NavejadorDeVistas navejador;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    
    public void configurarVentana(SistemaPirotecnia sistemaPirotecnia, NavejadorDeVistas navejador, Vista vistaAnterior){
        this.setSistemaPirotecnia(sistemaPirotecnia);
        this.setNavejador(navejador);
        this.setVistaAnterior(vistaAnterior);
    }
    
    @FXML
    private void agregar(){
        Pirotecnia p = this.navejarAEditPirotecnia(null);
        if(p != null){
            try {
                this.getSistemaPirotecnia().agregar(p);
                this.refrescarListaPirotecnia();
            } catch (ItemRepetidoException e) {
                Alert alerta = UtilAlerta.crearAlerta(e.getMessage(), Alert.AlertType.ERROR);
                alerta.showAndWait();
            }catch (RuntimeException e) {
                UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Agregar una pirotecnia");
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }
    @FXML
    private void modificar(){
        Pirotecnia viejaPirotecnia = listaPirotecnia.getSelectionModel().getSelectedItem();
        try {
            if(viejaPirotecnia == null){
                UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NO_SELECCIONO_ITEM, "Pirotecnia a modificar");
            }
            else{
             Pirotecnia nuevaPirotecnia = this.navejarAEditPirotecnia(viejaPirotecnia);
             this.getSistemaPirotecnia().modificar(viejaPirotecnia, nuevaPirotecnia);
             this.refrescarListaPirotecnia();
            }
        }
        catch(ItemRepetidoException e){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.ITEM_REPETIDO, "una pirotecnia");
            e.printStackTrace();
        }
        catch(RuntimeException e){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Modificar una pirotecnia");
            e.printStackTrace();
        }
    }
    @FXML
    private void eliminar(){
        Pirotecnia p = listaPirotecnia.getSelectionModel().getSelectedItem();
        if(p == null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NO_SELECCIONO_ITEM, "Pirotecnia a eliminar");
        }
        else{
            Alert alerta = UtilAlerta.crearAlerta("Estas seguro que quieres eliminar: "+ p.toString(), Alert.AlertType.CONFIRMATION);
            Optional<ButtonType> unBoton = alerta.showAndWait();
            if(unBoton.isPresent() && unBoton.get() == ButtonType.OK){
                try{
                    this.getSistemaPirotecnia().eliminar(p);
                    this.refrescarListaPirotecnia();
                } catch (RuntimeException e) {
                    UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Eliminar una pirotecnia");
                    System.out.println(e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }
    @FXML
    private void volver(){
        this.getNavejador().navegarA(vistaAnterior);
    }
    
    private Pirotecnia navejarAEditPirotecnia(Pirotecnia p){
        Pirotecnia resultado = null;
        try {
            Vista editPirotecnia = new Vista(EEscenasUrl.EDIT_PIROTECNIA, this.getClass());
            EditPirotecniaController controladorEditPirotecnia = editPirotecnia.getControlador();
            controladorEditPirotecnia.setPirotecnia(p);
            this.getNavejador().navejarANuevaVentana(editPirotecnia, "Edicion pírotecnia");
            resultado = controladorEditPirotecnia.getPirotecnia();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return resultado;
        
    }
    
    private void refrescarListaPirotecnia(){
        this.listaPirotecnia.getItems().setAll(this.sistemaPirotecnia.getMapa().values());
    }

    public SistemaPirotecnia getSistemaPirotecnia() {
        return sistemaPirotecnia;
    }

    public void setSistemaPirotecnia(SistemaPirotecnia sistemaPirotecnia) {
        this.sistemaPirotecnia = sistemaPirotecnia;
    }

    public NavejadorDeVistas getNavejador() {
        return navejador;
    }

    public void setNavejador(NavejadorDeVistas navejador) {
        this.navejador = navejador;
    }
    
    public Vista getVistaAnterior() {
        return vistaAnterior;
    }

    private void setVistaAnterior(Vista vistaAnterior) {
        this.vistaAnterior = vistaAnterior;
    }
}
