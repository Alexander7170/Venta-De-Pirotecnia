/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Controllers.Utilidades.UtilAlerta;
import Controllers.Utilidades.UtilEscenaPrincipal;
import Controllers.Utilidades.UtilLoader;
import Controllers.Utilidades.UtilStage;
import Exceptions.Items.ItemRepetidoException;
import Exceptions.NumeroNegativoException;
import Models.Enums.EErroresExteriores;
import Models.Marca;
import Models.Producto;
import Models.SistemaMarcas;
import Models.Sucursal;
import Persistencia.ManipuladorArchivoJson;
import Models.Enums.EEscenasUrl;
import Models.Pirotecnia;
import Models.SistemaPirotecnia;
import Models.SistemaProductos;
import Models.SistemaSucursales;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class GestionarMercadosController implements Initializable {
    
    // TODOS LOS MERCADOS EXISTENTES
    @FXML
    private ChoiceBox<Marca> listaMercados;
    
    // DATOS BASICOS DEL MERCADO SELECCIONADO
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtCompraMinima;
    @FXML
    private TextField txtSitioWeb;
    @FXML
    private CheckBox incluyeIVA;
    
    // BOTONES QUE MANIPULAN LA PERSISTENCIA DE MERCADOS
    @FXML
    private Button btnCrearNuevoMercado;
    @FXML
    private Button btnEliminarMercado;
    
    // BOTENES ADICIONALES
    @FXML
    private CheckBox edicionDeDatos;
    @FXML
    private Button btnResetearValoresPredeterminados;
    @FXML
    private Button btnGuardarCambios;
    @FXML
    private Button btnVolver;
    
    // TODAS LOS PRODUCTOS
    @FXML
    private ListView<Producto> listaProductos;
    
    // BOTONES QUE MANIPULAS LOS PRODUCTOS Y PERSISTENCIA DEL MERCADO
    @FXML
    private Button btnAgregarProducto;
    @FXML
    private Button btnEliminarProducto;
    @FXML
    private Button btnEditarProducto;
    
    // TODAS LAS SUCURSALES
    @FXML
    private ListView<Sucursal> listaSucursales;
    
    // BOTONES QUE MANIPULAN LAS SUCURSALES
    @FXML
    private Button btnAgregarSucursal;
    @FXML
    private Button btnEditarSucursal;
    @FXML
    private Button btnEliminarSucursal;
    
    private boolean guardoCambios;
    private Parent rootAnterior;
    private Marca marcaNueva;
    
    // ATRIBUTOS DE PERSISTENCIA;
    private ManipuladorArchivoJson<Marca> archivoMarcas;
    private ManipuladorArchivoJson<Pirotecnia> archivoPirotecnias;
    private ManipuladorArchivoJson<Producto> archivoProductos;
    private ManipuladorArchivoJson<Marca> archivoSucursales;
    private SistemaMarcas sistemaMarcas;
    private SistemaProductos sistemaProductos;
    private SistemaSucursales sistemaSucursales;
    private SistemaPirotecnia sistemaPirotecnia;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        guardoCambios = true;
        sistemaMarcas = new SistemaMarcas();
        sistemaSucursales = new SistemaSucursales();
        archivoMarcas = new ManipuladorArchivoJson<>(Marca.class, GestionarMercadosController.nombreArchivoPersistencia);
        deshabilitarEdicionDeDatos();
        if(!archivoMarcas.estaVacioArchivo()){
            getSistemaMarcas().setMarcas(archivoMarcas.cargarMapaJson());
            refrescarLista();
        }
    }    
    @FXML
    private void crearNuevoMercado(){
       Marca marcaNueva = this.verEditMercado(null);
       if(marcaNueva != null){
           try {
               this.getSistemaMarcas().añadirMarca(marcaNueva);
           } catch (ItemRepetidoException e) {
               UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.ITEM_REPETIDO, marcaNueva.toString());
           }
           refrescarLista();
           setGuardoCambios(false);
       }
    }
    @FXML
    private void eliminarMercado(){
        Marca marcaEliminar = listaMercados.getSelectionModel().getSelectedItem();
        if(marcaEliminar == null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NO_SELECCIONO_ITEM, "Eliminar una marca");
        }
        else{
            getSistemaMarcas().eliminarMarca(marcaEliminar);
            refrescarLista();
            setGuardoCambios(false);
        }
    }
    private void editarMercado(){
        Marca viejaMarca = listaMercados.getSelectionModel().getSelectedItem();
        if(viejaMarca == null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NO_SELECCIONO_ITEM, "Modificar una Pirotecnia");
        }
        else{
            Marca nuevaMarca = this.verEditMercado(viejaMarca);
            this.getSistemaMarcas().modificarMarca(viejaMarca, nuevaMarca);
            this.refrescarLista();
        }
    }
    
    @FXML
    private void volver(){
        UtilEscenaPrincipal.cambiarRoot(rootAnterior);
    }
    
    @FXML
    private void resetearValoresPredeterminados(){
    }
    @FXML
    private void edicionDeDatos(){
        if(edicionDeDatos.isSelected()){
            habilitarEdicionDeDatos();
        }
        else{
            deshabilitarEdicionDeDatos();
        }
    }
    
    private void habilitarEdicionDeDatos(){
        btnAgregarProducto.setVisible(true);
        btnEditarProducto.setVisible(true);
        btnEliminarProducto.setVisible(true);
        btnAgregarSucursal.setVisible(true);
        btnEditarSucursal.setVisible(true);
        btnEliminarSucursal.setVisible(true);
        btnResetearValoresPredeterminados.setVisible(true);
        btnGuardarCambios.setVisible(true);
    }
    
    private void deshabilitarEdicionDeDatos(){
        btnAgregarProducto.setVisible(false);
        btnEditarProducto.setVisible(false);
        btnEliminarProducto.setVisible(false);
        btnAgregarSucursal.setVisible(false);
        btnEditarSucursal.setVisible(false);
        btnEliminarSucursal.setVisible(false);
        btnResetearValoresPredeterminados.setVisible(false);
        if(guardoCambios){
            btnGuardarCambios.setVisible(false);
        }
    }
    
    @FXML
    private void guardarCambios(){
        Marca marcaVieja = listaMercados.getValue();
        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String SCompraMinima = txtCompraMinima.getText();
        String sitioWeb = txtSitioWeb.getText();
        boolean incluyeIVA = this.incluyeIVA.isSelected();
        ArrayList<Sucursal> sucursales = new ArrayList<>(listaSucursales.getSelectionModel().getSelectedItems());
        String nombreCampoVacioError = null;
        String nombreCampoConString = null;
        if(id.isEmpty()){
            nombreCampoVacioError = "Id";
        }
        else if(nombre.isEmpty()){
            nombreCampoVacioError = "Nombre";
        }
        else if(SCompraMinima.isEmpty()){
            nombreCampoVacioError = "Compra minima";
        }
        else if(sucursales.isEmpty()){
            nombreCampoVacioError = "Sucursales";
        }
        else if(!SCompraMinima.matches("-?\\d+")){
            nombreCampoConString = "Compra Minima";
        }
        else{
            int compraMinima = Integer.parseInt(SCompraMinima);
            Marca marcaNueva = new Marca();
            try {
                if(sitioWeb.isEmpty()){
                    marcaNueva = new Marca(nombre, nombre, compraMinima, incluyeIVA);
                }
                else{
                    marcaNueva = new Marca(nombre, sitioWeb, nombre, compraMinima, incluyeIVA);
                }
            } catch (NumeroNegativoException e) {
                UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.NUMERO_NEGATIVO, "Compra Minima");
            }
            setGuardoCambios(true);
        }
        if(nombreCampoVacioError != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_INCOMPLETO, nombreCampoVacioError);
        }
        else if(nombreCampoConString != null){
            UtilAlerta.crearYMostrarAlertaError(EErroresExteriores.CAMPO_CON_CARACTERES, nombreCampoConString);
        }
    }
    
    
    @FXML
    private void agregarSucursal(){
        Sucursal sucursalNueva = this.verEditSucursal(null);
        if(sucursalNueva != null){
            try {
                listaSucursales.getItems().add(sucursalNueva);
            } catch (Exception e) {
            }
            setGuardoCambios(false);
        }
    }
    @FXML
    private void editarSucursal(){
        setGuardoCambios(false);
    }
    @FXML
    private void eliminarSucursal(){ 
        setGuardoCambios(false);
    }
    @FXML
    private void agregarProducto(){
        setGuardoCambios(false);
    }
    @FXML
    private void editarProducto(){
        setGuardoCambios(false);
        
    }
    @FXML
    private void eliminarProducto(){
        setGuardoCambios(false);
    }
    
    public Marca verEditMercado(Marca m){
        FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.EDIT_MERCADO.getUrl(), this.getClass());
        Stage stage = null;
        try {
            stage = UtilStage.getStage(loader, "Nueva Marca", Modality.APPLICATION_MODAL);
            }catch (IOException e) {
            System.out.println(e.getMessage());
            }
        EditMercadoController controladorEditMercado = loader.getController();
        controladorEditMercado.setMarcaNueva(m);
        stage.showAndWait();
        return controladorEditMercado.getMarcaNueva();
    }

    public ManipuladorArchivoJson<Marca> getArchivoMarcas() {
        return archivoMarcas;
    }

    public void setArchivoMarcas(ManipuladorArchivoJson<Marca> archivoMarcas) {
        this.archivoMarcas = archivoMarcas;
    }

    public SistemaMarcas getSistemaMarcas() {
        return sistemaMarcas;
    }

    public void setSistemaMarcas(SistemaMarcas sistemaMarcas) {
        this.sistemaMarcas = sistemaMarcas;
    }

    public boolean isGuardoCambios() {
        return guardoCambios;
    }

    public void setGuardoCambios(boolean guardoCambios) {
        this.guardoCambios = guardoCambios;
    }

    public Parent getRootAnterior() {
        return rootAnterior;
    }

    public void setRootAnterior(Parent rootAnterior) {
        this.rootAnterior = rootAnterior;
    }
    
    private void refrescarLista(){
        listaMercados.getItems().setAll(this.getSistemaMarcas().getListaMarcas());
    }


    public Marca getMarcaNueva() {
        return marcaNueva;
    }

    public void setMarcaNueva(Marca marcaNueva) {
        if(marcaNueva != null){
            this.marcaNueva = marcaNueva;
            txtId.setText(this.getMarcaNueva().getIdMarca());
            txtNombre.setText(this.getMarcaNueva().getNombre());
            txtCompraMinima.setText(String.valueOf(this.getMarcaNueva().getCompraMinima()));
            incluyeIVA.setSelected(this.getMarcaNueva().incluyeIVA());
            if(this.getMarcaNueva().getSitioWeb() != null){
                txtSitioWeb.setText(this.getMarcaNueva().getSitioWeb());
            }
        }
    }
    private Sucursal verEditSucursal(Sucursal sucursal){
        FXMLLoader loader = UtilLoader.getLoader(EEscenasUrl.EDIT_SUCURSAL.getUrl(), this.getClass());
        Stage stage = new Stage();
        try {
            stage = UtilStage.getStage(loader, "Configurar Sucursal", Modality.APPLICATION_MODAL);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        EditSucursalController controladorEditSucursal = loader.getController();
        controladorEditSucursal.setSucursalNueva(sucursal);
        stage.showAndWait();
        return controladorEditSucursal.getSucursalNueva();
    }
       
    
}
