/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.ParametroNuloException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Alexander
 */
public class SistemaProductos extends SistemaBase<Producto>{

    public SistemaProductos() {
        super(Producto.class, "Datos_Productos.json", "Producto");
    }
    public List<Producto> getProductosDeUna(Marca marca){
        if(marca == null){
            throw new ParametroNuloException("Marca");
        }
        List<Producto> productosDeEsaMarca = new ArrayList<>();
        for(Producto item: super.getDatosDelSistema()){
            if(item.esMarcaDe(marca.getIdMarca())){
                productosDeEsaMarca.add(item);
            }
        }
        return productosDeEsaMarca;
    }
    public List<Producto> getProductosDeUna(Pirotecnia pirotecnia){
        String idPirotecnia = pirotecnia.getId();
        if(pirotecnia == null){
            throw new ParametroNuloException("Pirotecnia");
        }
        List<Producto> productosDeUnaPirotecnia = new ArrayList<>();
        for(Producto item: super.getDatosDelSistema()){
            if(item.esModeloPirotecniaDe(idPirotecnia)){
                productosDeUnaPirotecnia.add(item);
            }
        }
        return productosDeUnaPirotecnia;
    }
    public void eliminarProductosdeUna(Pirotecnia pirotecnia){
        List<Producto> productosAEliminar = this.getProductosDeUna(pirotecnia);
        for(Producto itemProducto: productosAEliminar){
            super.eliminar(itemProducto);
        }
    }
    
    public void eliminarProductodeUna(Marca marca){
        if(marca == null){
            throw new ParametroNuloException("Productos de esa marca");
        }
        List<Producto> productosAEliminar = this.getProductosDeUna(marca);
        for(Producto itemProducto: productosAEliminar){
            super.eliminar(itemProducto);
        }
    }
    
}
