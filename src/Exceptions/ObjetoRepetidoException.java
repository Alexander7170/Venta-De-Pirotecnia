/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

import Enums.ESolucionesAExcepciones;

/**
 *
 * @author Alexander
 */
public class ObjetoRepetidoException extends RuntimeException{

    public ObjetoRepetidoException(String objectoRepetido) {
        super("El objecto a agregar o modificar ya existe en la lista o el map. Objecto repetido: " + objectoRepetido);
    }
    
}
