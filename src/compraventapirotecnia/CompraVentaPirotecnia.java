/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compraventapirotecnia;

import Controllers.Utilidades.UtilAlerta;
import Controllers.Utilidades.UtilEscenaPrincipal;
import Controllers.Utilidades.UtilLoader;
import Controllers.VentanaPrincipalController;
import Models.Enums.EErroresExteriores;
import Models.Enums.EEscenasUrl;
import Models.Sistemas;
import Models.Vista;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.stage.Stage;

/**
 *
 * @author Alexander
 */
public class CompraVentaPirotecnia extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        Vista vistaPrincipal = new Vista(EEscenasUrl.VENTANA_PRINCIPAL, this.getClass());
        try {
            Sistemas sistemas = new Sistemas();
            VentanaPrincipalController controladorPrincipal = vistaPrincipal.getControlador();
            controladorPrincipal.setSistemas(sistemas);
            controladorPrincipal.setVistaPrincipal(vistaPrincipal);
            stage.setScene(vistaPrincipal.getEscena());
            stage.show();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.BUG, "buscar sistemas");
        }
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
    
}
