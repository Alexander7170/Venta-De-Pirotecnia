/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Utilidades.UtilAlerta;
import Enums.ErroresPosiblesPorUsuario;
import Enums.EMarcaFabricadoras;
import Enums.ETipoPirotecnia;
import static Enums.ETipoPirotecnia.TORTAS;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.InputChoiBoxUsuario;
import Models.InputTextoNumericoUsuario;
import Models.InputTextoUsuario;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Pirotecnia;
import Models.Torta;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import Models.Interfaces.esEditDeObjecto;
import Models.ListaDeInputsDatos;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditPirotecniaController implements Initializable,esEditDeObjecto<Pirotecnia>, InyectableAdministradorDePantallas{
    
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnCancelar;
    @FXML
    private ChoiceBox<ETipoPirotecnia> listaTiposPirotecnias;
    @FXML
    private ChoiceBox<EMarcaFabricadoras> listaMarcasFabricadoras;
    @FXML
    private TextField txtNumeroTiros;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtImagen;
    @FXML
    private TextField txtPuntuacionCalidad;
    @FXML
    private Label labelNumeroTiros;
    private Pirotecnia modeloPirotecnia;
    private AdministradorDePantallas AdministradorDePantallas;
    private ListaDeInputsDatos listaInputUsuario;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.listaInputUsuario = new ListaDeInputsDatos();
        InputChoiBoxUsuario inputMarcasFabricadoras = new InputChoiBoxUsuario(listaMarcasFabricadoras, false);
        InputTextoUsuario inputId = new InputTextoUsuario(txtId, false);
        InputTextoUsuario inputNombre = new InputTextoUsuario(txtNombre, false);
        InputTextoNumericoUsuario inputNumeroTiros = new InputTextoNumericoUsuario(txtNumeroTiros, false, false, false);
        InputTextoUsuario inputImagen = new InputTextoUsuario(txtImagen, true);
        InputTextoNumericoUsuario inputPuntuacionCalidad = new InputTextoNumericoUsuario(txtPuntuacionCalidad, false, true, true);
        InputChoiBoxUsuario inputTipoPirotecnia = new InputChoiBoxUsuario(listaTiposPirotecnias, false);
        listaInputUsuario.agregarInputUsuarioALista(inputImagen);
        listaInputUsuario.agregarInputUsuarioALista(inputNumeroTiros);
        listaInputUsuario.agregarInputUsuarioALista(inputNombre);
        listaInputUsuario.agregarInputUsuarioALista(inputId);
        listaInputUsuario.agregarInputUsuarioALista(inputPuntuacionCalidad);
        listaInputUsuario.agregarInputUsuarioALista(inputTipoPirotecnia);
        listaInputUsuario.agregarInputUsuarioALista(inputMarcasFabricadoras);
        listaTiposPirotecnias.getItems().addAll(ETipoPirotecnia.values());
        listaMarcasFabricadoras.getItems().addAll(EMarcaFabricadoras.values());
        listaTiposPirotecnias.setOnAction(e->{
            if(listaTiposPirotecnias.getValue() == ETipoPirotecnia.TORTAS){
                txtNumeroTiros.setVisible(true);
                labelNumeroTiros.setVisible(true);
            }
            else{
                labelNumeroTiros.setVisible(false);
                txtNumeroTiros.setVisible(false);
            }
            
        });
    }
    
    @FXML
    private void guardar(){
        boolean sePuedeCrearPirotecnia = listaInputUsuario.verificarTodosLosDatosMenos(txtNumeroTiros.getId());
        if(listaTiposPirotecnias.getValue() == ETipoPirotecnia.TORTAS){
            if(listaInputUsuario.verificarSoloUnDato(txtNumeroTiros.getId()) == false){
                sePuedeCrearPirotecnia = false;
            }
        }
        if(sePuedeCrearPirotecnia){
            this.modeloPirotecnia = new Torta(Integer.parseInt(txtNumeroTiros.getText()), listaMarcasFabricadoras.getValue(),txtNombre.getText(), txtId.getText(), listaTiposPirotecnias.getValue(), txtImagen.getText(), Double.parseDouble(txtPuntuacionCalidad.getText()));
            this.cancelar();
        }
    }
    
    @FXML
    private void cancelar(){
        this.AdministradorDePantallas.cerrarVentanaModal();
    }

    @Override
    public Pirotecnia getModelo() {
        return this.modeloPirotecnia;
    }
    @Override
    public void inyectarModelo(Pirotecnia pirotecnia) {
        if(pirotecnia == null){
            throw new ParametroNuloException("La pirotecnia a intectar no puede ser nula");
        }
        this.modeloPirotecnia = pirotecnia;
        cargarModeloAFormulario();
    }

    @Override
    public void cargarModeloAFormulario() {
        if(this.getModelo() == null){
           throw new ObjetoInexistenteEnSistemaException("Modelo a cargar");
        }
        else{
            txtId.setText(modeloPirotecnia.getNumeroDeProducto());
            txtImagen.setText(modeloPirotecnia.getImgURL());
            txtNombre.setText(modeloPirotecnia.getNombre());
            txtPuntuacionCalidad.setText(String.valueOf(modeloPirotecnia.getPuntuacionCalidad()));
            listaMarcasFabricadoras.setValue(modeloPirotecnia.getMarcaFabricadora());
            listaTiposPirotecnias.setValue(modeloPirotecnia.getTipoPirotecnia());
            if(modeloPirotecnia.getTipoPirotecnia() == TORTAS){
                Torta torta = (Torta)modeloPirotecnia;
                txtNumeroTiros.setText(String.valueOf(torta.getNumeroTiros()));
            }
            txtId.setDisable(true);
            listaMarcasFabricadoras.setDisable(true);
        }
    }

    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas) {
        if(administradorDePantallas == null){
            throw new ParametroNuloException("El administrador de pantallas no puede ser nulo");
        }
        this.AdministradorDePantallas = administradorDePantallas;
    }
    public void iniciarPreparativos(){
        modeloPirotecnia = null;
        limpiarFormulario();
        listaInputUsuario.resetearMensajesInputInvalido();
    }

    @Override
    public void limpiarFormulario() {
        txtId.setText("");
        txtImagen.setText("");
        txtNombre.setText("");
        txtNumeroTiros.setText("");
        txtPuntuacionCalidad.setText("");
        listaMarcasFabricadoras.setValue(null);
        listaTiposPirotecnias.setValue(null);
        txtId.setDisable(false);
        listaMarcasFabricadoras.setDisable(false);
    }
    
    
    
}
