/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controllers;

import Enums.ErroresPosiblesPorUsuario;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ParametroNuloException;
import Models.AdministradorDePantallas;
import Models.HorarioAtencion;
import Models.InputChoiBoxUsuario;
import Models.InputHorarioUsuario;
import Models.InputTextoUsuario;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableSistemas;
import Models.Sucursal;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import Models.Interfaces.esEditDeObjecto;
import Models.ListaDeInputsDatos;
import Models.Marca;
import Models.SistemaMarcas;
import Models.Sistemas;
import Utilidades.UtilAlerta;
import java.time.LocalTime;
import java.util.List;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author Alexander
 */
public class EditSucursalController implements Initializable , esEditDeObjecto<Sucursal>, InyectableAdministradorDePantallas, InyectableSistemas{
    @FXML private Button btnCancelar;
    @FXML private Button btnGuardar;
    @FXML private Button btnGuardarHorario;
    @FXML private TextField txtUbicacion;
    @FXML private TextField txtZona;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtHorarioInicio;
    @FXML private TextField txtHorarioFin;
    @FXML private ChoiceBox<HorarioAtencion> listaHorariosFS;
    @FXML private ChoiceBox<HorarioAtencion> listaHorariosDS;
    @FXML private ChoiceBox<HorarioAtencion>listaHorariosFeriados;
    @FXML private ChoiceBox<Marca> listaMarcas;
    private AdministradorDePantallas administradorDePantallas;
    private Sucursal modeloSucursal;
    private SistemaMarcas sistemaMarcas;
    private ListaDeInputsDatos listaDeInputsDatos;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        InputTextoUsuario inputUbicacion = new InputTextoUsuario(txtUbicacion, false);
        InputTextoUsuario inputZona = new InputTextoUsuario(txtZona, false);
        InputTextoUsuario inputTelefono = new InputTextoUsuario(txtTelefono, false);
        InputChoiBoxUsuario inputListaMarcas = new InputChoiBoxUsuario(listaMarcas, false);
        InputChoiBoxUsuario inputListaHorarioDS = new InputChoiBoxUsuario(listaHorariosDS, false);
        InputChoiBoxUsuario inputListaHorarioFS = new InputChoiBoxUsuario(listaHorariosFS, false);
        InputChoiBoxUsuario inputListaHorariosFeriados = new InputChoiBoxUsuario(listaHorariosFeriados, false);
        InputHorarioUsuario inputHorarioInicio = new InputHorarioUsuario(txtHorarioInicio, false);
        InputHorarioUsuario inputHorarioFin = new InputHorarioUsuario(txtHorarioFin, false);
        
        listaDeInputsDatos = new ListaDeInputsDatos();
        listaDeInputsDatos.agregarInputUsuarioALista(inputUbicacion);
        listaDeInputsDatos.agregarInputUsuarioALista(inputZona);
        listaDeInputsDatos.agregarInputUsuarioALista(inputTelefono);
        listaDeInputsDatos.agregarInputUsuarioALista(inputListaHorarioDS);
        listaDeInputsDatos.agregarInputUsuarioALista(inputListaHorarioFS);
        listaDeInputsDatos.agregarInputUsuarioALista(inputListaHorariosFeriados);
        listaDeInputsDatos.agregarInputUsuarioALista(inputHorarioInicio);
        listaDeInputsDatos.agregarInputUsuarioALista(inputHorarioFin);
    }
    @FXML
    private void cancelar(){
        administradorDePantallas.cerrarVentanaModal();
    }
    @FXML
    private void guardar(){
        if(listaDeInputsDatos.verificarTodosLosDatosMenos(List.of(txtHorarioFin.getId(), txtHorarioInicio.getId()))){
            modeloSucursal = new Sucursal(txtUbicacion.getText(),listaMarcas.getValue().getIdMarca(),txtZona.getText(), listaHorariosFS.getValue(), listaHorariosDS.getValue(), listaHorariosFeriados.getValue(), txtTelefono.getText());
            this.cancelar();
        }
    }
    @FXML
    private void guardarHorario(){
        if(listaDeInputsDatos.verificarSoloEstosDatos(List.of(txtHorarioFin.getId(), txtHorarioInicio.getId()))){
            HorarioAtencion horarioNuevo = new HorarioAtencion(txtHorarioInicio.getText(), txtHorarioFin.getText());
            listaHorariosDS.getItems().add(horarioNuevo);
            listaHorariosFS.getItems().add(horarioNuevo);
            listaHorariosFeriados.getItems().add(horarioNuevo);
        }
    }
    @Override
    public void inyectarAdministradorDePantallas(AdministradorDePantallas administradorDePantallas){
        if(administradorDePantallas == null){
            throw new ParametroNuloException("Administrador de pantallas");
        }
        this.administradorDePantallas = administradorDePantallas;
    }
    
    @Override
    public void cargarModeloAFormulario(){
        this.txtTelefono.setText(modeloSucursal.getTelefono());
        this.txtUbicacion.setText(modeloSucursal.getUbicacion());
        this.txtZona.setText(modeloSucursal.getZona());
        this.listaHorariosDS.setValue(modeloSucursal.getDs());
        this.listaHorariosFS.setValue(modeloSucursal.getFs());
        this.listaHorariosFeriados.setValue(modeloSucursal.getFeriados());
        this.listaMarcas.setValue(sistemaMarcas.buscarObjectoEnSistema(modeloSucursal.getIdMarca()));
        this.listaMarcas.setDisable(true);
    }
    
    @Override
    public void inyectarModelo(Sucursal modelo) {
        if(modelo == null){
            throw new ParametroNuloException("Modelo de sucursal de inyeccion");
        }
        this.modeloSucursal = modelo;
    }
    public void inyectarMarcaDeLaSucursal(Marca marca){
        if(marca == null){
            throw new ParametroNuloException("marca es nula, en el EditSucursal");
        }
        this.listaMarcas.setValue(marca);
    }

    @Override
    public Sucursal getModelo() {
        return modeloSucursal;
    }
    @Override
    public void limpiarFormulario() {
        this.txtTelefono.setText("");
        this.txtUbicacion.setText("");
        this.txtZona.setText("");
        this.txtHorarioFin.setText("");
        this.txtHorarioInicio.setText("");
        this.listaHorariosDS.setValue(null);
        this.listaHorariosFS.setValue(null);
        this.listaHorariosFeriados.setValue(null);
        listaMarcas.setDisable(false);
    }

    @Override
    public void inyectarSistemas(Sistemas sistemas) {
        sistemaMarcas = sistemas.getSistemaMarcas();
    }
    
    public void iniciarPreparativos(List<HorarioAtencion> todosLosHorariosDeAtencion) {
        if(todosLosHorariosDeAtencion == null){
            throw new ParametroNuloException("listaHorarioAtencion");
        }
        modeloSucursal = null;
        listaMarcas.getItems().addAll(sistemaMarcas.getDatosDelSistema());
        limpiarFormulario();
        listaDeInputsDatos.resetearMensajesInputInvalido();
        listaHorariosFeriados.getItems().setAll(todosLosHorariosDeAtencion);
        listaHorariosDS.getItems().setAll(todosLosHorariosDeAtencion);
        listaHorariosFS.getItems().setAll(todosLosHorariosDeAtencion);
    }
    
}
