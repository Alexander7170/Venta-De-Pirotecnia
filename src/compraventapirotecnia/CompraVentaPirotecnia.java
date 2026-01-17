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
        FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.VENTANA_PRINCIPAL.getUrl(), this.getClass());
        Parent root = loader.load();
        UtilEscenaPrincipal.setEscenaPrincipal(new Scene(root));
        VentanaPrincipalController controlador = loader.getController();
        try {
            Sistemas sistemas = new Sistemas();
            controlador.setSistemas(sistemas);
            stage.setScene(UtilEscenaPrincipal.getEscenaPrincipal());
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
