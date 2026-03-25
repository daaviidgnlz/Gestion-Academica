package Vista;

import Controlador.ConsultasController;
import helpers.Lector;

public class MenuConsultas {
    
    private ConsultasController controlador;
    
    public MenuConsultas() {
        this.controlador = new ConsultasController();
    }
    
    public void mostrarMenu() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n========== MENÚ CONSULTAS ==========");
            System.out.println("1. Consultas Profesores");
            System.out.println("2. Consultas Alumnos");
            System.out.println("3. Consultas Asignaturas");
            System.out.println("4. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    consultasProfesores();
                    break;
                case 2:
                    consultasAlumnos();
                    break;
                case 3:
                    consultasAsignaturas();
                    break;
                case 4:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== CONSULTAS PROFESORES ===============
    private void consultasProfesores() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- CONSULTAS PROFESORES ---");
            System.out.println("1. Ficha de profesor");
            System.out.println("2. Listado de todos los profesores");
            System.out.println("3. Listado de asignaturas de un profesor");
            System.out.println("4. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.fichaProfesor();
                    break;
                case 2:
                    controlador.listadoProfesores();
                    break;
                case 3:
                    controlador.asignaturasProfesor();
                    break;
                case 4:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== CONSULTAS ALUMNOS ===============
    private void consultasAlumnos() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- CONSULTAS ALUMNOS ---");
            System.out.println("1. Ficha de alumno");
            System.out.println("2. Asignaturas de un alumno (con profesor)");
            System.out.println("3. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.fichaAlumno();
                    break;
                case 2:
                    controlador.asignaturasAlumno();
                    break;
                case 3:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== CONSULTAS ASIGNATURAS ===============
    private void consultasAsignaturas() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- CONSULTAS ASIGNATURAS ---");
            System.out.println("1. Ficha de asignatura");
            System.out.println("2. Número de alumnos matriculados (ordenado)");
            System.out.println("3. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.fichaAsignatura();
                    break;
                case 2:
                    //controlador.asignaturasConConteo();
                    break;
                case 3:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
