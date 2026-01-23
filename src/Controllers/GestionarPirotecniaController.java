/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Controllers.Utilidades.UtilEscenaPrincipal;
import Controllers.Utilidades.UtilLoader;
import Controllers.Utilidades.UtilStage;
import Exceptions.Items.ItemRepetidoException;
import Models.Enums.EErroresExteriores;
import Models.Pirotecnia;
import Models.SistemaPirotecnia;
import Persistencia.ManipuladorArchivoJson;
import Models.Enums.EEscenasUrl;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;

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
    private ManipuladorArchivoJson<Pirotecnia> archivoPirotecnia;
    private SistemaPirotecnia sistemaPirotecnia;
    private Parent rootAnterior;
    private Scene escenaPrincipal;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.archivoPirotecnia = new ManipuladorArchivoJson<>(Pirotecnia.class,"DatosPirotecnia.json");
        this.sistemaPirotecnia = new SistemaPirotecnia();
        if(!archivoPirotecnia.estaVacioArchivo()){
            this.getSistemaPirotecnia().setPirotecnias(archivoPirotecnia.cargarMapaJson());
            this.refrescarListaPirotecnia();
        }
        
    }
    
    @FXML
    private void agregar(){
        Pirotecnia p = this.verEditPirotecnia(null);
        if(p != null){
            try {
                this.getSistemaPirotecnia().añadirPirotecnia(p);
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
             Pirotecnia nuevaPirotecnia = this.verEditPirotecnia(viejaPirotecnia);
             this.getSistemaPirotecnia().modificarPirotecnia(viejaPirotecnia, nuevaPirotecnia);
             this.refrescarListaPirotecnia();
            }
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
                    this.getSistemaPirotecnia().eliminarPirotecnia(p);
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
        this.getArchivoPirotecnia().guardarJson(sistemaPirotecnia.getPirotecnias());
        UtilEscenaPrincipal.cambiarRoot(rootAnterior);
    }
    
    private Pirotecnia verEditPirotecnia(Pirotecnia p){
        Pirotecnia nuevaPirotecnia = null;
        try {
            FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.EDIT_PIROTECNIA.getUrl(), this.getClass());
            Stage stage = UtilStage.getStage(loader, "Cuestionario Pirotecnia", Modality.APPLICATION_MODAL);
            EditPirotecniaController controladorEditPirotecnia = loader.getController();
            controladorEditPirotecnia.setPirotecnia(p);
            stage.showAndWait();
            nuevaPirotecnia = controladorEditPirotecnia.getPirotecnia();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return nuevaPirotecnia;
        
    }
    
    private void refrescarListaPirotecnia(){
        
        this.listaPirotecnia.getItems().setAll(this.sistemaPirotecnia.getListaPirotecnia());
    }

    public Scene getEscenaPrincipal() {
        return escenaPrincipal;
    }

    public void setEscenaPrincipal(Scene escenaPrincipal) {
        this.escenaPrincipal = escenaPrincipal;
    }

    public ManipuladorArchivoJson<Pirotecnia> getArchivoPirotecnia() {
        return archivoPirotecnia;
    }

    public void setArchivoPirotecnia(ManipuladorArchivoJson<Pirotecnia> archivoPirotecnia) {
        this.archivoPirotecnia = archivoPirotecnia;
    }

    public SistemaPirotecnia getSistemaPirotecnia() {
        return sistemaPirotecnia;
    }

    public void setSistemaPirotecnia(SistemaPirotecnia sistemaPirotecnia) {
        this.sistemaPirotecnia = sistemaPirotecnia;
    }

    public Scene getEscena() {
        return escenaPrincipal;
    }

    public void setEscena(Scene escena) {
        this.escenaPrincipal = escena;
    }
    
}
