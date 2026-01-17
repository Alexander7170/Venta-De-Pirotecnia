/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers.Utilidades;

import Models.Enums.EErroresExteriores;
import static Models.Enums.EErroresExteriores.BUG;
import static Models.Enums.EErroresExteriores.CAMPO_CON_CARACTERES;
import static Models.Enums.EErroresExteriores.CAMPO_INCOMPLETO;
import static Models.Enums.EErroresExteriores.NO_SELECCIONO_ITEM;
import static Models.Enums.EErroresExteriores.NUMERO_NEGATIVO;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.paint.Color;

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
    public static void crearYMostrarAlertaError(EErroresExteriores causaDeError, String detalles){
        UtilAlerta.crearAlertaErorr(causaDeError, detalles).showAndWait();
    }
    
    public static Alert crearAlertaErorr(EErroresExteriores causaDeError, String detalles){
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle(UtilAlerta.getTituloAlerta(AlertType.ERROR));
        alerta.setContentText(causaDeError.getContexto());
        alerta.setHeaderText(causaDeError.getHeaderText() + detalles);
        return alerta;
    }
        
}
