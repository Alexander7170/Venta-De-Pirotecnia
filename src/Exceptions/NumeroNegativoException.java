/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;


/**
 *
 * @author Alexander
 */
public class NumeroNegativoException extends RuntimeException{

    public NumeroNegativoException(String nombreCampoNegativo) {
        super("un numero es negativo y no se puede instanciar con un numero negativo. Representacion del numero: " + nombreCampoNegativo);
    }
    
}
