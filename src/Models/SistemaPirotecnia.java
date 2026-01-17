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
public class SistemaPirotecnia extends SistemaBase<Pirotecnia>{

    public SistemaPirotecnia() {
        super(Pirotecnia.class,"Datos_Pirotecnias.json", ETipoItem.PIROTECNIA);
    }
    
}
