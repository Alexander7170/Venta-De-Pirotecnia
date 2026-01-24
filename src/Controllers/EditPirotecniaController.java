/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Exceptions.NumeroNegativoException;
import Models.Enums.EErroresExteriores;
import Models.Enums.EMarcaFabricadoras;
import Models.Enums.ETipoPirotecnia;
import static Models.Enums.ETipoPirotecnia.TORTAS;
import Models.Pirotecnia;
import Models.Torta;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditPirotecniaController implements Initializable {
    
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnCancelar;
    @FXML
    private ChoiceBox<ETipoPirotecnia> tiposPirotecnias;
    @FXML
    private ChoiceBox<EMarcaFabricadoras> marcasFabricadoras;
    @FXML
    private TextField txtNumeroTiros;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtImagen;
    @FXML
    private TextField txtPuntuacionCalidad;
    @FXML
    private Label labelNumeroTiros;
    private Pirotecnia pirotecnia;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tiposPirotecnias.getItems().addAll(ETipoPirotecnia.values());
        marcasFabricadoras.getItems().addAll(EMarcaFabricadoras.values());
        labelNumeroTiros.setVisible(false);
        txtNumeroTiros.setVisible(false);
        tiposPirotecnias.setOnAction(e->{
            if(tiposPirotecnias.getValue() == ETipoPirotecnia.TORTAS){
                txtNumeroTiros.setVisible(true);
                labelNumeroTiros.setVisible(true);
            }
            else{
                labelNumeroTiros.setVisible(false);
                txtNumeroTiros.setVisible(false);
            }
            
        });
    }
    
    @FXML
    private void guardar(){
        String nombre = txtNombre.getText();
        String id = txtId.getText();
        String imagen = txtImagen.getText();
        EMarcaFabricadoras marcaFabricadora = marcasFabricadoras.getValue();
        ETipoPirotecnia tipoPirotecnia = tiposPirotecnias.getValue();
        String nombreCampoIncompleto = null;
        String nombreCampoConCaracteres = null;
        String SPuntuacionCalidad = this.txtPuntuacionCalidad.getText();
        if(nombre.isEmpty()){
            nombreCampoIncompleto = "Nombre";
        }
        else if(id.isEmpty()){
            nombreCampoIncompleto = "Id";
        }
        else if(imagen.isEmpty()){
            nombreCampoIncompleto = "Imagen";
        }
        else if(marcaFabricadora == null){
            nombreCampoIncompleto = "Marca fabricadora";
        }
        else if(tipoPirotecnia == null){
            nombreCampoIncompleto = "Tipo pirotecnia";
        }
        else if(SPuntuacionCalidad.isEmpty() ){
            nombreCampoIncompleto = "Puntuacion Calidad";
            
        }
        else if(!SPuntuacionCalidad.matches(("-?\\d+(\\.\\d+)?"))){
            nombreCampoConCaracteres = "Puntuacion Calidad";
        }
        else{
            try {
                double puntuacionCalidad = Double.parseDouble(SPuntuacionCalidad);
                switch (tipoPirotecnia) {
                    case TORTAS:
                        String SNumeroTiros = this.txtNumeroTiros.getText();
                        if(SNumeroTiros.isEmpty()){
                            nombreCampoIncompleto = "Numero tiros";
                        }
                        else if(!SNumeroTiros.matches("-?\\d+")){
                            nombreCampoConCaracteres = "Numero tiros";
                        }
                        else{
                            int numeroTiros = Integer.parseInt(SNumeroTiros);
                            this.pirotecnia = new Torta(numeroTiros, marcaFabricadora, nombre, id, tipoPirotecnia, imagen,puntuacionCalidad);
                        }
                        break;
                    default:
                        UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Guardar Pirotecnia");
                }
                
            }catch (NumeroNegativoException e) {
                UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NUMERO_NEGATIVO, e.getMessage());
            }
        }
        if (nombreCampoIncompleto != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_INCOMPLETO, nombreCampoIncompleto );
        }
        else if(nombreCampoConCaracteres != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_CON_CARACTERES, nombreCampoConCaracteres);
        }
        else{
            this.cancelar();
        }
    }
    
    @FXML
    private void cancelar(){
        Stage estaVentana = (Stage)this.btnCancelar.getScene().getWindow();
        estaVentana.close();
    }

    public Pirotecnia getPirotecnia() {
        return pirotecnia;
    }

    public void setPirotecnia(Pirotecnia pirotecnia) {
        if(pirotecnia != null){
            this.pirotecnia = pirotecnia;
            txtId.setText(this.getPirotecnia().getId());
            txtImagen.setText(this.getPirotecnia().getImgURL());
            txtNombre.setText(this.getPirotecnia().getNombre());
            this.marcasFabricadoras.setValue(this.pirotecnia.getMarcaFabricadora());
            this.txtPuntuacionCalidad.setText(String.valueOf(this.getPirotecnia().getPuntuacionCalidad()));
            this.tiposPirotecnias.setValue(this.pirotecnia.getTipoPirotecnia());
            switch (this.tiposPirotecnias.getValue()) {
                case TORTAS:
                    Torta torta = (Torta)this.getPirotecnia();
                    this.txtNumeroTiros.setText(String.valueOf(torta.getNumeroTiros()));
                    break;
                default:
                    Alert alerta = UtilAlerta.crearAlerta("Lo siento, esta parte de codigo no se ha programado, intente mas tarde", Alert.AlertType.INFORMATION);
                    alerta.showAndWait();
            }
        }
        
    }
        
}
