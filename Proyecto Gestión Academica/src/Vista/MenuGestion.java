package Vista;

import Controlador.GestionController;
import helpers.Lector;

public class MenuGestion {
    
    private GestionController controlador;
    
    public MenuGestion() {
        this.controlador = new GestionController();
    }
    
    public void mostrarMenu() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n========== MENÚ GESTIÓN ==========");
            System.out.println("1. Gestión de Profesores");
            System.out.println("2. Gestión de Alumnos");
            System.out.println("3. Gestión de Asignaturas");
            System.out.println("4. Matricular/Desmatricular");
        
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");            
            switch (opcion) {
                case 1:
                    gestionProfesores();
                    break;
                case 2:
                    gestionAlumnos();
                    break;
                case 3:
                    gestionAsignaturas();
                    break;
                case 4:
                    gestionMatricula();
                    break;
                case 5:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== GESTIÓN DE PROFESORES ===============
    private void gestionProfesores() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- GESTIÓN DE PROFESORES ---");
            System.out.println("1. Dar de alta profesor");
            System.out.println("2. Consultar profesor");
            System.out.println("3. Modificar profesor");
            System.out.println("4. Borrar profesor");
            System.out.println("5. Listar profesores");
            System.out.println("6. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.altaProfesor();
                    break;
                case 2:
                    controlador.consultaProfesor();
                    break;
                case 3:
                    controlador.modificarProfesor();
                    break;
                case 4:
                    controlador.borrarProfesor();
                    break;
                case 5:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== GESTIÓN DE ALUMNOS ===============
    private void gestionAlumnos() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- GESTIÓN DE ALUMNOS ---");
            System.out.println("1. Dar de alta alumno");
            System.out.println("2. Consultar alumno");
            System.out.println("3. Modificar alumno");
            System.out.println("4. Borrar alumno");
            System.out.println("5. Listar alumnos");
            System.out.println("6. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.altaAlumno();
                    break;
                case 2:
                    controlador.consultaAlumno();
                    break;
                case 3:
                    controlador.modificarAlumno();
                    break;
                case 4:
                    controlador.borrarAlumno();
                    break;
                case 5:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== GESTIÓN DE ASIGNATURAS ===============
    private void gestionAsignaturas() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- GESTIÓN DE ASIGNATURAS ---");
            System.out.println("1. Dar de alta asignatura");
            System.out.println("2. Consultar asignatura");
            System.out.println("3. Modificar asignatura");
            System.out.println("4. Borrar asignatura");
                System.out.println("5. Listar asignaturas");
            System.out.println("6. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.altaAsignatura();
                    break;
                case 2:
                    controlador.consultaAsignatura();
                    break;
                case 3:
                    controlador.modificarAsignatura();
                    break;
                case 4:
                    controlador.borrarAsignatura();
                    break;
                case 5:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    // =============== GESTIÓN DE MATRICULACIÓN ===============
    private void gestionMatricula() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- GESTIÓN DE MATRÍCULA ---");
            System.out.println("1. Matricular alumno");
            System.out.println("2. Desmatricular alumno");
            System.out.println("3. Volver");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    controlador.matricularAlumno();
                    break;
                case 2:
                    controlador.desmatricularAlumno();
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
