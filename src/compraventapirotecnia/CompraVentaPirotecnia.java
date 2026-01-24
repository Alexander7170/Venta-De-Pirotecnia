/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compraventapirotecnia;

import Controllers.Utilidades.UtilAlerta;
import Controllers.VentanaPrincipalController;
import Models.Enums.EErroresExteriores;
import Models.Enums.EEscenasUrl;
import Models.NavejadorDeVistas;
import Models.Sistemas;
import Models.Vista;
import java.io.IOException;
import javafx.application.Application;

import javafx.stage.Stage;

/**
 *
 * @author Alexander
 */
public class CompraVentaPirotecnia extends Application{
    private NavejadorDeVistas navejador;
    private Sistemas sistemas;
    private Vista vistaPrincipal;
    
    @Override
    public void start(Stage stage) throws Exception {
        inicializarConfiguracion(stage);
        setearConfiguracion();
        stage.show();
    }
    public static void main(String[] args) {
        Application.launch(args);
    }
    
    private void inicializarConfiguracion(Stage stage){
        stage.setTitle("Compra de pirotecnia");
        this.navejador = new NavejadorDeVistas(stage);
        try {
            this.vistaPrincipal = new Vista(EEscenasUrl.VENTANA_PRINCIPAL, this.getClass());
            this.sistemas = new Sistemas();
        } catch (IOException| RuntimeException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
    private void setearConfiguracion(){
        VentanaPrincipalController controllerPrincipal = vistaPrincipal.getControlador();
        controllerPrincipal.configurarVentana(sistemas, vistaPrincipal, navejador);
    }
}
