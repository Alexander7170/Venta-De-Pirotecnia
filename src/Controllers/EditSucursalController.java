/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Models.HorarioAtencion;
import Models.Sucursal;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditSucursalController implements Initializable {
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnAgregarNuevoHorario;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtUbicacion;
    @FXML
    private TextField txtZona;
    @FXML
    private TextField txtTelefono;
    @FXML
    private ChoiceBox<HorarioAtencion>horariosFS;
    @FXML
    private ChoiceBox<HorarioAtencion>horariosDS;
    @FXML
    private ChoiceBox<HorarioAtencion>horariosFeriados;
    
    private Sucursal sucursalNueva;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    @FXML
    private void cancelar(){
        
    }
    @FXML
    private void guardar(){
        
    }
    @FXML
    private void agregarNuevoHorario(){
        
    }
    public Sucursal getSucursalNueva() {
        return sucursalNueva;
    }

    public void setSucursalNueva(Sucursal sucursalNueva) {
        this.sucursalNueva = sucursalNueva;
    } 
    
    
    
}
