/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.ParseoStringALocalTimeException;
import Exceptions.HorarioAtencionException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 *
 * @author Alexander
 */
public class HorarioAtencion {
    private String desde;
    private String hasta;

    public HorarioAtencion(String desde, String hasta){
        this.setDesde(desde);
        this.setHasta(hasta);
    }
    public HorarioAtencion(LocalTime desde, LocalTime hasta){
        this(desde.toString(), hasta.toString());
    }
    public LocalTime getDesde() {
        return LocalTime.parse(desde);
    }

    public final void setDesde(String desde){
        if(HorarioAtencion.esFormatoValido(desde)){
            this.desde = desde;
        }
        else{
            throw new ParseoStringALocalTimeException(desde);
        }
    }

    public LocalTime getHasta() {
        return LocalTime.parse(this.hasta);
    }

    public void setHasta(String hasta) {
        if(HorarioAtencion.esFormatoValido(hasta)){
            this.hasta = hasta;
        }
        else{
            throw new ParseoStringALocalTimeException(hasta);
        }
    }
    
    
    public static boolean esFormatoValido(String formato){
        boolean sePuedeParsear = true;
        try {
            LocalTime.parse(formato);
        } catch (DateTimeParseException e) {
            sePuedeParsear = false;
        }
        return sePuedeParsear;
    }
    
    public static boolean existeErrorDeLogica(LocalTime desde, LocalTime hasta) {
        boolean existeError = false;
        if(desde.isAfter(hasta)){
            existeError = true;
        }
        return existeError;
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.getDesde()).append("-").append(this.getHasta());
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj)return true;
        if(!(obj instanceof HorarioAtencion)) return false;
        HorarioAtencion otro = (HorarioAtencion)obj;
        return this.toString().equals(otro.toString());
    }
}
