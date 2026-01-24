/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Models.Enums.EErroresExteriores;
import Models.Enums.EEscenasUrl;
import Models.NavejadorDeVistas;
import Models.Sistemas;
import Models.Vista;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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
    private Vista vistaGestionPirotecnia;
    private Vista vistaGestionMercado;
    private Sistemas sistemas;
    private NavejadorDeVistas navejador;
    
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
        
    }
    @FXML
    private void salir(){
        Stage stage = (Stage) this.btnSalir.getScene().getWindow();
        stage.close();
    }
    @FXML
    private void gestionarProductosBases(){
        GestionarPirotecniaController controlador = vistaGestionPirotecnia.getControlador();
        controlador.configurarVentana(this.getSistemas().getSistemaPirotecnia(), this.getNavejador(), this.getVistaPrincipal());
        controlador.setSistemaPirotecnia(this.getSistemas().getSistemaPirotecnia());
        this.navejador.navegarA(vistaGestionPirotecnia);

    }
    private void inicializarPantallas(){
        try {
            this.vistaGestionPirotecnia = new Vista(EEscenasUrl.GESTIONAR_PIROTECNIA, this.getClass());
            this.vistaGestionMercado = new Vista(EEscenasUrl.GESTIONAR_MERCADO, this.getClass());
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "Cargar Alguna Pantalla");
        }

    }
    
    public void configurarVentana(Sistemas sistemas, Vista vistaPrincipal, NavejadorDeVistas navejador){
        this.configurarSistemas(sistemas);
        this.configurarVistaPrincipal(vistaPrincipal);
        this.configurarNavejador(navejador);
    }
    
    private void configurarSistemas(Sistemas sistemas){
        this.sistemas = sistemas;
    }
    public Sistemas getSistemas(){
        return this.sistemas;
    }

    public Vista getVistaPrincipal() {
        return this.vistaPrincipal;
    }

    private void configurarVistaPrincipal(Vista vistaPrincipal) {
        this.vistaPrincipal = vistaPrincipal;
    }

    private NavejadorDeVistas getNavejador() {
        return navejador;
    }

    public void configurarNavejador(NavejadorDeVistas navejador) {
        this.navejador = navejador;
    }
    
    
    
    
}
