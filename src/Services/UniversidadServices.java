package Services;

import Models.*;
import java.util.Scanner;


public class UniversidadServices {

    private final CarreraServices carreraServices;
    private final EstudiantesServices estudiantesServices;
    private final Universidad universidad;
    private Scanner scanner = new Scanner(System.in);

    
    public  UniversidadServices(Universidad universidad){

        this.estudiantesServices = new EstudiantesServices();
        this.carreraServices = new CarreraServices();
        this.universidad = universidad;

    }

    public void mostrarMenuPrincipal() {
        boolean salir = false;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Gestionar Carreras");
            System.out.println("2. Gestionar Estudiantes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    carreraServices.mostrarMenuCarreras(universidad);
                    break;
                case 2:
                    estudiantesServices.mostrarMenuEstudiantes(universidad);
                    break;
                
                case 4:
                    salir = true;
                    System.out.println("👋 Saliendo del sistema...");
                    break;
                
                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (!salir);
    }

}
