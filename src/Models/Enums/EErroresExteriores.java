/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Models.Enums;

/**
 *
 * @author Alexander
 */
public enum EErroresExteriores {
    BUG("Ocurrio un error inesperado, por favor vuelva a intentarlo mas tarde", "Accion que no se pudo ejecutar: "),
    CAMPO_INCOMPLETO("Error debido a que a dejado un campo vacio. Llenelo y vuelva a proseguir", "Campo incompleto: "),
    NO_SELECCIONO_ITEM("Error debido a que no se puede completar la accion porque no hay un modelo que manipular. Seleccione un modelo y vuelva a intentarlo", "No selecciono una/un: "),
    CAMPO_CON_CARACTERES("Error debido a que un campo numerico tiene caracteres. Modifique el campo y vuelva a intentarlo", "Campo con caracteres: "),
    NUMERO_NEGATIVO("Error debido a que en un campo puso un numero negativo. Modifique el campo y vuelva a proseguir", "Campo con numero negativo: "),
    ITEM_REPETIDO("Error debido a que el item que desea añadir ya existe en sistema. Vuelva a intentarlo y asegurece de que ese item no exista.", "Datos Item Existente: ");
    public String contexto;
    public String headerText;
    
    private EErroresExteriores(String contexto, String headerText){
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
