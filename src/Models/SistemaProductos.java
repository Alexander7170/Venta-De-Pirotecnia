/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Models.Enums.ETipoItem;

/**
 *
 * @author Alexander
 */
public class SistemaProductos extends SistemaBase<Producto>{

    public SistemaProductos() {
        super(Producto.class, "Datos_Productos.json", ETipoItem.PRODUCTO);
    }
    
    
}
