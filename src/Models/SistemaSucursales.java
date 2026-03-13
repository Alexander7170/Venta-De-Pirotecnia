/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Enums.ESolucionesAExcepciones;
import Exceptions.ParametroNuloException;
import java.util.ArrayList;
import java.util.List;




/**
 *
 * @author Alexander
 */
public class SistemaSucursales extends SistemaBase<Sucursal>{
    public SistemaSucursales() {
        super(Sucursal.class,"Datos_Sucursales", "Sucursal");
    }
    public List<HorarioAtencion> getHorariosDeAtencionDeTodasSucursales(){
        List<HorarioAtencion> listaHorarioAtencion = new ArrayList<>();
        for(Sucursal item: super.getDatosDelSistema()){
            agregarHorarioAtencion(item.getDs(), listaHorarioAtencion);
            agregarHorarioAtencion(item.getFs(), listaHorarioAtencion);
            agregarHorarioAtencion(item.getFeriados(), listaHorarioAtencion);
        }
        return listaHorarioAtencion;
    }
    
    private void agregarHorarioAtencion(HorarioAtencion horarioNuevo, List<HorarioAtencion> lista){
        if(lista.contains(horarioNuevo) == false){
            lista.add(horarioNuevo);
        }
    }
    public List<Sucursal> getSucursalesDeUna(Marca marca){
        if(marca == null){
            throw new ParametroNuloException("Marca");
        }
        List<Sucursal> filtroDeSucursales = new ArrayList<>();
        for(Sucursal itemSucursal: super.getDatosDelSistema()){
            if(itemSucursal.esIdMarcaIgualA(marca.getIdMarca())){
                filtroDeSucursales.add(itemSucursal);
            }
        }
        return filtroDeSucursales;
    }
    
    public void eliminarSucursalesDe(Marca marca){
        if(marca == null){
            throw new ParametroNuloException("sucursalesDeEsaMarca");
        }
        List<Sucursal> sucursalesAEliminar = this.getSucursalesDeUna(marca);
        for(Sucursal item: sucursalesAEliminar){
            super.eliminar(item);
        }
    }
    
}
