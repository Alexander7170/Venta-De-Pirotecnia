/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers.Utilidades;

import javafx.scene.Parent;
import javafx.scene.Scene;

/**
 *
 * @author Alexander
 */
public abstract class UtilEscenaPrincipal {
    private static Scene escena;

    public static Scene getEscenaPrincipal() {
        return UtilEscenaPrincipal.escena;
    }
    
    public static void cambiarRoot(Parent otro){
        escena.setRoot(otro);
    }
    
    public static Parent getRoot(){
        return UtilEscenaPrincipal.escena.getRoot();
    }

    public static void setEscenaPrincipal(Scene escena) {
        UtilEscenaPrincipal.escena = escena;
    }
    
    
}
