/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

/**
 *
 * @author Alexander
 */
public abstract class Chekar {
    public static boolean esNulo(Object valor){
        return valor == null;
    }
    public static boolean esNegativo(int numero){
        return numero < 0;
    }
    public static boolean esNegativo(Number numero){
        return numero.doubleValue()<0;
    }
    public static boolean esNuloYVacio(String string){
        return Chekar.esNulo(string) && string.isEmpty();
    }
    public static boolean esUnEntero(String string){
        boolean esUnNumero = true;
        try {
            Integer.parseInt(string);
        } catch (NumberFormatException e) {
            esUnNumero = false;
        }
        return esUnNumero;
    }
    public static boolean esUnDecimal(String string){
        boolean esUnDecimal = true;
        try {
            Double.parseDouble(string);
        } catch (NumberFormatException e) {
            esUnDecimal = false;
        }
        return esUnDecimal;
    }
}
