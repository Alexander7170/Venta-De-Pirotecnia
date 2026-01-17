/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Models.Interfaces;

/**
 *
 * @author Alexander
 */
public interface ComparablePorValor <E>{
    boolean esMayorA(E valor);
    boolean esMenorA(E valor);
    boolean estaAlrededorDe(E valor, E diferencia);
}
