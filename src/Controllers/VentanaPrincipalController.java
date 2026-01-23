/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Controllers.Utilidades.UtilEscenaPrincipal;
import Controllers.Utilidades.UtilLoader;
import Models.Enums.EErroresExteriores;
import Models.Enums.EEscenasUrl;
import Models.Sistemas;
import Models.Vista;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
    
    private Vista vistaPrincipal;
    private Vista PantallaPrincipal;
    private Vista pantallaGestionPirotecnia;
    private Vista pantallaGestionMercado;
    private Scene gestionarMercados;
    private Sistemas sistemas;
    @FXML
    private void verMiMercaderia(){}
    @FXML
    private void verMercado(){}
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        inicializarPantallas(); 
    }
    
    @FXML
    private void editarUnMercado(){
        UtilEscenaPrincipal.cambiarRoot(root);
        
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
            controlador.setEscena(btnGestionarProductosBases.getScene());
            controlador.setSistemaPirotecnia(this.getSistemas().getSistemaPirotecnia());
            UtilEscenaPrincipal.cambiarRoot(root);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    private void inicializarPantallas(){
        try {
            this.pantallaGestionPirotecnia = new Vista(EEscenasUrl.GESTIONAR_PIROTECNIA, this.getClass());
            this.pantallaGestionMercado = new Vista(EEscenasUrl.GESTIONAR_MERCADO, this.getClass());
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Cargar Alguna Pantalla");
        }

    }
    
    public void setSistemas(Sistemas sistemas){
        this.sistemas = sistemas;
    }
    public Sistemas getSistemas(){
        return this.sistemas;
    }

    public Vista getVistaPrincipal() {
        return this.vistaPrincipal;
    }

    public void setVistaPrincipal(Vista vistaPrincipal) {
        this.vistaPrincipal = vistaPrincipal;
    }
    
    
    
}
