/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;


/**
 *
 * @author Alexander
 */
public class ParametroNuloException extends RuntimeException {
    
    public ParametroNuloException(String parametroNulo ) {
        super("Error, tipo de dato pasado como parametro es NULL." + parametroNulo);
    }
}
