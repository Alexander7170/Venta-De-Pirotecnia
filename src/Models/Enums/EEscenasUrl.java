/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Models.Enums;

import javafx.fxml.FXMLLoader;

/**
 *
 * @author Alexander
 */
public enum EEscenasUrl {
    EDIT_MERCADO("/Views/EditMercado.fxml"),
    EDIT_PIROTECNIA("/Views/EditPirotecnia.fxml"),
    EDIT_HORARIOS("/Views/EditHorarios.fxml"),
    EDIT_SUCURSAL("/Views/EditSucursal.fxml"),
    VENTANA_PRINCIPAL("/Views/VentanaPrincipal.fxml"),
    VER_MERCADOS("/Views/VerMercados.fxml"),
    GESTIONAR_PIROTECNIA("/Views/GestionarPirotecnia.fxml"),
    GESTIONAR_MERCADO("/Views/GestionarMercado.fxml");
    
    private String url;
    private EEscenasUrl(String url){
        this.url = url;
    }
    
    public String getUrl(){
        return this.url;
    }
}
