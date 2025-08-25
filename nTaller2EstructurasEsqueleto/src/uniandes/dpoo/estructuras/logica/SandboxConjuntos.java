package uniandes.dpoo.estructuras.logica;

import java.util.Collection;
import java.util.*;

import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre conjuntos implementados usando un árbol (TreeSet).
 *
 * Todos los métodos deben operar sobre el atributo arbolCadenas que se declara como un NavigableSet.
 * 
 * El objetivo de usar el tipo NavigableSet es que sólo puedan usarse métodos de esa interfaz y no métodos adicionales provistos por la implementación concreta (TreeSet).
 * 
 * A diferencia de un Set, en un NavigableSet existe una noción de orden que en este caso corresponde al órden lexicográfico.
 * 
 * No pueden agregarse nuevos atributos.
 */
public class SandboxConjuntos
{
    /**
     * Un conjunto (set) de cadenas para realizar varias de las siguientes operaciones.
     * 
     * Por defecto, los elementos del conjunto están ordenados lexicográficamente.
     */
    private NavigableSet<String> arbolCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxConjuntos( )
    {
        arbolCadenas = new TreeSet<String>( );
    }

    /**
     * Retorna una lista con las cadenas del conjunto ordenadas lexicográficamente
     * @return Una lista con las cadenas ordenadas
     */
    public List<String> getCadenasComoLista( )
    {
    	
    	
    	List<String> lista = new ArrayList<String>();
    	if (this.arbolCadenas.size() == 0) {
    		return lista;
    	}
    	
    	Iterator<String> iterator = this.arbolCadenas.iterator();
    	while (iterator.hasNext()){
    		String siguiente = iterator.next();
    		lista.add(siguiente);
    				
    	}
    	
        return lista;
    }

    /**
     * Retorna una lista con las cadenas del conjunto, ordenadas lexicográficamente de mayor a menor.
     * @return Una lista con las cadenas ordenadas de mayor a menor
     */
    public List<String> getCadenasComoListaInvertida( )
    {
    	List<String> lista = new ArrayList<String>();
    	if (this.arbolCadenas == null || this.arbolCadenas.isEmpty()) {
    		return lista;
    	}
    	lista.addAll(this.arbolCadenas.reversed());
    

    	return lista;
    }

    /**
     * Retorna la cadena que sea lexicográficamente menor en el conjunto de cadenas.
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return La primera cadena del conjunto, o null si está vacío.
     */
    public String getPrimera( )
    {
    	if (this.arbolCadenas == null || this.arbolCadenas.isEmpty()) {
            return null;
        }

        List<String> lista = getCadenasComoLista();
        return lista.get(0);
    }

    /**
     * Retorna la cadena que sea lexicográficamente mayor en el conjunto de cadenas
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return La última cadena del conjunto, o null si está vacío.
     */
    public String getUltima( )
    {
    	if (this.arbolCadenas == null || this.arbolCadenas.isEmpty()) {
            return null;
        }

        List<String> lista = getCadenasComoLista();
        return lista.get(lista.size()-1);
    }

    /**
     * Retorna una colección con las cadenas que hacen parte del conjunto de cadenas y son mayores o iguales a la cadena que se recibe por parámetro
     * @param cadena
     * @return Una colección de cadenas mayores a la cadena dada. Si la cadena hace parte del conjunto, debe hacer parte de la colección retornada.
     */
    public Collection<String> getSiguientes( String cadena )
    {
    	
    	Collection<String> coleccion = new ArrayList<String>();
    	

    	Iterator<String> iterator = this.arbolCadenas.iterator();
    	
    	while (iterator.hasNext()){
    		String siguiente = iterator.next();
    		if (siguiente.compareTo(cadena) >= 0) {
    			coleccion.add(siguiente);
    		}

    	}
    	
        return coleccion;
    }

    /**
     * Retorna la cantidad de valores en el conjunto de cadenas
     * @return
     */
    public int getCantidadCadenas( )
    {
    	Iterator<String> iterator = this.arbolCadenas.iterator();
    	int count = 0;
    	while (iterator.hasNext()){
    		iterator.next();
    		count++;
    	}
        return count;
    }

    /**
     * Agrega un nuevo valor al conjunto de cadenas.
     * 
     * Este método podría o no aumentar el tamaño del conjunto, dependiendo de si el número está repetido o no.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena )
    {
    	if (this.arbolCadenas.contains(cadena)) {
    		return;
    	}
    	
    	this.arbolCadenas.add(cadena);
    		
    		
    }

    /**
     * Elimina una cadena del conjunto de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
    	if (!(this.arbolCadenas.contains(cadena))) {
    		return;
    	}
    	this.arbolCadenas.remove(cadena);
    }

    /**
     * Elimina una cadena del conjunto de cadenas, independientemente de las mayúsculas o minúsculas
     * @param cadena La cadena que se va eliminar, sin tener en cuenta las mayúsculas o minúsculas
     */
    public void eliminarCadenaSinMayusculasOMinusculas( String cadena )
    {
    	if (cadena == null || this.arbolCadenas.isEmpty()) {
    		return;
    	}

        Iterator<String> it = this.arbolCadenas.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equalsIgnoreCase(cadena)) {
                it.remove();   
                break;         
            }
        }
    }

    /**
     * Elimina la primera cadena del conjunto
     */
    public void eliminarPrimera( )
    {
    	this.arbolCadenas.removeFirst();

    }

    /**
     * Reinicia el conjunto de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarConjuntoCadenas( List<Object> objetos )
    {
    	this.arbolCadenas.clear();
    	
    	for (Object obj:objetos) {
    		this.arbolCadenas.add(obj.toString());
    	}
    	

    }

    /**
     * Modifica el conjunto de cadenas para que todas las cadenas estén en mayúsculas.
     * 
     * Note que esta operación podría modificar el órden de los elementos dentro del conjunto.
     */
    public void volverMayusculas( )
    {
    	if (this.arbolCadenas == null || this.arbolCadenas.isEmpty()) {
    		return;
    	}

        TreeSet<String> mayus = new TreeSet<String>();
        for (String s : this.arbolCadenas) {
            mayus.add(s.toUpperCase());
        }
        this.arbolCadenas = mayus; 
    }

    /**
     * Construye un árbol de cadenas donde todas las cadenas están organizadas de MAYOR a MENOR.
     */
    public TreeSet<String> invertirCadenas( )
    {
    	
    	TreeSet<String> nuevo = new TreeSet<String>(this.arbolCadenas.reversed());
    	
        return nuevo;
    }

    /**
     * Verifica si todos los elementos en el arreglo de cadenas del parámetro hacen parte del conjunto de cadenas
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si todos los elementos del arreglo están dentro del conjunto
     */
    public boolean compararElementos( String[] otroArreglo )
    {
    	for (String elm:otroArreglo) {
    		if (!(this.arbolCadenas.contains(elm))) {
    			return false;
    		}
    	}
        return true;
    }

}
