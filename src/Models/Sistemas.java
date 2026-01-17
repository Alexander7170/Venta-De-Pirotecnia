/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Models.Enums.ETipoItem;
import Models.Interfaces.Identificable;
import Persistencia.ManipuladorArchivoJson;

/**
 *
 * @author Alexander
 */
public class Sistemas{
    private final SistemaPirotecnia sistemaPirotecnia;
    private final SistemaProductos sistemaProductos;
    private final SistemaSucursales sistemaSucursales;
    private final SistemaMarcas sistemaMarcas;
    
    public Sistemas() {
        this.sistemaMarcas = new SistemaMarcas();
        this.sistemaPirotecnia = new SistemaPirotecnia();
        this.sistemaProductos = new SistemaProductos();
        this.sistemaSucursales = new SistemaSucursales();
    }
    public SistemaMarcas getSistemaMarcas() {
        return sistemaMarcas;
    }
    public SistemaPirotecnia getSistemaPirotecnia() {
        return sistemaPirotecnia;
    }

    public SistemaProductos getSistemaProductos() {
        return sistemaProductos;
    }

    public SistemaSucursales getSistemaSucursales() {
        return sistemaSucursales;
    }

}
