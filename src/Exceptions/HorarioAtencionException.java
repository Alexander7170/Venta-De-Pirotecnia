/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class HorarioAtencionException extends RuntimeException{

    public HorarioAtencionException(String desde, String hasta) {
        super("Error en la logica del horario de atencion. " + "Valor Desde: " + desde + ". Valor hasta: " + hasta);
    }
}
