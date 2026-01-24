/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author Alexander
 */
public class NavejadorDeVistas {
    private Stage stage;
    
    public NavejadorDeVistas(Stage stage){
        this.stage = stage;
    }
    
    public void navejarANuevaVentana(Vista vista, String nombreVentanaNueva){
        Stage stage = new Stage();
        stage.setTitle(nombreVentanaNueva);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(vista.getEscena());
        stage.showAndWait();
    }
    public void navegarA(Vista vista){
        this.stage.setScene(vista.getEscena());
    }
    
}
