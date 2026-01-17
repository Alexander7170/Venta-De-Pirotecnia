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
public class SistemaSucursales extends SistemaBase<Sucursal>{

    public SistemaSucursales() {
        super(Sucursal.class,"Datos_Sucursales", ETipoItem.SUCURSAL);
    }
    
}
