/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Utilidades.UtilAlerta;

import Enums.ErroresPosiblesPorUsuario;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.InputTextoNumericoUsuario;
import Models.InputTextoUsuario;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Marca;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import Models.Interfaces.esEditDeObjecto;
import Models.ListaDeInputsDatos;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditMercadoController implements Initializable, esEditDeObjecto<Marca>,InyectableAdministradorDePantallas{
    
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtCompraMinima;
    @FXML
    private TextField txtSitioWeb;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnSalir;
    @FXML
    private CheckBox incluyeIVA;
    private AdministradorDePantallas administradorDePantallas;
    private Marca modeloMercado;
    private ListaDeInputsDatos listaInputsDatos;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listaInputsDatos = new ListaDeInputsDatos();
        InputTextoUsuario inputNombre = new InputTextoUsuario(txtNombre, false);
        InputTextoUsuario inputCompraMinima = new InputTextoNumericoUsuario(txtCompraMinima, false,false, false);
        InputTextoUsuario inputSitioWeb = new InputTextoUsuario(txtSitioWeb, true);
        listaInputsDatos.agregarInputUsuarioALista(inputNombre);
        listaInputsDatos.agregarInputUsuarioALista(inputCompraMinima);
        listaInputsDatos.agregarInputUsuarioALista(inputSitioWeb);
    }    

    @FXML
    private void salir(){
        administradorDePantallas.cerrarVentanaModal();
    }
    @FXML
    private void guardar(){
        if(listaInputsDatos.verificarTodosLosDatos()){
            if(modeloMercado == null){
                this.modeloMercado = new Marca(txtNombre.getText(), txtSitioWeb.getText(), Integer.parseInt(txtCompraMinima.getText()), incluyeIVA.isSelected());
                }
            else{
                this.modeloMercado = new Marca(modeloMercado.getId(),txtNombre.getText(), txtSitioWeb.getText(), Integer.parseInt(txtCompraMinima.getText()), incluyeIVA.isSelected());
            }
            this.salir();
        }
    }
    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas){
        if(administradorDePantallas == null){
            throw new ParametroNuloException("Administrador de pantallas");
        }
        else{
            this.administradorDePantallas = administradorDePantallas;
        }
    }
    @Override
    public void inyectarModelo(Marca modeloRecibido) {
        if(modeloRecibido == null){
            throw new ParametroNuloException("ModeloMercado de inyeccion");
        }
        this.modeloMercado = modeloRecibido;
    }
    @Override
    public void cargarModeloAFormulario(){
        txtNombre.setText(modeloMercado.getNombre());
        txtCompraMinima.setText(String.valueOf(modeloMercado.getCompraMinima()));
        incluyeIVA.setSelected(modeloMercado.incluyeIVA());
        txtSitioWeb.setText(modeloMercado.getSitioWeb());
        
    }

    @Override
    public Marca getModelo() {
        Marca modeloADevoler = modeloMercado;
        modeloMercado = null;
        return modeloADevoler;
    }

    @Override
    public void limpiarFormulario() {
        this.txtCompraMinima.setText("");
        this.txtSitioWeb.setText("");
        this.txtNombre.setText("");
        this.incluyeIVA.setSelected(false);
    }

    public void iniciarPreparativos() {
        limpiarFormulario();
        listaInputsDatos.resetearMensajesInputInvalido();
    }
    
}
