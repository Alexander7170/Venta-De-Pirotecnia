/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import javafx.scene.control.TextField;

/**
 *
 * @author Alexander
 */
public class InputHorarioUsuario extends InputTextoUsuario{
    public InputHorarioUsuario(TextField textField, boolean puedeEstarVacio){
        super(textField,puedeEstarVacio);
    }
    @Override
    public boolean esInputValido(){
        boolean esValido = super.esInputValido();
        if(esValido && esUnHorarioAtencion() == false){
            super.txtReglaRota.setText("Formato incorrecto");
            esValido = false;
        }
        return esValido;
    }
    
    private boolean esUnHorarioAtencion(){
        boolean esUnHorario = true;
        try {
            LocalTime.parse(super.textField.getText());
        } catch (DateTimeParseException e) {
            esUnHorario = false;
        }
        return esUnHorario;
    }
}
