/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class LogicaHorarioAtencionInvalida extends Exception{

    public LogicaHorarioAtencionInvalida(String desde, String hasta) {
        super("El horario de atencio: " + desde + " es mayor al horario de atencion: " + hasta + "Esto no es posible logicamente.");
    }
    
    
}
