package Models;


public class Carrera {

    private String nombre;
    private String duracion;
    private ListaEnlazada estudiantes; 
    private ListaEnlazada materia;

    public Carrera() {
    
    }

    public Carrera(String nombre, String duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.estudiantes = new ListaEnlazada();
        this.materia = new ListaEnlazada();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        if (duracion != null && !duracion.isEmpty()) {
            this.duracion = duracion;
        } else {
            System.out.println("La duración no puede estar vacía.");
        }
    }
    
    public Estudiante getEstudiante(int indice) {
        int tamano = estudiantes.obtenerTamano(); 

        if (indice >= 0 && indice < tamano) {
            Object objEstudiante = estudiantes.obtenerEnPosicion(indice);
            return (Estudiante) objEstudiante; 
        } else {
            System.out.println("Índice fuera de rango para obtener estudiante.");
            return null;
        }
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.agragarAlInicio(estudiante); 
    }

    public Estudiante filtrarEstudiantePordni(int dni) {
        int tamano = estudiantes.obtenerTamano();

        for (int i = 0; i < tamano; i++) {
            Object objEstudiante = estudiantes.obtenerEnPosicion(i);
            Estudiante e = (Estudiante) objEstudiante; 

            if (e.getDni() == dni) {
                System.out.println(
                        "Estudiante encontrado: " + e.getNombre() + " " + e.getApellido());
                return e;
            }
        }
        return null; 
    }

    public int filtrarIndiceEstudiantePordni(int dni) {
        int tamano = estudiantes.obtenerTamano();

        for (int i = 0; i < tamano; i++) {
            Object objEstudiante = estudiantes.obtenerEnPosicion(i);
            Estudiante e = (Estudiante) objEstudiante; 
            if (e.getDni() == dni) {
                return i;
            }
        }
        return -1; 
    }

    public boolean validarEstudiantes() {
        return estudiantes.obtenerTamano() > 0;
    }

    public void eliminarEstudiante(int indice) {
        int tamano = estudiantes.obtenerTamano();
        
        if (indice < 0 || indice >= tamano) {
            System.out.println("No se puede eliminar el estudiante.");
            return;
        }

        estudiantes.eliminarEnPosicion(indice);
    }

    public Estudiante mostrarDatosEstudiante(int indice) {
        int tamano = estudiantes.obtenerTamano();
        
        if (indice >= 0 && indice < tamano) {
            Object objEstudiante = estudiantes.obtenerEnPosicion(indice);
            return (Estudiante) objEstudiante; 
        }
        
        System.out.println("Índice fuera de rango.");
        return null;
    }
    
    

    public void agregarMateria(Materia nuevaMateria) {
        materia.agragarAlInicio(nuevaMateria);
    }
    
    public Materia getMateria(int indice) {
        int tamano = materia.obtenerTamano();
        
        if (indice >= 0 && indice < tamano) {
            Object objMateria = materia.obtenerEnPosicion(indice);
            return (Materia) objMateria;
        }
        return null;
    }

    @Override
    public String toString() {
       return nombre;
    }

}
