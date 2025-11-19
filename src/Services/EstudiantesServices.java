package Services;

import Models.*;

import java.util.Scanner;

public class EstudiantesServices {

    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenuEstudiantes(Universidad universidad) {

        boolean salir = false;
        do {
            System.out.println("===== MENÚ ESTUDIANTES =====");
            System.out.println("1. Gestión básica de estudiantes");
            System.out.println("2. Gestión de materias");
            System.out.println("3. Gestión de notas");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    mostrarsSubMenuEstudiantes(universidad);
                    break;
                case 2:
                    mostrarSubMenuMaterias(universidad);
                    break;
                case 3:
                    mostrarSubMenuCalificaciones(universidad);
                    break;
                case 4:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (!salir);
    }

    public void mostrarsSubMenuEstudiantes(Universidad universidad) {
        boolean salir = false;

        do {
            System.out.println("\n===== SUBMENÚ ESTUDIANTES =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Editar estudiante");
            System.out.println("3. Eliminar estudiante");
            System.out.println("4. Mostrar datos de los estudiantes");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregarEstudiante(universidad);

                    break;
                case 2:
                    editarEstudiantes(universidad);
                    break;
                case 3:
                    eliminarEstudiante(universidad);
                    break;
                case 4:
                    mostrarDatosEstudiantes(universidad);
                    break;
                case 5:
                    salir = true;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (!salir);
    }

    public void mostrarSubMenuMaterias(Universidad universidad) {

        boolean salir = false;

        do {
            System.out.println("\n===== SUBMENÚ DE MATERIAS =====");
            System.out.println("1. Cargar materias a un estudiante");
            System.out.println("2. Modificar nombre de materia");
            System.out.println("3. Eliminar materia");
            System.out.println("4. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    cargarMateriasEstudiante(universidad);
                    break;
                case 2:
                    modificarNombreMateria(universidad);
                    break;
                case 3:
                    eliminarMateria(universidad);
                    break;
                case 4:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (!salir);
    }

    public void mostrarSubMenuCalificaciones(Universidad universidad) {

        boolean salir = false;

        do {
            System.out.println("\n===== SUBMENÚ DE NOTAS =====");
            System.out.println("1. Cargar notas");
            System.out.println("2. Modificar notas");
            System.out.println("3. Eliminar notas");
            System.out.println("4. Ver notas");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    cargarNotas(universidad);
                    break;
                case 2:
                    modificarNotas(universidad);
                    break;
                case 3:
                    eliminarNotas(universidad);
                    break;
                case 4:
                    verNotas(universidad);
                    break;
                case 5:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (!salir);
    }

    private void agregarEstudiante(Universidad universidad) {
        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        System.out.println("===== Menú de Estudiantes =====");

        universidad.mostrarNombreCarreras();

        System.out.println(
                "Por favor, elija una de las carreras donde desea agrega un estudiante:");
        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombreEstudiante = scanner.nextLine();
        System.out.print("Ingrese el apellido del estudiante: ");
        String apellidoEstudiante = scanner.nextLine();
        System.out.print("Ingrese la edad del estudiante: ");
        int edadEstudiante = scanner.nextInt();
        System.out.print("Ingrese el dni del estudiante: ");
        int dniEstudiante = scanner.nextInt();

        Estudiante estudiante = new Estudiante(nombreEstudiante, apellidoEstudiante,
                edadEstudiante, dniEstudiante);

        carreraSeleccionada.agregarEstudiante(estudiante);

        System.out.println("Estudiante agregado exitosamente.");
        scanner.nextLine();

    }

    private void editarEstudiantes(Universidad universidad) {

        int opcionEstudiante;
        boolean salirMenuEditarAlumnos = true;
        Estudiante estudianteEncontrado;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();

        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }

        System.out.println(
                "Por favor ingrese el dni del estudiante que desea modificar:");
        int dniBuscado4 = scanner.nextInt();
        scanner.nextLine();
        estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado4);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        do {
            System.out.println("===== Sección de Modificacion Alumnos =====");
            System.out.println("1. Modificar Nombre. ");
            System.out.println("2. Modificar Apellido. ");
            System.out.println("3. Modificar Edad. ");
            System.out.println("4. Modificar Dni. ");
            System.out.println("5. Volver atras...");
            System.out.println("Elija la opcion a modificar: ");
            int opcion2 = scanner.nextInt();
            scanner.nextLine();

            switch (opcion2) {
                case 1:
                    System.out.println("Ingrese el nuevo nombre del estudiante: ");
                    String nombreEstudianteModificar = scanner.nextLine();
                    scanner.nextLine();
                    estudianteEncontrado.setNombre(nombreEstudianteModificar);
                    break;
                case 2:
                    System.out.println("Ingrese el nuevo nombre del estudiante: ");
                    String apellidoEstudianteModificar = scanner.nextLine();
                    scanner.nextLine();
                    estudianteEncontrado.setApellido(apellidoEstudianteModificar);
                    break;
                case 3:
                    System.out.println("Ingrese el nuevo nombre del estudiante: ");
                    int edadEstudianteModificar = scanner.nextInt();
                    scanner.nextLine();
                    estudianteEncontrado.setEdad(edadEstudianteModificar);
                    break;
                case 4:
                    System.out.println("Ingrese el nuevo nombre del estudiante: ");
                    int dniEstudianteModificar = scanner.nextInt();
                    scanner.nextLine();
                    estudianteEncontrado.setDni(dniEstudianteModificar);
                    break;
                case 5:
                    salirMenuEditarAlumnos = false;
                    break;

                default:
                    break;
            }

        } while (salirMenuEditarAlumnos);

    }

    private void eliminarEstudiante(Universidad universidad) {

        int opcionEstudiante;
        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();

        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }

        System.out.println(
                "Por favor ingrese el dni del estudiante que desea eliminar:");
        int dniBuscado5 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado5);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        int indiceEliminar = carreraSeleccionada.filtrarIndiceEstudiantePordni(dniBuscado5);

        System.out.println("Esta seguro que desea eliminar este estudiante, si/no?");
        String opcionEliminarEstudiante = scanner.nextLine();
        scanner.nextLine();
        if (opcionEliminarEstudiante.equalsIgnoreCase("si")) {

            carreraSeleccionada.eliminarEstudiante(indiceEliminar);
            System.out.println("Estudiante eliminado con exito..");
            scanner.nextLine();
            return;
        }

    }

    private void mostrarDatosEstudiantes(Universidad universidad) {

        int opcionEstudiante;
        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();

        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }

        System.out.println(
                "Por favor ingrese el dni del estudiante que desea ver:");
        int dniBuscado7 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado7);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        System.out.println(estudianteEncontrado);
    }

    private void cargarMateriasEstudiante(Universidad universidad) {

        int opcionEstudiante2;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante2 = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante2 - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }

        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea agregar materias:");
        int dniBuscado = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        System.out.println("Desea agregar materias a este estudiante? (si/no)");
        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Ingrese el nombre de la materia: ");
            String nombreMateria = scanner.nextLine();

            Materia materia = new Materia(nombreMateria);

            estudianteEncontrado.agregarMateria(materia);

            System.out.println(
                    "Materia agregada exitosamente al estudiante con DNI: " + dniBuscado);
        } else {
            System.out.println("No se agregaron materias.");
        }

    }

    private void modificarNombreMateria(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea agregar notas:");
        int dniBuscado6 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado6);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();
        System.out.println("Que materia desea modificar su nombre? ");
        int modificarMateria = scanner.nextInt();
        scanner.nextLine();

        Materia modificMateria = estudianteEncontrado.getMateria(modificarMateria - 1);

        System.out.println("Por favor cambie el nombre de la materia: ");
        String nombreMateria = scanner.nextLine();
        modificMateria.setNombre(nombreMateria);

    }

    private void eliminarMateria(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea agregar notas:");
        int dniBuscado8 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado8);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();
        System.out.println("Que materia desea eliminar? ");
        int eliminarMateria = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Estas seguro que desea eliminar esa materia? si/no");
        String opcionEliminarMateria = scanner.nextLine();
        if (opcionEliminarMateria.equalsIgnoreCase("si")) {

            estudianteEncontrado.eliminarMateriaEstudiante(eliminarMateria - 1);
            return;

        }
    }



    private void cargarNotas(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea agregar notas:");
        int dniBuscado2 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado2);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();

        System.out.println("A que materia desea agregarle nota al alumno");
        int notaMateria = scanner.nextInt();
        scanner.nextLine();

        Materia notas = estudianteEncontrado.getMateria(notaMateria - 1);

        System.out.println("Agregue una nota al alumno en la materia" + notas);
        double notaAlumno = scanner.nextDouble();
        scanner.nextLine();

        notas.agregarClasificacion(notaAlumno);

    }

    private void modificarNotas(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea modificar notas:");
        int dniBuscado9 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado9);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();
        System.out.println("Que materia desea modificar sus notas? ");
        int modificarNotas = scanner.nextInt();
        scanner.nextLine();

        Materia modificNotas = estudianteEncontrado.getMateria(modificarNotas - 1);
        modificNotas.mostrarClasificacion();

        System.out.println("Ingrese el indice de la nota a modificar: ");
        int indiceNota = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese la nueva nota: ");
        double nuevaNota = scanner.nextDouble();
        scanner.nextLine();
        modificNotas.modificarClasificacion(indiceNota - 1, nuevaNota);
    }

    private void eliminarNotas(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea eliminar notas:");
        int dniBuscado10 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado10);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();
        System.out.println("Que materia desea eliminar sus notas? ");
        int eliminarNotas = scanner.nextInt();
        scanner.nextLine();

        Materia eliminarNotasMateria = estudianteEncontrado.getMateria(eliminarNotas - 1);
        eliminarNotasMateria.mostrarClasificacion();

        System.out.println("Ingrese el indice de la nota a eliminar: ");
        int indiceNotaEliminar = scanner.nextInt();
        scanner.nextLine();

        eliminarNotasMateria.eliminarClasificacion(indiceNotaEliminar - 1);

    }

    private void verNotas(Universidad universidad) {

        int opcionEstudiante;

        if (!universidad.validarCarreras()) {

            System.out.println("No hay ninguna carrera agregada, por lo tanto no hay alumnos");
            scanner.nextLine();
            return;
        }

        universidad.mostrarNombreCarreras();
        System.out.println("Por favor elija la carrera del estudiante: ");

        opcionEstudiante = scanner.nextInt();
        scanner.nextLine();
        Carrera carreraSeleccionada = universidad.getCarrera(opcionEstudiante - 1);

        if (!carreraSeleccionada.validarEstudiantes()) {

            System.out.println(
                    "No hay ningun estudiante cargado en el sistema en esta carrera...");
            scanner.nextLine();
            return;
        }
        System.out.println(
                "Por favor ingrese el dni del estudiante al que desea ver sus notas:");
        int dniBuscado3 = scanner.nextInt();
        scanner.nextLine();
        Estudiante estudianteEncontrado = carreraSeleccionada
                .filtrarEstudiantePordni(dniBuscado3);

        if (estudianteEncontrado == null) {

            System.out.println("No se encontró ningún estudiante con ese DNI.");
            scanner.nextLine();
            return;
        }

        if (!estudianteEncontrado.validarMateria()) {
            System.out.println("El alumno no tiene ninguna materia asignada..");
            scanner.nextLine();
            return;

        }

        estudianteEncontrado.mostrarMaterias();
        System.out.println("Ingrese el número de la materia para ver sus notas:");
        int indiceMateria = scanner.nextInt();
        scanner.nextLine();

        Materia materiaSeleccionada = estudianteEncontrado.getMateria(indiceMateria - 1);

        System.out.println("Las notas del estudiante son: ");
        materiaSeleccionada.mostrarClasificacion();
        System.out.println(
                "Si desea calcular el promedio del estudiante presione 1, si desea salir presione 0");

        int opcionPromedio = scanner.nextInt();
        scanner.nextLine();

        switch (opcionPromedio) {
            case 1:
                double promedio = materiaSeleccionada.calcularPromedio();
                System.out.println("El promedio del estudiante es: " + promedio);
                scanner.nextLine();
                break;
            case 0:

                break;

            default:
                break;
        }


    }

}
