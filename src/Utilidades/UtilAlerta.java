/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

import Enums.ErroresPosiblesPorUsuario;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 *
 * @author Alexander
 */
public class UtilAlerta {
    private UtilAlerta(){}
    
    public static Alert crearAlerta(String headerText,AlertType tipoAlerta){
        Alert alerta = new Alert(tipoAlerta);
        alerta.setTitle(UtilAlerta.getTituloAlerta(tipoAlerta));
        alerta.setHeaderText(headerText);
        return alerta;
    }
    
    private static String getTituloAlerta(AlertType tipoAlerta){
        String titulo = "";
        switch (tipoAlerta){
            case ERROR:
                titulo = "Alerta: Error en tiempo de ejecucion";
                break;
            case CONFIRMATION:
                titulo = "Alerta: Se necesista confirmacion";
                break;
            case INFORMATION:
                titulo = "Alerta: Informacion que debe saber";
                break;
            case WARNING:
                titulo = "Alerta: Es posible que se ocacione un peligro";
        }
        return titulo;
    }
    public static void crearYMostrarAlertaError(ErroresPosiblesPorUsuario causaDeError, String detalles){
        UtilAlerta.crearAlertaErorr(causaDeError, detalles).showAndWait();
    }
    
    public static Alert crearAlertaErorr(ErroresPosiblesPorUsuario causaDeError, String detalles){
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle(UtilAlerta.getTituloAlerta(AlertType.ERROR));
        alerta.setContentText(causaDeError.getContexto());
        alerta.setHeaderText(causaDeError.getHeaderText() + detalles);
        return alerta;
    }
}
