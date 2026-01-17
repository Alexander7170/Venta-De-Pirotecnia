/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Controllers.Utilidades.UtilLoader;
import Controllers.Utilidades.UtilStage;
import Exceptions.NumeroNegativoException;
import Models.Enums.EErroresExteriores;
import Models.Marca;
import Models.Sucursal;
import Models.Enums.EEscenasUrl;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditMercadoController implements Initializable {
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtCompraMinima;
    @FXML
    private TextField txtSitioWeb;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnSalir;
    @FXML
    private CheckBox incluyeIVA;
    
    private Marca marcaNueva;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void salir(){
        UtilStage.closeStage(btnSalir);
    }
    @FXML
    private void guardar(){
        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String SCompraMinima = txtCompraMinima.getText();
        String sitioWeb = txtSitioWeb.getText();
        boolean incluyeIVA = this.incluyeIVA.isSelected();
        String nombreCampoConString = null;
        String nombreCampoVacioError = null;
        if(id.isEmpty()){
            nombreCampoVacioError = "Id";
        }
        else if(nombre.isEmpty()){
            nombreCampoVacioError = "Nombre";
        }
        else if(SCompraMinima.isEmpty()){
            nombreCampoVacioError = "Compra minima";
        }
        else if(!SCompraMinima.matches("-?\\d+")){
            nombreCampoConString = "Compra Minima";
        }
        else{
            int compraMinima = Integer.parseInt(SCompraMinima);
            try {
                if(sitioWeb.isEmpty()){
                    this.marcaNueva = new Marca(nombre, nombre, compraMinima, incluyeIVA);
                }
                else{
                    this.marcaNueva = new Marca(nombre, sitioWeb, nombre, compraMinima, incluyeIVA);
                }
            } catch (NumeroNegativoException e) {
                UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NUMERO_NEGATIVO, "Compra Minima");
            }
            UtilStage.closeStage(btnGuardar);
        }
        if(nombreCampoVacioError != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_INCOMPLETO, nombreCampoVacioError);
        }
        else if(nombreCampoConString != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_CON_CARACTERES, nombreCampoConString);
        }
    }

    public Marca getMarcaNueva() {
        return marcaNueva;
    }

    public void setMarcaNueva(Marca marcaNueva) {
        if(marcaNueva != null){
            this.marcaNueva = marcaNueva;
            txtId.setText(this.getMarcaNueva().getIdMarca());
            txtNombre.setText(this.getMarcaNueva().getNombre());
            txtCompraMinima.setText(String.valueOf(this.getMarcaNueva().getCompraMinima()));
            incluyeIVA.setSelected(this.getMarcaNueva().incluyeIVA());
        }
    }
}
