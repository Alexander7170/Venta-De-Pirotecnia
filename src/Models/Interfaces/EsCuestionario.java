/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Models.Interfaces;

import java.util.List;
import java.util.Map;
import javafx.scene.control.Control;

/**
 *
 * @author Alexander
 */
public interface EsCuestionario {
    Map<String, String> getValoresDeCuestionario(List<Control> listaDeControladores);
}
