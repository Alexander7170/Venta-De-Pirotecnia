/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Models.Enums;



/**
 *
 * @author Alexander
 */
public enum ETipoItem {
    MARCA("una marca"),
    HORARIO("un horario"),
    SUCURSAL("una sucursal"),
    PIROTECNIA("una pirotecnia"),
    PRODUCTO("un producto"),
    NOMBRE_ARCHIVO("un nombre de un archivo"),
    CLASE("una clase"),
    ENUM("un enum");
    private String nombreSimple;
    private ETipoItem(String nombreSimple) {
        this.nombreSimple = nombreSimple;
    }
    public String getNombreSimple() {
        return nombreSimple;
    }
}
