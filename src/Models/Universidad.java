package Models;



public class Universidad {

    private String nombre;
    private String direccion;
    private ListaEnlazada carreras; 

    public Universidad() {
       
    }

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
      
        this.carreras = new ListaEnlazada();
    }

 
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre de la universidad no puede estar vacío.");
        }
    }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.isEmpty()) {
            this.direccion = direccion;
        } else {
            System.out.println("La dirección no puede estar vacía.");
        }
    }

    public Carrera getCarrera(int indice) {
        int tamano = carreras.obtenerTamano(); 

        if (indice >= 0 && indice < tamano) {
            Object objCarrera = carreras.obtenerEnPosicion(indice);
            return (Carrera) objCarrera; 
        } else {
            System.out.println("Índice fuera de rango para obtener carrera.");
            return null;
        }
    }

    public void agregarCarrera(Carrera carrera) {
        carreras.agragarAlInicio(carrera); 
    }

    public boolean validarCarreras() {
        return carreras.obtenerTamano() > 0;
    }

    public void mostrarNombreCarreras() {
        int tamano = carreras.obtenerTamano();
        if (tamano == 0) {
            System.out.println("No hay carreras disponibles en la universidad.");
            return;
        }
        
        System.out.println("Carreras disponibles en la universidad:");

        for (int i = 0; i < tamano; i++) {
            Object objCarrera = carreras.obtenerEnPosicion(i);
            Carrera c = (Carrera) objCarrera; 
            System.out.println((i + 1) + ". " + c.getNombre());
        }
    }

    public void mostrarDatosCarreras() {
        int tamano = carreras.obtenerTamano();
        
        if (tamano == 0) {
            System.out.println("No hay carreras registradas en la universidad.");
            return;
        }

        System.out.println("Datos de las carreras en la universidad:");

        for (int i = 0; i < tamano; i++) {
            Object objCarrera = carreras.obtenerEnPosicion(i);
            Carrera c = (Carrera) objCarrera;
            
            System.out.println("Carrera " + (i + 1) + ":");
            System.out.println("Nombre: " + c.getNombre());
            System.out.println("Duración: " + c.getDuracion()); 
            System.out.println("---------------------------");
        }
    }

    public void eliminarCarrera(int indice) {
        
        if (indice < 0 || indice >= carreras.obtenerTamano()) {
            System.out.println("Índice fuera de rango. No se puede eliminar la carrera.");
            return;
        }
        
        carreras.eliminarEnPosicion(indice);
    }

    public void editarCarrera(int indice, String nuevoNombre, String nuevaDuracion) {
        int tamano = carreras.obtenerTamano();
        
        if (indice < 0 || indice >= tamano) {
            System.out.println("Índice fuera de rango. No se puede editar la carrera.");
            return;
        }

        Carrera editarCarrera = (Carrera) carreras.obtenerEnPosicion(indice);

        editarCarrera.setNombre(nuevoNombre);
        editarCarrera.setDuracion(nuevaDuracion);
        
        System.out.println("Carrera en índice " + indice + " editada exitosamente.");
    }

    @Override
    public String toString() {
        return nombre;
    }
}