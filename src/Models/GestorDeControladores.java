/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Controllers.EditMercadoController;
import Controllers.EditPirotecniaController;
import Controllers.EditProductoController;
import Controllers.EditSucursalController;
import Controllers.GestionarMercadosController;
import Controllers.GestionarPirotecniaController;
import Controllers.VentanaPrincipalController;
import Enums.ESolucionesAExcepciones;
import Enums.VistasURLS;
import Exceptions.ObjetoInexistenteEnSistemaException;
import Exceptions.ParametroNuloException;
import Models.Interfaces.InyectableSistemas;
import Utilidades.Chekar;
import java.util.HashMap;
import java.util.Map;
import Models.Interfaces.InyectableAdministradorDePantallas;
import Models.Interfaces.InyectableControladoresInferiores;

/**
 *
 * @author Alexander
 */
public class GestorDeControladores {
    private Map<VistasURLS, Object> mapaDeControladores;
    
    public GestorDeControladores(){
        this.mapaDeControladores = new HashMap<>();
    }
    public void inyectarUnControlador(VistasURLS vista, Object object){
        if(Chekar.esNulo(vista)){
            throw new ParametroNuloException("VistaURL");
        }
        else if(object == null){
            throw new ParametroNuloException("Objecto");
        }
        else if(vista.getClase() != object.getClass()){
            System.out.println(vista.getClase() + " " + object.getClass());
            throw new ObjetoInexistenteEnSistemaException("Object");
        }
        else{
            mapaDeControladores.put(vista, object);
        }
        
    }
    public void inyectarDependencias(AdministradorDePantallas administradorDePantallas, Sistemas sistemas){
        for(Object objeto: mapaDeControladores.values()){
            if(objeto instanceof InyectableAdministradorDePantallas){
                ((InyectableAdministradorDePantallas) objeto).inyectarAdministradorDePantallas(administradorDePantallas);
            }
            if(objeto instanceof InyectableSistemas){
                ((InyectableSistemas) objeto).inyectarSistemas(sistemas);
            }
            if(objeto instanceof InyectableControladoresInferiores){
                ((InyectableControladoresInferiores) objeto).inyectarControladores(this);
            }
        }
    }
    
    public EditPirotecniaController getEditPirotecniaController(){
        return (EditPirotecniaController)mapaDeControladores.get(VistasURLS.EDIT_PIROTECNIA);
    }
    public EditSucursalController getEditSucursalController(){
        return (EditSucursalController)mapaDeControladores.get(VistasURLS.EDIT_SUCURSAL);
    }
    public EditProductoController getEditProductoController(){
        return (EditProductoController)mapaDeControladores.get(VistasURLS.EDIT_PRODUCTO);
    }
    public EditMercadoController getEditMercadoController(){
        return (EditMercadoController)mapaDeControladores.get(VistasURLS.EDIT_MERCADO);
    }
    public VentanaPrincipalController getVentanaPrincipalController(){
        return (VentanaPrincipalController)mapaDeControladores.get(VistasURLS.VENTANA_PRINCIPAL);
    }
    public GestionarMercadosController getGestionarMercadosController(){
        return (GestionarMercadosController)mapaDeControladores.get(VistasURLS.GESTIONAR_MERCADO);
    }
    public GestionarPirotecniaController gestionarPirotecniaController(){
        return (GestionarPirotecniaController)mapaDeControladores.get(VistasURLS.GESTIONAR_PIROTECNIA);
    }
}
