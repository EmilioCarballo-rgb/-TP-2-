package Models;
public class Persona  {

    private String nombre;
    private String apellido;
    private int edad;
    private int dni;

    public Persona(){


    }

    public Persona(String nombre, String apellido, int edad, int dni){

        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.dni = dni;

    }
    

    public void setNombre(String nombre){

        this.nombre = nombre;

    }

    public String getNombre(){

        return nombre;

    }

    public void setApellido(String apellido){

        this.apellido = apellido;
        
    }

    public String getApellido(){

        return apellido;

    }

    

    public int getEdad() {

        return edad;
    }


    public void setEdad(int edad) {

        this.edad = edad;
    }


    public int getDni() {

        return dni;
    }


    public void setDni(int dni) {

        this.dni = dni;
    }


     @Override
    public int hashCode() {
        return Integer.hashCode(dni); 
    }

    @Override
    public boolean equals(Object obj) {
        
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false; 

        Persona persona = (Persona) obj; 
        return dni == persona.dni; 
    }

    


}
