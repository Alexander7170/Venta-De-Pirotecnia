/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alexander
 */
public class Historial<E> {
    private List<E> historial;

    public Historial(){
        this.historial = new ArrayList<>();
    }
    
    public void agregaAlHistorial(E objeto){
        if(historial.contains(objeto)){
            while(historial.size() > historial.indexOf(objeto)+1){
                historial.removeLast();
            }
        }
        else{
            historial.add(objeto);
        }
    }
    public E AnteriorObjeto(){
        E objectoPasado = null;
        if(historial.size()- 1 >= 1){
            objectoPasado = historial.get(historial.size()- 2);
        }
        return objectoPasado;
    }
    public List<E> getHistorial() {
        return historial;
    }

    
  
}
