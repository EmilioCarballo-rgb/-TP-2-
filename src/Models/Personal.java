package Models;

public class Personal extends Persona {

    String departamento;
    String puesto;
    String fechaDeIngreso;

    public Personal() {

    }

    public Personal(String nombre, String apellido, int edad, int dni) {

        super(nombre, apellido, edad, dni);
        this.puesto = puesto;
        this.departamento = departamento;
        this.fechaDeIngreso = fechaDeIngreso;

    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getFechaDeIngreso() {
        return fechaDeIngreso;
    }

    public void setFechaDeIngreso(String fechaDeIngreso) {
        this.fechaDeIngreso = fechaDeIngreso;
    }

    @Override
    public String toString() {
        return getNombre() + " " + getApellido() + " " + puesto;
    }

    

}
