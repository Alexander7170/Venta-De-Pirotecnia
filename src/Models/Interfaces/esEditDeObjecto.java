/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models.Interfaces;

/**
 *
 * @author Alexander
 */
public interface esEditDeObjecto<T> {
    void inyectarModelo(T muestra);
    T getModelo();
    void cargarModeloAFormulario();
    void limpiarFormulario();
}
