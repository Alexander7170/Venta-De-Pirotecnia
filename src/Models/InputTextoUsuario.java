/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.ParametroNuloException;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import java.awt.Container;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import Models.Interfaces.EsInputDeUsuario;

/**
 *
 * @author Alexander
 */
public class InputTextoUsuario implements EsInputDeUsuario{
    protected boolean permiteVacio;
    protected TextField textField;
    protected Label txtReglaRota;
    public InputTextoUsuario(TextField texto, boolean permiteVacio){
        if(texto == null){
            throw new ParametroNuloException("el TextField no puede ser nulo");
        }
        this.textField = texto;
        this.permiteVacio = permiteVacio;
        this.inicializarTextoReglaRota();
    }
    @Override
    public boolean esInputValido(){
        boolean esValido = true;
        if(permiteVacio == false && textField.getText().isEmpty()){
            esValido = false;
            this.txtReglaRota.setText("No puede estar vacio");
        }
        return esValido;
    }
    private void inicializarTextoReglaRota(){
        this.txtReglaRota = new Label();
        txtReglaRota.setTextFill(Color.RED);
        AnchorPane.setLeftAnchor(txtReglaRota, textField.getLayoutX() + textField.getPrefWidth() + 5);
        AnchorPane.setTopAnchor(txtReglaRota, textField.getLayoutY());
       ((AnchorPane) textField.getParent()).getChildren().add(txtReglaRota);
    }
    
    public void setPermiteVacio(boolean permiteVacio){
        this.permiteVacio = permiteVacio;
    }

    @Override
    public void resetearMensajeInputInvalido() {
        txtReglaRota.setText("");
    }
    public String getMensajeDeError(){
        return txtReglaRota.getText();
    }

    @Override
    public String getIdInput() {
        return textField.getId();
    }
    
    
}

