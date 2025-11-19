package Models;

public class ListaEnlazada {

    private Nodo cabeza;
    private int tamano;

    public ListaEnlazada(){

        this.cabeza = null;
        this.tamano = 0;
    }

    public void agragarAlInicio(Object dato){

        Nodo nuevoNodo = new Nodo(dato);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo; 
        }
        tamano++;
    }

    public Object eliminarAlInicio() {
        if (cabeza == null) {
            return null; 
        }
        Object datoEliminado = cabeza.dato;
        cabeza = cabeza.siguiente; 
        tamano--;
        return datoEliminado;
    }

    public void imprimirLista() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print("[" + actual.dato + "] -> ");
            actual = actual.siguiente;
        }
        System.out.println("Nulo");
    }

    public int obtenerTamano() {
        return tamano;
    }

    public void modificarEnPosicion(int indice, Object nuevoDato) {
    if (indice < 0 || indice >= tamano) {
        return;
    }

    Nodo actual = cabeza;
    int contador = 0;

    while (contador < indice) {
        actual = actual.siguiente;
        contador++;
    }
    
    actual.dato = nuevoDato;
}


public Object eliminarEnPosicion(int indice) {
    
    if (indice < 0 || indice >= tamano) {
        System.out.println("Error: Índice " + indice + " fuera de rango.");
        return null;
    }

    if (indice == 0) {
        Object datoEliminado = cabeza.dato;
        cabeza = cabeza.siguiente; 
        tamano--;
        return datoEliminado;
    }

    
    Nodo nodoAnterior = null;
    Nodo actual = cabeza;
    int contador = 0;

    while (contador < indice) {
        nodoAnterior = actual;
        actual = actual.siguiente;
        contador++;
    }

    
    
    Object datoEliminado = actual.dato; 
   
    nodoAnterior.siguiente = actual.siguiente;

    tamano--;
    return datoEliminado; 
}


public Object obtenerEnPosicion(int indice) {
    
    if (indice < 0 || indice >= tamano) {
        System.out.println("Error: Índice " + indice + " fuera de rango.");
        return null;
    }

    Nodo actual = cabeza;
    int contador = 0;

    while (contador < indice) {
        actual = actual.siguiente; 
        contador++;
    }

    
    return actual.dato; 
}

}
