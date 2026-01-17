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
public class SistemaMarcas extends SistemaBase<Marca>{
    public SistemaMarcas() {
        super(Marca.class,"Datos_Marcas.json", ETipoItem.MARCA);
    }

}
