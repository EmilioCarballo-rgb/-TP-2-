package Models;



public class Estudiante extends Persona {

    private ListaEnlazada materia; 

    public Estudiante() {
    }

    public Estudiante(String nombre, String apellido, int edad, int dni) {
        super(nombre, apellido, edad, dni);
        this.materia = new ListaEnlazada(); 
    }

    
    public Materia getMateria(int indice) {
        int tamano = materia.obtenerTamano(); 

        if (indice >= 0 && indice < tamano) {
            Object objMateria = materia.obtenerEnPosicion(indice);
            return (Materia) objMateria; 
        } else {
            System.out.println("Índice fuera de rango para obtener materia.");
            return null;
        }
    }

    public void agregarMateria(Materia nueva) {
        if (nueva == null) {
            System.out.println("La materia no puede ser nula.");
            return;
        }

        materia.agragarAlInicio(nueva); 
    }

    public void mostrarMaterias() {
        int tamano = materia.obtenerTamano();
        
        System.out.println("Materias del alumno:");
        for (int i = 0; i < tamano; i++) {
            Object objMateria = materia.obtenerEnPosicion(i);
            Materia m = (Materia) objMateria; 
            
            System.out.println((i + 1) + ". " + m.getNombre());
        }
    }

    public boolean validarMateria() {
        return materia.obtenerTamano() > 0;
    }


    public void eliminarMateriaEstudiante(int indice) {
        int tamano = materia.obtenerTamano();
        
        if (indice < 0 || indice >= tamano) {
            System.out.println("Índice fuera de rango. No se puede eliminar la materia.");
            return;
        }

        materia.eliminarEnPosicion(indice);
        System.out.println("Materia en el índice " + indice + " eliminada.");
    }


    @Override
    public String toString() {
        return "-------DATOS DEL ESTUDIANTE-------" +
                "Nombre: " + getNombre() + "\n" +
                "Apellido: " + getApellido() + "\n" +
                "Edad: " + getEdad() + "\n" +
                "Dni: " + getDni();
    }
}