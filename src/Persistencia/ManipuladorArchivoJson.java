/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Models.Interfaces.SerializableJson;
import Models.Utilidades.UtilJson;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Alexander
 */
public class ManipuladorArchivoJson <T extends  SerializableJson>{
    private final Class<T> clase;
    private final File file;
    
    public ManipuladorArchivoJson(Class <T> clase, String file){
        this.clase = clase;
        this.file = new File(file);
    }
    
    public void guardarJson(List<T> lista){
        try (Writer w = new FileWriter(file)){
            UtilJson.serializarLista(lista,clase, w);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    public void guardarJson(Map<String, T> mapa){
        try (Writer w = new FileWriter(file)){
            UtilJson.serializarMap(mapa, clase, w);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public List<T> cargarJson(){
        List<T> datosArchivo = null;
        try (Reader reader = new FileReader(file)){
            datosArchivo = UtilJson.deserializarLista(reader, clase);
        } catch (IOException e){ 
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return datosArchivo;
    }

    public Map<String, T> cargarMapaJson(){
        Map<String, T> datosArchivo = null;
        try (Reader r = new FileReader(file)){
            datosArchivo = UtilJson.deserealizarMapa(r, clase);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return datosArchivo;
    }
    public File getFile(){
        return this.file;
    }
    
    public boolean estaVacioArchivo(){
        return this.getFile().length() == 0;
    }
}
