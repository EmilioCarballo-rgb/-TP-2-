package Models;



public class Materia {

    private String nombre;
    private int creditos;
    private String codigo;
    private ListaEnlazada clasificacion; 
    private Profesor profesor;

    
    public Materia() {
    }

    public Materia(String nombre) {
        this.nombre = nombre;
        
        this.clasificacion = new ListaEnlazada(); 
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre de la materia no puede estar vacío.");
        }
    }


    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { 
        if (creditos > 0) this.creditos = creditos; 
        else System.out.println("Los créditos deben ser un número positivo.");
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.isEmpty()) this.codigo = codigo; 
        else System.out.println("El código de la materia no puede estar vacío.");
    }
    
    public Profesor getProfesor() { return profesor; }
    public void setProfesor(Profesor profesor) { this.profesor = profesor; }


    public ListaEnlazada getClasificacion() {
        return clasificacion;
    }

    
   
    public void agregarClasificacion(double nota) {
        if (nota > 0 && nota <= 10) {
            
            clasificacion.agragarAlInicio(clasificacion);
        } else {
            System.out.println("La nota debe estar entre 0 y 10.");
        }
    }

    public void mostrarClasificacion(){
        for(int i = 0; i < clasificacion.obtenerTamano(); i++ ){ 
            Object notaObj = clasificacion.obtenerEnPosicion(i);
            
            if (notaObj instanceof Double) {
                 double nota = (Double) notaObj; 
                 System.out.println("La clasificación " + (i+1) + " es: " + nota);
            }
        }
    }

    
    
    public double calcularPromedio() {
        int tamano = clasificacion.obtenerTamano();
        if (tamano == 0) {
            return 0.0; 
        }

        double suma = 0.0;
        for (int i = 0; i < tamano; i++) {
            Object notaObj = clasificacion.obtenerEnPosicion(i);
            
            if (notaObj instanceof Double) {
                suma += (Double) notaObj; 
            } else {
                System.err.println("Error de tipo en la lista de clasificación.");
            }
        }

        return suma / tamano;
    }


    public void eliminarClasificacion(int indice){
        if(indice < 0 || indice >= clasificacion.obtenerTamano()){ 
            System.out.println("Índice fuera de rango. No se puede eliminar la nota.");
            return;
        }
        
        clasificacion.eliminarEnPosicion(indice); 
    }
    
    public void modificarClasificacion(int indice, double nuevaNota){
        int tamano = clasificacion.obtenerTamano();
        
        if(indice >= 0 && indice < tamano){
            if(nuevaNota > 0 && nuevaNota <= 10){
                
                clasificacion.modificarEnPosicion(indice, nuevaNota);
                
            } else {
                System.out.println("La nota debe estar entre 0 y 10.");
            }
        } else {
            System.out.println("Índice fuera de rango para modificar la nota.");
        }
    }

    @Override
    public String toString() {
        return nombre;
    }
}