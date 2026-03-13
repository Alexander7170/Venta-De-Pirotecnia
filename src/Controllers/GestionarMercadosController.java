/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Utilidades.UtilAlerta;
import Enums.ErroresPosiblesPorUsuario;
import Models.Marca;
import Models.Producto;
import Models.SistemaMarcas;
import Models.Sucursal;
import Enums.VistasURLS;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.GestorDeControladores;
import Models.SistemaProductos;
import Models.SistemaSucursales;
import Models.Sistemas;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableSistemas;
import Models.Interfaces.InyectableControladoresInferiores;
import Models.Interfaces.TienePreparativos;
/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class GestionarMercadosController implements Initializable,InyectableAdministradorDePantallas,InyectableControladoresInferiores,InyectableSistemas, TienePreparativos {
    
    // TODOS LOS MERCADOS EXISTENTES
    @FXML private ChoiceBox<Marca> listaMercados;
    
    // DATOS BASICOS DEL MERCADO SELECCIONADO
    @FXML private Label txtNombre;
    @FXML private Label txtCompraMinima;
    @FXML private Label txtSitioWeb;
    @FXML private Label txtIncluyeIVA;
    
    // BOTONES QUE MANIPULAN LA PERSISTENCIA DE MERCADOS
    @FXML private Button btnCrearUnMercado;
    @FXML private Button btnEditarUnMercado;
    @FXML private Button btnEliminarMercado;
    
    // BOTENES ADICIONALES
    @FXML private Button btnReestablecer;
    @FXML private Button btnGuardarCambios;
    @FXML private Button btnVolver;
    
    // BOTONES QUE MANIPULAS LOS PRODUCTOS
    @FXML private Button btnAgregarProducto;
    @FXML private Button btnEliminarProducto;
    @FXML private Button btnEditarProducto;
    
    // LISTAS VIEW
    @FXML private ListView<Sucursal> listaSucursales;
    @FXML private ListView<Producto> listaProductos;
    
    // BOTONES QUE MANIPULAN LAS SUCURSALES
    @FXML private Button btnAgregarSucursal;
    @FXML private Button btnEditarSucursal;
    @FXML private Button btnEliminarSucursal;
    // ATRIBUTOS DE PERSISTENCIA;
    private SistemaMarcas sistemaMarcas;
    private SistemaProductos sistemaProductos;
    private SistemaSucursales sistemaSucursales;
    private AdministradorDePantallas administradorDePantallas;
    private boolean guardoCambios;
    // CONTROLADORES
    private EditSucursalController editSucursal;
    private EditProductoController editProducto;
    private EditMercadoController editMercado;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.listaMercados.valueProperty().addListener((laListaDeMercados, valorViejo, valorNuevo)->{
            if(valorNuevo == null){
                txtCompraMinima.setText("");
                txtNombre.setText("");
                txtSitioWeb.setText("");
                txtIncluyeIVA.setText("");
                btnAgregarSucursal.setDisable(true);
                btnEliminarMercado.setDisable(true);
                btnEditarUnMercado.setDisable(true);
                btnAgregarProducto.setDisable(true);
                System.out.println("entro a valor nuevo null");
                limpiarListaSucursales();
                limpiarListaProductos();
            }
            else{
                btnAgregarSucursal.setDisable(false);
                btnEliminarMercado.setDisable(false);
                btnEditarUnMercado.setDisable(false);
                btnAgregarProducto.setDisable(false);
                actualizarListaSucursales();
                actualizarListaProductos();
                txtCompraMinima.setText(String.valueOf(valorNuevo.getCompraMinima()));
                txtNombre.setText(valorNuevo.getNombre());
                if(valorNuevo.getSitioWeb().isEmpty()){
                    txtSitioWeb.setText("No tiene sitio web");
                }
                else{
                    txtSitioWeb.setText(valorNuevo.getSitioWeb());
                }
                if(valorNuevo.incluyeIVA()){
                    txtIncluyeIVA.setText("SI");
                }
                else{
                    txtIncluyeIVA.setText("NO");
                }
            }
        });
        listaProductos.getSelectionModel().selectedItemProperty().addListener((obs, valorViejo, valorNuevo)->{
            if(valorNuevo == null){
                btnEditarProducto.setDisable(true);
                btnEliminarProducto.setDisable(true);
            }
            else{
                btnEditarProducto.setDisable(false);
                btnEliminarProducto.setDisable(false);
            }
        });
        listaSucursales.getSelectionModel().selectedItemProperty().addListener((obs, valorViejo, valorNuevo)->{
            if(valorNuevo == null){
                btnEditarSucursal.setDisable(true);
                btnEliminarSucursal.setDisable(true);
            }
            else{
                btnEditarSucursal.setDisable(false);
                btnEliminarSucursal.setDisable(false);
            }
        });
        
    }
    //FXML
    
    //MARCA
    
    @FXML
    private void crearUnMercado(){
        editMercado.iniciarPreparativos();
        this.administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_MERCADO);
        Marca marcaRecibida = this.editMercado.getModelo();
        if (marcaRecibida != null) {
            sistemaMarcas.agregar(marcaRecibida);
            this.actualizarListaMarcas();
            this.listaMercados.setValue(marcaRecibida);
            this.guardoCambios = false;
        }
    }
    @FXML
    private void editarUnMercado(){
        editMercado.iniciarPreparativos();
        editMercado.inyectarModelo(getMarcaSeleccionada());
        editMercado.cargarModeloAFormulario();
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_MERCADO);
        Marca marcaNueva = this.editMercado.getModelo();
        sistemaMarcas.modificar(getMarcaSeleccionada(), marcaNueva);
        actualizarListaMarcas();
        listaMercados.setValue(marcaNueva);  
        this.guardoCambios = false;
           
    }
    
    @FXML
    private void eliminarMercado(){
        Marca marcaEliminar = this.getMarcaSeleccionada();
        
        this.sistemaSucursales.eliminarSucursalesDe(marcaEliminar);
        this.sistemaProductos.eliminarProductodeUna(marcaEliminar);
        this.sistemaMarcas.eliminar(marcaEliminar);
        this.actualizarListaMarcas();
        this.guardoCambios = false;
        
    }
    
    @FXML
    private void agregarSucursal(){
        editSucursal.iniciarPreparativos(sistemaSucursales.getHorariosDeAtencionDeTodasSucursales());
        editSucursal.inyectarMarcaDeLaSucursal(this.getMarcaSeleccionada());
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_SUCURSAL);
        Sucursal sucursalNueva = this.editSucursal.getModelo();
        if(sucursalNueva != null){
            this.sistemaSucursales.agregar(sucursalNueva);
            this.actualizarListaSucursales();
            this.guardoCambios = false;
        }
    }
    @FXML
    private void editarSucursal(){
        editSucursal.iniciarPreparativos(sistemaSucursales.getHorariosDeAtencionDeTodasSucursales());
        Sucursal sucursalSeleccionada = this.getSucursalSeleccionada();
        this.editSucursal.inyectarModelo(sucursalSeleccionada);
        editSucursal.cargarModeloAFormulario();
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_SUCURSAL);
        sistemaSucursales.modificar(sucursalSeleccionada, editSucursal.getModelo());
        actualizarListaSucursales();
        this.guardoCambios = false;
        
        
        
    }
    @FXML
    private void eliminarSucursal(){
        Sucursal sucursalSeleccionada = this.getSucursalSeleccionada();
        this.sistemaSucursales.eliminar(sucursalSeleccionada);
        this.actualizarListaSucursales();
        this.guardoCambios = false;
        
    }
    @FXML
    private void agregarProducto(){
        editProducto.iniciarPreparativos();
        editProducto.inyectarMarcaDistribuidora(getMarcaSeleccionada());
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_PRODUCTO);
        Producto nuevoProducto = editProducto.getModelo();
        if(nuevoProducto != null){
            if(sistemaProductos.existeYa(nuevoProducto)){
                UtilAlerta.crearYMostrarAlertaError(ErroresPosiblesPorUsuario.ITEM_REPETIDO, "Ya existe");
            }
            else{
                sistemaProductos.agregar(nuevoProducto);
                actualizarListaProductos();
                guardoCambios = false;
            }
            
        }
    }
    @FXML
    private void editarProducto(){
        Producto productoSeleccioando = getProductoSeleccionado();
        editProducto.iniciarPreparativos();
        editProducto.inyectarModelo(productoSeleccioando);
        editProducto.cargarModeloAFormulario();
        administradorDePantallas.navegarAVentanaModal(VistasURLS.EDIT_PRODUCTO);
        sistemaProductos.modificar(productoSeleccioando, editProducto.getModelo());
        actualizarListaProductos();
        guardoCambios = false;
        
    }
    @FXML
    private void eliminarProducto(){
        Producto productoSeleccionado = getProductoSeleccionado();
        sistemaProductos.eliminar(productoSeleccionado);
        actualizarListaProductos();
        this.guardoCambios = false;
        
    }
    
    @FXML
    private void guardarCambios(){
        sistemaMarcas.guardarCambios();
        sistemaSucursales.guardarCambios();
        sistemaProductos.guardarCambios();
        this.guardoCambios = true;
    }
    @FXML
    private void reestablecer(){
        this.sistemaMarcas.cargarDatosDeArchivoAMapa();
        this.sistemaSucursales.cargarDatosDeArchivoAMapa();
        this.sistemaProductos.cargarDatosDeArchivoAMapa();
        this.actualizarListaMarcas();
         this.guardoCambios = true;
    }
    @FXML
    private void volver(){
        if(guardoCambios == false){
            Optional<ButtonType> sePresionnoUnBoton = UtilAlerta.crearAlerta("No a guardado los cambios aun, desea guardar cambios?", Alert.AlertType.CONFIRMATION).showAndWait();
            if(sePresionnoUnBoton.isPresent() && sePresionnoUnBoton.get() == ButtonType.OK){
                this.guardarCambios();
                this.actualizarListaMarcas();
            }
            else{
                this.reestablecer();
            }
        }
        this.administradorDePantallas.retrocederAtras();
    }
    private void actualizarListaMarcas(){
        listaMercados.getItems().setAll(this.sistemaMarcas.getDatosDelSistema());
        listaMercados.setValue(null);
    }
    
    private void actualizarListaSucursales(){
        listaSucursales.getItems().setAll(sistemaSucursales.getSucursalesDeUna(this.getMarcaSeleccionada()));
    }
    private void limpiarListaSucursales(){
        listaSucursales.getItems().clear();
    }
    private void limpiarListaProductos(){
        listaProductos.getItems().clear();
    }
    
    private void actualizarListaProductos(){
        listaProductos.getItems().setAll(this.sistemaProductos.getProductosDeUna(this.getMarcaSeleccionada()));
    }
    
    public Marca getMarcaSeleccionada(){
        return this.listaMercados.getSelectionModel().getSelectedItem();
    }
    private Sucursal getSucursalSeleccionada(){
        return listaSucursales.getSelectionModel().getSelectedItem();
    }
    private Producto getProductoSeleccionado(){
        return this.listaProductos.getSelectionModel().getSelectedItem();
    }
    
    private void crearExcepcionParametroNulo(String nombrePametro){
        throw new ParametroNuloException(nombrePametro);
    }
    

    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas) {
        if(administradorDePantallas == null){
            crearExcepcionParametroNulo("Administrador de pantallas");
        }
        this.administradorDePantallas = administradorDePantallas;
    }

    @Override
    public void inyectarControladores(GestorDeControladores gestorDeConstroladores) {
        this.editMercado = gestorDeConstroladores.getEditMercadoController();
        this.editProducto = gestorDeConstroladores.getEditProductoController();
        this.editSucursal = gestorDeConstroladores.getEditSucursalController();
    }

    @Override
    public void inyectarSistemas(Sistemas sistemas) {
        if(sistemas == null){
            crearExcepcionParametroNulo("Sistemas nulo");
        }
        this.sistemaMarcas = sistemas.getSistemaMarcas();
        this.sistemaProductos = sistemas.getSistemaProductos();
        this.sistemaSucursales = sistemas.getSistemaSucursales();
        this.actualizarListaMarcas();
    }

    @Override
    public void iniciarPreparativos() {
        actualizarListaMarcas();
        btnAgregarSucursal.setDisable(true);
        btnEditarSucursal.setDisable(true);
        btnEliminarSucursal.setDisable(true);
        btnEliminarMercado.setDisable(true);
        btnEditarUnMercado.setDisable(true);
        btnAgregarProducto.setDisable(true);
        btnEditarProducto.setDisable(true);
        btnEliminarProducto.setDisable(true);
        guardoCambios = true;
    }
    
}
