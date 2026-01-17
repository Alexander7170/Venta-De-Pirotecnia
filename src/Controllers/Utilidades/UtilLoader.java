/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers.Utilidades;

import javafx.fxml.FXMLLoader;

/**
 *
 * @author Alexander
 */
public abstract class UtilLoader {
    
    public static FXMLLoader getLoader(String url, Class<?> clase){
        return new FXMLLoader(clase.getResource(url));
    }
}
