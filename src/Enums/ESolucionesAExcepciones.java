/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

/**
 *
 * @author Alexander
 */
public enum ESolucionesAExcepciones {
    CERRAR_APLICACION_E_INFORMAR("imposible que la aplicacion funcione por lo tanto se cerrara la aplicacion inmediatamente");
    private String mensajeDeSolucionParaUsuario;
    
    private ESolucionesAExcepciones(String mensajeDeSolucionParaUsusario){
        this.mensajeDeSolucionParaUsuario = mensajeDeSolucionParaUsusario;
    }
    
    public String getMensajeDeSolucionParaUsuario(){
        return this.mensajeDeSolucionParaUsuario;
    }
}
