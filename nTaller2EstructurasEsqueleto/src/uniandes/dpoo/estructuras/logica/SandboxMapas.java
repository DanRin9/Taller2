package uniandes.dpoo.estructuras.logica;
import java.util.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre mapas.
 *
 * Todos los métodos deben operar sobre el atributo mapaCadenas que se declara como un Map.
 * 
 * En este mapa, las llaves serán cadenas y los valores serán también cadenas. La relación entre los dos será que cada llave será igual a la cadena del valor, pero invertida.
 * 
 * El objetivo de usar el tipo Map es que sólo puedan usarse métodos de esa interfaz y no métodos adicionales provistos por la implementación concreta (HashMap).
 * 
 * No pueden agregarse nuevos atributos.
 */
public class SandboxMapas
{
    /**
     * Un mapa de cadenas para realizar varias de las siguientes operaciones.
     * 
     * Las llaves del mapa son cadenas, así como los valores.
     * 
     * Las llaves corresponden a invertir la cadena que aparece asociada a cada llave.
     */
    private Map<String, String> mapaCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxMapas( )
    {
        mapaCadenas = new HashMap<String, String>( );
    }

    /**
     * Retorna una lista con las cadenas del mapa (los valores) ordenadas lexicográficamente
     * @return Una lista ordenada con las cadenas que conforman los valores del mapa
     */
    public List<String> getValoresComoLista( )
    {
    	List<String> valores = new ArrayList<String>(this.mapaCadenas.values());
    	
    	Collections.sort(valores);
        return valores;
    }

    /**
     * Retorna una lista con las llaves del mapa ordenadas lexicográficamente de mayor a menor
     * @return Una lista ordenada con las cadenas que conforman las llaves del mapa
     */
    public List<String> getLlavesComoListaInvertida( )
    {
    	if (this.mapaCadenas.isEmpty()) {
    		return new ArrayList<>();
    	}
    	List<String> llaves = new ArrayList<String>(this.mapaCadenas.keySet());
    	
    	llaves.sort(Collections.reverseOrder());
        return llaves;
     
    }

    /**
     * Retorna la cadena que sea lexicográficamente menor dentro de las llaves del mapa .
     * 
     * Si el mapa está vacío, debe retornar null.
     * @return
     */
    public String getPrimera( )
    {
    	if (this.mapaCadenas.isEmpty()) {
    		return null;
    	}
    	List<String> valores = getLlavesComoListaInvertida();
    	Collections.sort(valores);
        return valores.get(0);
    }

    /**
     * Retorna la cadena que sea lexicográficamente mayor dentro de los valores del mapa
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return
     */
    public String getUltima( )
    {
    	if (this.mapaCadenas.isEmpty()) {
    		return null;
    	}
    	List<String> valores = getValoresComoLista();
    	
        return valores.get(valores.size()-1);
    }

    /**
     * Retorna una colección con las llaves del mapa, convertidas a mayúsculas.
     * 
     * El orden de las llaves retornadas no importa.
     * @return Una lista de cadenas donde todas las cadenas están en mayúsculas
     */
    public Collection<String> getLlaves( )
    {
    	Collection<String> coleccion = new TreeSet<String>();
    	Iterator<String> iterator = this.mapaCadenas.keySet().iterator();
    	while (iterator.hasNext()) {
    		String next = iterator.next();
    		coleccion.add(next.toUpperCase());
    	}
        return coleccion;
    }

    /**
     * Retorna la cantidad de *valores* diferentes en el mapa
     * @return
     */
    public int getCantidadCadenasDiferentes( )
    {
    	if (this.mapaCadenas == null) {
    		return 0;
    	}
        Set<String> vistos = new HashSet<String>();
        for (String v : this.mapaCadenas.values()) {
        	vistos.add(v);
        }
        return vistos.size();
    }

    /**
     * Agrega un nuevo valor al mapa de cadenas: el valor será el recibido por parámetro, y la llave será la cadena invertida
     * 
     * Este método podría o no aumentar el tamaño del mapa, dependiendo de si ya existía la cadena en el mapa
     * 
     * @param cadena La cadena que se va a agregar al mapa
     */
    public void agregarCadena( String cadena )
    {
    	String llave = "";
    	for (int i = cadena.length()-1; i>=0;i--) {
    		llave += cadena.charAt(i);
    		
    	}
    	this.mapaCadenas.put(llave, cadena);
    	

    }

    /**
     * Elimina una cadena del mapa, dada la llave
     * @param cadena La llave para identificar el valor que se debe eliminar
     */
    public void eliminarCadenaConLLave( String llave )
    {
    	this.mapaCadenas.remove(llave, this.mapaCadenas.get(llave));

    }

    /**
     * Elimina una cadena del mapa, dado el valor
     * @param cadena El valor que se debe eliminar
     */
    public void eliminarCadenaConValor( String valor )
    {
    	Iterator<String> it = this.mapaCadenas.values().iterator();
    	while (it.hasNext()) {
    		String next = it.next();
    		if (next.equals(valor)) {
    			it.remove();
    			break;
    		}
    	}
    }

    /**
     * Reinicia el mapa de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarMapaCadenas( List<Object> objetos )
    {
    	this.mapaCadenas.clear(); 
        
        for (Object obj : objetos) {
            String valor = obj.toString(); 
            String llave = "";
        	for (int i = valor.length()-1; i>=0;i--) {
        		llave += valor.charAt(i);
        	}
            this.mapaCadenas.put(llave, valor);
        }

    }

    /**
     * Modifica el mapa de cadenas reemplazando las llaves para que ahora todas estén en mayúsculas pero sigan conservando las mismas cadenas asociadas.
     */
    public void volverMayusculas( )
    {
    	Map<String, String> nuevo = new HashMap<String,String>();

        for (Map.Entry<String, String> entry : this.mapaCadenas.entrySet()) {
            String llaveMayus = entry.getKey().toUpperCase();
            nuevo.put(llaveMayus, entry.getValue());
        }

        this.mapaCadenas = nuevo;

    }

    /**
     * Verifica si todos los elementos en el arreglo de cadenas del parámetro hacen parte del mapa de cadenas (de los valores)
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si todos los elementos del arreglo están dentro de los valores del mapa
     */
    public boolean compararValores( String[] otroArreglo )
    {
    	Set<String> valores = new HashSet<>(this.mapaCadenas.values());
        for (String elm : otroArreglo) {
            if (!valores.contains(elm)) {
                return false;
            }
        }
        return true;
    }

}
