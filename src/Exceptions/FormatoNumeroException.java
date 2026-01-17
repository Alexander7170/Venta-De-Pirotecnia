/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Alexander
 */
public class FormatoNumeroException extends Exception{

    public FormatoNumeroException(String CampoIncorrecto) {
        super("Un campo numerico tiene valores en un formato incorrecto /n Campo incorrecto: " + CampoIncorrecto);
    }
    
}
