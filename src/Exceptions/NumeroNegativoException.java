/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class NumeroNegativoException extends Exception{

    public NumeroNegativoException(String nombreCampoNegativo) {
        super("Un campo tiene numeros negativos o es igual a 0 cuando deberia ser positivo. Nombre Campo incorrecto: "+ nombreCampoNegativo);
    }
    
}
