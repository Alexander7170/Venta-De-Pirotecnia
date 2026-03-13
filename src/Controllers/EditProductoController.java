/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Enums.ESolucionesAExcepciones;
import Enums.ErroresPosiblesPorUsuario;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.InputChoiBoxUsuario;
import Models.InputTextoNumericoUsuario;
import Models.InputTextoUsuario;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableSistemas;
import Models.Interfaces.esEditDeObjecto;
import Models.ListaDeInputsDatos;
import Models.Marca;
import Models.Pirotecnia;
import Models.Producto;
import Models.SistemaMarcas;
import Models.SistemaPirotecnia;
import Models.Sistemas;
import Utilidades.UtilAlerta;
import Utilidades.Chekar;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditProductoController implements Initializable,esEditDeObjecto<Producto>, InyectableAdministradorDePantallas, InyectableSistemas{
    @FXML private Button btnGuardar;
    @FXML private Button btnSalir;
    @FXML private TextField txtPrecio;
    @FXML private ChoiceBox<Pirotecnia> listaPirotecnia;
    @FXML private ChoiceBox<Marca> listaMarcas;
    
    private SistemaPirotecnia sistemaPirotecnia;
    private SistemaMarcas sistemaMarcas;
    private Producto modeloProducto;
    private ListaDeInputsDatos listaDeDatosDeInputs;
    private AdministradorDePantallas administradorDePantallas;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listaDeDatosDeInputs = new ListaDeInputsDatos();
        InputTextoUsuario inputPrecio = new InputTextoNumericoUsuario(txtPrecio, false,false,false);
        InputChoiBoxUsuario inputPirotecniaSeleccionada = new InputChoiBoxUsuario(listaPirotecnia, false);
        InputChoiBoxUsuario inputMarcaSeleccionada = new InputChoiBoxUsuario(listaMarcas, false);
        listaDeDatosDeInputs.agregarInputUsuarioALista(inputPrecio);
        listaDeDatosDeInputs.agregarInputUsuarioALista(inputPirotecniaSeleccionada);
        listaDeDatosDeInputs.agregarInputUsuarioALista(inputMarcaSeleccionada);
        // TODO
    }
    
    @FXML
    private void guardar(){
        if(listaDeDatosDeInputs.verificarTodosLosDatos()){
            Pirotecnia modeloPirotecnia = listaPirotecnia.getValue();
            Marca marcaDistribuidora = listaMarcas.getValue();
            this.modeloProducto = new Producto(modeloPirotecnia.getId(), marcaDistribuidora.getId(),Integer.parseInt(txtPrecio.getText()), marcaDistribuidora.incluyeIVA());
            this.salir();
        }
    } 
    @FXML
    private void salir(){
        this.administradorDePantallas.cerrarVentanaModal();
    }
    
    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas){
        this.verificarParametroNulo(administradorDePantallas, "AdministradorDePantallas");
        this.administradorDePantallas = administradorDePantallas;
        
    }
    @Override
    public void inyectarSistemas(Sistemas sistemas){
        this.verificarParametroNulo(sistemas, "Sistemas");
        this.sistemaPirotecnia = sistemas.getSistemaPirotecnia();
        this.sistemaMarcas = sistemas.getSistemaMarcas();
    }

    @Override
    public void inyectarModelo(Producto muestra) {
        this.verificarParametroNulo(muestra, "ProductoMuestra");
        this.modeloProducto = muestra;
    }

    @Override
    public Producto getModelo() {
        return modeloProducto;
    }

    @Override
    public void cargarModeloAFormulario() {
        if(modeloProducto == null){
            throw new ObjetoInexistenteEnSistemaException("Modelo a cargar");
        }
        this.txtPrecio.setText(String.valueOf(modeloProducto.getPrecio()));
        this.listaMarcas.setValue(sistemaMarcas.buscarObjectoEnSistema(modeloProducto.getIdDistribuidora()));
        this.listaPirotecnia.setValue(sistemaPirotecnia.buscarObjectoEnSistema(modeloProducto.getIdPirotecnia()));
        this.listaMarcas.setDisable(true);
        
        listaPirotecnia.setDisable(true);
    }
    public void inyectarMarcaDistribuidora(Marca marcaDistribuidora){
        verificarParametroNulo(marcaDistribuidora, "marcaDistribuidora");
        this.listaMarcas.setValue(marcaDistribuidora);
    }
    public void inyectarModeloPirotecnia(Pirotecnia pirotecnia){
        verificarParametroNulo(pirotecnia, "pirotecnia");
        this.listaPirotecnia.setValue(pirotecnia);
    }
    
    private void verificarParametroNulo(Object parametroNulo, String nombreParametroNulo){
        if(nombreParametroNulo == null){
            throw new ParametroNuloException(nombreParametroNulo);
        }
    }

    @Override
    public void limpiarFormulario() {
        this.txtPrecio.setText("");
        this.listaMarcas.setValue(null);
        this.listaPirotecnia.setValue(null);
        listaMarcas.setDisable(false);
        listaPirotecnia.setDisable(false);
    }

    public void iniciarPreparativos() {
        this.modeloProducto = null;
        listaDeDatosDeInputs.resetearMensajesInputInvalido();
        this.listaMarcas.getItems().setAll(this.sistemaMarcas.getDatosDelSistema());
        this.listaPirotecnia.getItems().setAll(this.sistemaPirotecnia.getDatosDelSistema());
        limpiarFormulario();
    }
    
    
    
}
