/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Enums.ESolucionesAExcepciones;
import Enums.VistasURLS;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.GestorDeControladores;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableControladoresInferiores;
import javax.crypto.KEM;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class VentanaPrincipalController implements InyectableAdministradorDePantallas,Initializable, InyectableControladoresInferiores{
    @FXML
    private Button btnIrAProductosGuardados;
    @FXML
    private Button btnIrABusquedaDEProductos;
    @FXML
    private Button btnIrAGestionDeMercados;
    @FXML
    private Button btnSalir;
    @FXML
    private Button btnIrAGestionDePirotecnias;
    private GestionarMercadosController gestionarMercados;
    private GestionarPirotecniaController gestionarPirotecnia;
    private AdministradorDePantallas administradorDePantallas;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    @FXML
    private void irAProductosGuardados(){}
    @FXML
    private void irABusquedaDeProductos(){
        this.administradorDePantallas.navegarEnVentanaPrincipal(VistasURLS.BUSQUEDA_DE_PRODUCTOS);
    }
    @FXML
    private void irAGestionDeMercados(){
        gestionarMercados.iniciarPreparativos(); 
        this.administradorDePantallas.navegarEnVentanaPrincipal(VistasURLS.GESTIONAR_MERCADO);
        
    }
    @FXML
    private void irAGestionDePirotecnias(){/// IMPLEMENTAR TODOS LOS CONTROLADORES INFERIORES, DE MANERA QUE LOS SISTEMAS SE ACTUALIZAS JUNTO CON LAS LISTAS Y NO SE QUEDAN BUGUEADAS
        gestionarPirotecnia.iniciarPreparativos();
        this.administradorDePantallas.navegarEnVentanaPrincipal(VistasURLS.GESTIONAR_PIROTECNIA);
    }
    
    @FXML
    private void salir(){
        this.administradorDePantallas.cerrarVentanaPrincipal();
    }
    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas){
        if(administradorDePantallas == null){
            throw new ParametroNuloException("Administrador de pantallas");
        }
        this.administradorDePantallas = administradorDePantallas;
    }

    @Override
    public void inyectarControladores(GestorDeControladores gestor) {
        gestionarMercados = gestor.getGestionarMercadosController();
        gestionarPirotecnia = gestor.gestionarPirotecniaController();
    }

    
    
}
