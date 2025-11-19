package Services;

import Models.*;
import java.util.Scanner;

public class CarreraServices {

    private Scanner sc = new Scanner(System.in);

    public void mostrarMenuCarreras(Universidad universidad) {

        boolean salir = false;

        do {

            System.out.println("\n===== MENÚ CARRERAS =====");
            System.out.println("1. Crear carrera");
            System.out.println("2. Ver datos de las carreras");
            System.out.println("3. Eliminar carrera");
            System.out.println("4. Editar carreras");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    crearCarrera(universidad);

                    break;
                case 2:
                    mostrarCarreras(universidad);
                    break;
                case 3:
                    eliminarCarreras(universidad);
                    break;
                case 4:
                    editarCarreras(universidad);
                    break;
                case 5:
                    salir = true;
                    break;

                default:
                    break;
            }

        } while (!salir);
    }

    private void crearCarrera(Universidad universidad) {

        System.out.print("Ingrese el nombre de la carrera: ");
        String nombreCarrera = sc.nextLine();
        if (nombreCarrera.trim().isEmpty()) {

            System.out.println("El nombre de la carrera no puede estar vacio..");
            sc.nextLine();
            return;
        }
        System.out.print("Ingrese la duración de la carrera: ");
        String duracionCarrera = sc.nextLine();
        if (duracionCarrera.trim().isEmpty()) {

            System.out.println("Por favor Recuerda elegir una duracion de la carrera..");
            sc.nextLine();

            return;
        }
        Carrera carrera = new Carrera(nombreCarrera, duracionCarrera);

        universidad.agregarCarrera(carrera);
        System.out.println("Carrera creada exitosamente.");
        sc.nextLine();

    }

    private void mostrarCarreras(Universidad universidad) {

        universidad.mostrarDatosCarreras();
        sc.nextLine();

    }

    private void eliminarCarreras(Universidad universidad) {

        if (!universidad.validarCarreras()) {

            System.out.println("No hay carreras en la universidad...");
            sc.nextLine();
            return;

        }
        universidad.mostrarNombreCarreras();
        System.out.print("Ingrese el número de la carrera que desea eliminar: ");
        int indiceEliminar = sc.nextInt();
        sc.nextLine();
        universidad.eliminarCarrera(indiceEliminar - 1);
        System.out.println("Carrera eliminada exitosamente.");
        sc.nextLine();
        return;

    }

    private void editarCarreras(Universidad universidad) {

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada...");
            sc.nextLine();
            return;
        }
        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera a editar...");

        int opcionEditar = sc.nextInt();
        sc.nextLine();

        System.out.println("Por favor escriba un nuevo nombre para la carrera: \n");
        String editarNombreCarrera = sc.nextLine();
        sc.nextLine();

        System.out.println("Por favor elija la nueva duracion de la carrera: \n");
        String editarDuracionCarrera = sc.nextLine();
        sc.nextLine();

        universidad.editarCarrera(opcionEditar - 1, editarNombreCarrera, editarDuracionCarrera);

    }

}
