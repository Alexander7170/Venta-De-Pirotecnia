/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compraventapirotecnia;

import Enums.VistasURLS;
import Models.AdministradorDePantallas;
import Models.Sistemas;
import Models.ArbolDeNodos;
import Models.GestorDeControladores;
import Models.ManipuladorDeVentana;
import Utilidades.UtilAlerta;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author Alexander
 */
public class CompraVentaPirotecnia extends Application{
    private Sistemas sistemas;
    private AdministradorDePantallas administradorDePantallas;
    private ArbolDeNodos menu;
    private ArbolDeNodos gestionPirotecnia;
    private ArbolDeNodos gestionMercado;
    private ArbolDeNodos editProducto;
    private ArbolDeNodos editMercado;
    private ArbolDeNodos editSucursal;
    private ArbolDeNodos editPirotecnia;
    private ArbolDeNodos verMercados;
    private ManipuladorDeVentana ventanaNoModal;
    private ManipuladorDeVentana ventanaModal;
    private GestorDeControladores gestorDeControladores;
    @Override
    public void start(Stage stage) throws Exception {
            this.iniciarAgarradorDeExepciones();
            this.inicializarVentanas(stage);
            this.gestorDeControladores = new GestorDeControladores();
            this.administradorDePantallas = new AdministradorDePantallas(ventanaNoModal, ventanaModal);
            this.sistemas = new Sistemas();
            this.inicializarArbolesDeNodos();
            this.agregarArbolesAAdministradorDePantallas();
            gestorDeControladores.inyectarDependencias(administradorDePantallas, sistemas);
            administradorDePantallas.mostrarVentanaPrincipal();
            administradorDePantallas.navegarEnVentanaPrincipal(VistasURLS.VENTANA_PRINCIPAL);
            
    }
    public void inicializarVentanas(Stage stage){
        this.ventanaNoModal = new ManipuladorDeVentana(stage);
        this.ventanaNoModal.configurarTitulo("VENTANA PRINCIPAL");
        this.ventanaModal = new ManipuladorDeVentana(Modality.APPLICATION_MODAL);
        
    }
    public void agregarArbolesAAdministradorDePantallas(){
        administradorDePantallas.agregarNuevoArbolDeNodos(gestionMercado);
        administradorDePantallas.agregarNuevoArbolDeNodos(gestionPirotecnia);
        administradorDePantallas.agregarNuevoArbolDeNodos(verMercados);
        administradorDePantallas.agregarNuevoArbolDeNodos(editSucursal);
        administradorDePantallas.agregarNuevoArbolDeNodos(editPirotecnia);
        administradorDePantallas.agregarNuevoArbolDeNodos(editProducto);
        administradorDePantallas.agregarNuevoArbolDeNodos(editMercado);
        administradorDePantallas.agregarNuevoArbolDeNodos(menu);
    }
    public void inicializarArbolesDeNodos(){
        menu = new ArbolDeNodos(VistasURLS.VENTANA_PRINCIPAL,gestorDeControladores);
        
        gestionPirotecnia = new ArbolDeNodos(VistasURLS.GESTIONAR_PIROTECNIA, gestorDeControladores);
        gestionMercado = new ArbolDeNodos(VistasURLS.GESTIONAR_MERCADO,gestorDeControladores);
        System.out.println("llego");
        editProducto = new ArbolDeNodos(VistasURLS.EDIT_PRODUCTO,gestorDeControladores);
        editMercado = new ArbolDeNodos(VistasURLS.EDIT_MERCADO,gestorDeControladores);
        editSucursal = new ArbolDeNodos(VistasURLS.EDIT_SUCURSAL,gestorDeControladores);
        editPirotecnia = new ArbolDeNodos(VistasURLS.EDIT_PIROTECNIA,gestorDeControladores);
        verMercados = new ArbolDeNodos(VistasURLS.BUSQUEDA_DE_PRODUCTOS,gestorDeControladores);
    }
    public void iniciarAgarradorDeExepciones(){
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
             if(e instanceof RuntimeException){
                UtilAlerta.crearAlerta("ERROR CRITICO", Alert.AlertType.ERROR).showAndWait();
                System.out.println(e.getMessage());
                e.printStackTrace();
                Platform.exit();
            }
            });
    }
    public static void main(String[] args) {
        Application.launch(args);
    }

}
