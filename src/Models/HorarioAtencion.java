/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Exceptions.FormatoHorarioInvalidoException;
import Exceptions.LogicaHorarioAtencionInvalida;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 *
 * @author Alexander
 */
public class HorarioAtencion {
    private String desde;
    private String hasta;

    public HorarioAtencion(String desde, String hasta) throws FormatoHorarioInvalidoException{
        this.setDesde(desde);
        this.setHasta(hasta);
    }
    public String getDesde() {
        return desde;
    }

    public final void setDesde(String desde) throws FormatoHorarioInvalidoException{
        try{
            LocalTime.parse(desde);
            this.desde = desde;
        } catch (DateTimeParseException e) {
            throw new FormatoHorarioInvalidoException();
        }
    }

    public String getHasta() {
        return hasta;
    }

    public final void setHasta(String hasta) throws FormatoHorarioInvalidoException{
        try {
            LocalTime.parse(hasta);
            this.hasta = hasta;
        } catch (DateTimeParseException e) {
            throw new FormatoHorarioInvalidoException();
        }
    }
    
    public void verificarErrorLogica() throws LogicaHorarioAtencionInvalida{
        LocalTime desde = LocalTime.parse(this.getDesde());
        LocalTime hasta = LocalTime.parse(this.getHasta());
        if(desde.isAfter(hasta)){
            throw new LogicaHorarioAtencionInvalida(this.getDesde(), this.getHasta());
        }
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
