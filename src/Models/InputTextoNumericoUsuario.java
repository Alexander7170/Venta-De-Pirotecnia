/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import javafx.scene.control.TextField;

/**
 *
 * @author Alexander
 */
public class InputTextoNumericoUsuario extends InputTextoUsuario{
    private boolean permiteNegativo;
    private boolean permitirNumeroDecimal;
    private Double numeroDelTexto;
    public InputTextoNumericoUsuario(TextField textField, boolean permiteVacio, boolean permiteNegativo, boolean permiteNumeroDecimal){
        super(textField, permiteVacio);
        this.permiteNegativo = permiteNegativo;
        this.permitirNumeroDecimal = permiteNumeroDecimal;
    }
    @Override
    public boolean esInputValido(){
        boolean esValido = super.esInputValido();
        if(esValido){
            if(sePuedeParsearADouble() == false ){
                esValido = false;
                txtReglaRota.setText("Debe poner un valor numerico");
            }
            else if(permiteNegativo == false && esNegativo()){
                txtReglaRota.setText("No puede poner un numero negativo");
                esValido = false;
            }
            else if(permitirNumeroDecimal == false && sePuedeParsearAEntero() == false){
                esValido = false;
                txtReglaRota.setText("Debe poner un numero entero, no un numero decimal");
            }
        }
        return esValido;
    }
    private boolean sePuedeParsearADouble(){
        boolean sePuede = true;
        try {
            numeroDelTexto = Double.parseDouble(textField.getText());
        } catch (NumberFormatException e) {
            sePuede = false;
        }
        return sePuede;
    }
    private boolean sePuedeParsearAEntero(){
        boolean sePuede = true;
        try {
            Integer.parseInt(textField.getText());
        } catch (NumberFormatException e) {
            sePuede = false;
        }
        return sePuede;
    }
    
    private boolean esNegativo(){
        boolean esNegativo = true;
        if(numeroDelTexto >= 0){
            esNegativo = false;
        }
        return esNegativo;
    }
}
