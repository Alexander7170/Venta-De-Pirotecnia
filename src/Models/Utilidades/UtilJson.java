/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models.Utilidades;

import Models.Interfaces.SerializableJson;
import Persistencia.AdaptadorJson;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Alexander
 */

public abstract class UtilJson {
    
    public static <T extends SerializableJson> void serializarLista(List<T> lista, Class<T> clase, Writer w){
        Type tipoLista = UtilJson.getTipoLista(clase);
        Gson gson = UtilJson.getGson(clase);
        gson.toJson(lista, tipoLista, w);
    }
    
    public static <T extends SerializableJson> void serializarMap(Map<String, T> mapa, Class<T> clase, Writer w){
        Type tipoMapa = UtilJson.getTipoMapa(clase);
        Gson gson = UtilJson.getGson(clase);
        gson.toJson(mapa, tipoMapa, w);
    }
    
    public static <T extends SerializableJson> Map<String,T> deserealizarMapa(Reader r, Class<T> clase){
        Gson gson = UtilJson.getGson(clase);
        Type tipoMapa = UtilJson.getTipoMapa(clase);
        return gson.fromJson(r, tipoMapa);
    }
    
    public static <T extends SerializableJson> List<T> deserializarLista(Reader r, Class<T> clase){
        Gson gson = UtilJson.getGson(clase);
        Type tipoLista = UtilJson.getTipoLista(clase);
        return gson.fromJson(r, tipoLista);
    }
    
    private static <T> Type getTipoLista(Class<T> clase){
        /*
        Metodo que devuelve un tipo de dato mas especifico, dando mas inforacion al Gson sobre la estructura
        Ej: Gson no sabe como serializar el Type Map, o un Type lista, 
        Gson solo veria esto List<?> o Map<?,?> no sabria, entonces con el TypeToken, le digo a Gson como
        esta estructrurada el diccionario o la lista, 
        */
        return TypeToken.getParameterized(List.class, clase).getType();
    }
    
    private static <T> Type getTipoMapa(Class<T> claseAbstracta){
        /*
        Metodo que devuelve un tipo de dato mas especifico, dando mas inforacion al Gson sobre la estructura
        Ej: Gson no sabe como serializar el Type Map, o un Type lista, 
        Gson solo veria esto List<?> o Map<?,?> no sabria, entonces con el TypeToken, le digo a Gson como
        esta estructrurada el diccionario o la lista, 
        */
        return TypeToken.getParameterized(Map.class, String.class, claseAbstracta).getType();
    }
    
    private static <T extends SerializableJson> Gson getGson(Class<T> claseAbstracta){
        /*
        Metodo que crea un GsonBuilder pero que este se le asigna un adaptador,
        el cual posee dos metodos especificos sobre como leer y escribir un objeto que pertenece a la clase del parametro.
        */
        return new GsonBuilder().registerTypeAdapter(claseAbstracta, new AdaptadorJson<T>()).setPrettyPrinting().create();
    }
}

