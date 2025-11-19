package Models;
import java.util.ArrayList;

public class Profesor extends Persona {

    private String especialidad;
    private String añosDeExperiencia;
    private ArrayList<Materia> materia;

    public Profesor() {

    }

    public Profesor(String nombre, String apellido, int edad, int dni, String especialidad, String añosDeExperiencia,
            String materiasAsignadas) {

        super(nombre, apellido, edad, dni);
        this.añosDeExperiencia = añosDeExperiencia;
        this.especialidad = especialidad;
        this.materia = new ArrayList<>();

    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getAñosDeExperiencia() {
        return añosDeExperiencia;
    }

    public void setAñosDeExperiencia(String añosDeExperiencia) {
        this.añosDeExperiencia = añosDeExperiencia;
    }

    public void agregarMateria(Materia materia) {

        this.materia.add(materia);
        
    }

   
   

    @Override
    public String toString() {

        return getNombre() + " " + getApellido();
    }

    

}
