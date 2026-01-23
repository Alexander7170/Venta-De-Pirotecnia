/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Models.Enums.EEscenasUrl;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

/**
 *
 * @author Alexander
 */
public class Vista {
    private Scene escena;
    private Parent root;
    private FXMLLoader loader;
    public Vista(EEscenasUrl urlDeLaEscena, Class<?> claseDesdeDondeSeCarga)throws IOException{
        this.loader = new FXMLLoader(claseDesdeDondeSeCarga.getResource(urlDeLaEscena.getUrl()));
        this.root = loader.load();
        this.escena = new Scene(root);
    }
    
    public <T> T getControlador(){
        return loader.getController();
    }

    public Scene getEscena() {
        return escena;
    }

    public Parent getRoot() {
        return root;
    }

    public FXMLLoader getLoader() {
        return loader;
    }
    
    
}
