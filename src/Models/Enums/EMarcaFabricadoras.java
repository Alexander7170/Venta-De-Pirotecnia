/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Models.Enums;

import java.util.FormatFlagsConversionMismatchException;

/**
 *
 * @author Alexander
 */
public enum EMarcaFabricadoras {
    JUPITER("Jupiter"),
    CIENFUEGOS("Cienfuegos"),
    PUNTO_AUSTRAL("Punto Austral"),
    CELEBRATION("Celebration"),
    FUEGOLANDIA("Fuegolandia");
    private String nombreMarcaFabricadora;
    
    private EMarcaFabricadoras(String nombreMarcaFabricadora){
        this.nombreMarcaFabricadora = nombreMarcaFabricadora;
    }
    
    public String getNombreMarcaFabricadora(){
        return this.nombreMarcaFabricadora;
    }
}
