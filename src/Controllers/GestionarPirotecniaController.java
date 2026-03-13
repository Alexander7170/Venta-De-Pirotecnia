/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Enums.ErroresPosiblesPorUsuario;
import Utilidades.UtilAlerta;
import Models.Pirotecnia;
import Models.SistemaPirotecnia;
import Enums.VistasURLS;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.GestorDeControladores;
import Models.Interfaces.InyectableSistemas;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableControladoresInferiores;
import Models.Producto;
import Models.SistemaProductos;
import Models.Sistemas;
import Models.Interfaces.TienePreparativos;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class GestionarPirotecniaController implements Initializable, InyectableAdministradorDePantallas, InyectableSistemas, InyectableControladoresInferiores, TienePreparativos{

    @FXML private Button btnAgregar;
    @FXML private Button btnModificar;
    @FXML private Button btnEliminar;
    @FXML private ListView<Pirotecnia> listaPirotecnia;
    @FXML private Button btnVolver;
    @FXML private Button btnGuardarCambios;
    @FXML private Button btnCrearProducto;
    private SistemaPirotecnia sistemaPirotecnia;
    private SistemaProductos sistemaProductos;
    private AdministradorDePantallas administradorDePantallas;
    private EditPirotecniaController editPirotecnia;
    private EditProductoController editProducto;
    private boolean guardoCambios;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.guardoCambios = true;
        listaPirotecnia.getSelectionModel().selectedItemProperty().addListener((obs,viejoValor,nuevoValor)->{
            if(nuevoValor != null){
                this.habilitarBotonos();
            }
            else{
                this.deshabilitarBotones();
            }
        });
    }
    
    @FXML
    private void agregar(){
        editPirotecnia.iniciarPreparativos();
        this.administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_PIROTECNIA);
        Pirotecnia pirotecniaNueva = editPirotecnia.getModelo();
        if(pirotecniaNueva != null){
            this.sistemaPirotecnia.agregar(pirotecniaNueva);
            this.refrescarListaPirotecnia();
            this.guardoCambios = false;
        }
    }
    @FXML
    private void modificar(){
        Pirotecnia viejaPirotecnia = this.getPirotecniaSeleecionada();
        editPirotecnia.iniciarPreparativos();
        editPirotecnia.inyectarModelo(viejaPirotecnia);
        editPirotecnia.cargarModeloAFormulario();
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_PIROTECNIA);
        Pirotecnia nuevaPirotecnia = editPirotecnia.getModelo();
        this.sistemaPirotecnia.modificar(viejaPirotecnia, nuevaPirotecnia);
        this.refrescarListaPirotecnia();
        this.guardoCambios = false;
    }
    @FXML
    private void eliminar(){
        Pirotecnia p = getPirotecniaSeleecionada();
        this.sistemaPirotecnia.eliminar(p);
        this.sistemaProductos.eliminarProductosdeUna(p);
        this.refrescarListaPirotecnia();
        this.guardoCambios = false;
    }
    @FXML
    private void volver(){
        if(!guardoCambios){
            Alert alerta =UtilAlerta.crearAlerta("Es posible que se pierdan algunos cambios. Desea guardar los cambios? ", Alert.AlertType.CONFIRMATION);
            Optional<ButtonType> unBoton = alerta.showAndWait();
            if(unBoton.isPresent() && unBoton.get() == ButtonType.OK){
                guardarCambios();
            }
            else{
                reestableces();
            }
        }
        this.administradorDePantallas.retrocederAtras();
        
       
    }
    private void reestableces(){
        this.sistemaPirotecnia.cargarDatosDeArchivoAMapa();
        this.sistemaProductos.cargarDatosDeArchivoAMapa();
    }
    
    @FXML
    private void crearProducto(){
        editProducto.iniciarPreparativos();
        editProducto.inyectarModeloPirotecnia(getPirotecniaSeleecionada());
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_PRODUCTO);
        Producto nuevoProducto = editProducto.getModelo();
        if(nuevoProducto != null){
            if(sistemaProductos.existeYa(nuevoProducto)){
                UtilAlerta.crearYMostrarAlertaError(ErroresPosiblesPorUsuario.ITEM_REPETIDO, "Ya existe");
            }
            else{
               sistemaProductos.agregar(nuevoProducto); 
               guardoCambios = false;
            }
            
        }
    }
    @FXML
    private void guardarCambios(){
        this.sistemaPirotecnia.guardarCambios();
        this.sistemaProductos.guardarCambios();
        guardoCambios = true;
    }
    
    private void refrescarListaPirotecnia(){
        this.listaPirotecnia.getItems().setAll(sistemaPirotecnia.getDatosDelSistema());
    }
    
    private Pirotecnia getPirotecniaSeleecionada(){
        return listaPirotecnia.getSelectionModel().getSelectedItem();
    }
    private void habilitarBotonos(){
        this.btnCrearProducto.setDisable(false);
        btnEliminar.setDisable(false);
        btnModificar.setDisable(false);
    }
    private void deshabilitarBotones(){
        this.btnCrearProducto.setDisable(true);
        btnEliminar.setDisable(true);
        btnModificar.setDisable(true);
    }
    

    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas) {
        if(administradorDePantallas == null){
            throw new ParametroNuloException("Administrador de pantalas" );
        }
        this.administradorDePantallas = administradorDePantallas;
    }

    @Override
    public void inyectarSistemas(Sistemas sistemas) {
        if(sistemas == null){
                throw new ParametroNuloException("Sistemas");
            }
        else{
            this.sistemaPirotecnia = sistemas.getSistemaPirotecnia();
            refrescarListaPirotecnia();
            this.sistemaProductos = sistemas.getSistemaProductos();
        }
    }

    @Override
    public void inyectarControladores(GestorDeControladores gestor) {
        this.editPirotecnia = gestor.getEditPirotecniaController();
        this.editProducto = gestor.getEditProductoController();
    }

    @Override
    public void iniciarPreparativos() {
        this.guardoCambios = true;
        this.deshabilitarBotones();
        this.refrescarListaPirotecnia();
    }
    
    
    
    
}
