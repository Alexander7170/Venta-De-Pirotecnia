/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models.Utilidades;

/**
 *
 * @author Alexander
 */
public abstract class UtilComparaciones{
    
    public static <E extends Comparable<E>> boolean esMayorValorA(E valorAComparar, E otroValor){
        return valorAComparar.compareTo(otroValor) > 0;
    }
    public static <E extends Comparable <E>> boolean esMenorValorA(E valorAComparar, E otroValor){
        return valorAComparar.compareTo(otroValor) < 0;
    }
    public static <E extends Comparable<E>> boolean estaValorEntre(E valorAcomparar,E minimo, E maximo){
        return valorAcomparar.compareTo(minimo) >= 0 && valorAcomparar.compareTo(maximo) <= 0;
    }
}
