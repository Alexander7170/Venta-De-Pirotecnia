/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.ParametroNuloException;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import Models.Interfaces.EsInputDeUsuario;

/**
 *
 * @author Alexander
 */
public class InputChoiBoxUsuario implements EsInputDeUsuario{
    private boolean permiteNulo;
    private ChoiceBox choiceBox;
    private Label txtReglaRota;
    public InputChoiBoxUsuario(ChoiceBox choiceBox, boolean permiteNulo) {
        if(choiceBox == null){
            throw new ParametroNuloException("No puede ser nulo choiceBox");
        }
        this.permiteNulo = permiteNulo;
        this.choiceBox = choiceBox;
        this.inicializarTxtReglaRota();
    }

    @Override
    public boolean esInputValido() {
        boolean esValido = true;
        if(permiteNulo == false && choiceBox.getValue() == null){
            esValido = false;
            txtReglaRota.setText("Tiene que elegir uno ");
        }
        return esValido;
    }
    public void inicializarTxtReglaRota(){
        this.txtReglaRota = new Label();
        txtReglaRota.setTextFill(Color.RED);
        AnchorPane.setLeftAnchor(txtReglaRota, choiceBox.getLayoutX() + choiceBox.getPrefWidth()+ 5);
        AnchorPane.setTopAnchor(txtReglaRota, choiceBox.getLayoutY());
        ((AnchorPane) choiceBox .getParent()).getChildren().add(txtReglaRota);
    }


    @Override
    public void resetearMensajeInputInvalido() {
        txtReglaRota.setText("");
    }

    @Override
    public String getIdInput() {
        return choiceBox.getId();
    }
    
    
    
}
