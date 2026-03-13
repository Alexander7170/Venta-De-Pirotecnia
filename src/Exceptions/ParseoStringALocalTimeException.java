 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class ParseoStringALocalTimeException extends RuntimeException{

    public ParseoStringALocalTimeException(String nombreVariableMal) {
        super("No se pudo parsear el String a LocalDate. " + "Variable mal:" + nombreVariableMal);
    }
}
