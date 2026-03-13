/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

import Controllers.BusquedaDeProductosController;
import Controllers.EditMercadoController;
import Controllers.EditPirotecniaController;
import Controllers.EditProductoController;
import Controllers.EditSucursalController;
import Controllers.GestionarMercadosController;
import Controllers.GestionarPirotecniaController;
import Controllers.VentanaPrincipalController;

/**
 *
 * @author Alexander
 */
public enum VistasURLS {
    EDIT_MERCADO("/Views/EditMercado.fxml", "Editar un mercado", EditMercadoController.class),
    EDIT_PIROTECNIA("/Views/EditPirotecnia.fxml", "Editar una pirotecnia", EditPirotecniaController.class),
    EDIT_PRODUCTO("/Views/EditProducto.fxml", "Editar un producto", EditProductoController.class),
    EDIT_SUCURSAL("/Views/EditSucursal.fxml", "Editar una sucursal", EditSucursalController.class),
    VENTANA_PRINCIPAL("/Views/VentanaPrincipal.fxml", "Ventana principal", VentanaPrincipalController.class),
    BUSQUEDA_DE_PRODUCTOS("/Views/BusquedaDeProductos.fxml", "Mercados",BusquedaDeProductosController.class),
    GESTIONAR_PIROTECNIA("/Views/GestionarPirotecnia.fxml", "Gestionar pirotecnia",GestionarPirotecniaController.class),
    GESTIONAR_MERCADO("/Views/GestionarMercado.fxml", "Gestionar mercado",GestionarMercadosController.class);
    
    private String url;
    private String tituloDeVentana;
    private Class<?> clase;
    private VistasURLS(String url, String tituloDeVentana, Class<?> clase){
        this.url = url;
        this.tituloDeVentana = tituloDeVentana;
        this.clase = clase;
    }
    
    public String getUrl(){
        return this.url;
    }
    public String getTituloDeVentana(){
        return this.tituloDeVentana;
    }
    public Class<?> getClase(){
        return this.clase;
    }
}
