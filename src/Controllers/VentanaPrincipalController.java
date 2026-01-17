/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilEscenaPrincipal;
import Controllers.Utilidades.UtilLoader;
import Models.Enums.EEscenasUrl;
import Models.Sistemas;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class VentanaPrincipalController implements Initializable {
    @FXML
    private Button btnVerMiMercaderia;
    @FXML
    private Button btnVerMercado;
    @FXML
    private Button btnEditarUnMercado;
    @FXML
    private Button btnSalir;
    @FXML
    private Button btnGestionarProductosBases;
    @FXML
    private void verMiMercaderia(){}
    @FXML
    private void verMercado(){}
    
    private Sistemas sistemas;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    
    @FXML
    private void editarUnMercado(){
        try{
        FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.GESTIONAR_MERCADO.getUrl(), this.getClass());
        Parent root = loader.load();
        GestionarMercadosController controlador = loader.getController();
        controlador.setRootAnterior(UtilEscenaPrincipal.getRoot());
        UtilEscenaPrincipal.cambiarRoot(root);
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
        
    }
    @FXML
    private void salir(){
        Stage stage = (Stage) this.btnSalir.getScene().getWindow();
        stage.close();
    }
    @FXML
    private void gestionarProductosBases(){
        try {
            FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.GESTIONAR_PIROTECNIA.getUrl(), this.getClass());
            Parent root = loader.load();
            GestionarPirotecniaController controlador = loader.getController();
            controlador.setRootAnterior(UtilEscenaPrincipal.getRoot());
            controlador.setSistemaPirotecnia(this.getSistemas().getSistemaPirotecnia());
            UtilEscenaPrincipal.cambiarRoot(root);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    public void setSistemas(Sistemas sistemas){
        this.sistemas = sistemas;
    }
    public Sistemas getSistemas(){
        return this.sistemas;
    }
    
}
