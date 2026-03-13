/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

/**
 *
 * @author Alexander
 */
public enum ErroresPosiblesPorUsuario {
    CAMPO_INCOMPLETO("Error debido a que a dejado un campo vacio. Llenelo y vuelva a proseguir", "Campo incompleto: "),
    NO_SELECCIONO_ITEM("Error debido a que no se puede completar la accion porque no hay un modelo que manipular. Seleccione un modelo y vuelva a intentarlo", "No selecciono una/un: "),
    CAMPO_CON_CARACTERES("Error debido a que un campo numerico tiene caracteres. Modifique el campo y vuelva a intentarlo", "Campo con caracteres: "),
    NUMERO_NEGATIVO("Error debido a que en un campo puso un numero negativo. Modifique el campo y vuelva a proseguir", "Campo con numero negativo: "),
    LOGICA_HORARIO_ATENCION("No es posible ese horario de atencion, hay un error logico, porfavor arreglalo", "Campos con horario mal: "),
    PARSEO_A_HORARIO("no se puedo poner bien el codigo del horario, esta en mal formato", "Campo con mal formato: "),
    ITEM_REPETIDO("No se puede proseguir porque ya existe ese item en el sistema ", "Item repetido: ");
   
    public String contexto;
    public String headerText;
    
    private ErroresPosiblesPorUsuario(String contexto, String headerText){
        this.contexto = contexto;
        this.headerText = headerText;
    }
    
    public String getContexto(){
        return this.contexto;
    }
    
    public String getHeaderText(){
        return this.headerText;
    }
    
}
