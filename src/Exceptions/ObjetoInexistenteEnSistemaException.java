/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class ObjetoInexistenteEnSistemaException extends RuntimeException{

    public ObjetoInexistenteEnSistemaException(String objectoInexistente ) {
        super("El objeto no existe en la lista o el map. Objecto inexistente: "+ objectoInexistente);
    }
    
}
