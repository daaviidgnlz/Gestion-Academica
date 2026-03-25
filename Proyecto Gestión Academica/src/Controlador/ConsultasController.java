package Controlador;

import java.util.ArrayList;
import AccesoDatos.*;
import Model.*;
import helpers.Lector;

public class ConsultasController {

    //  CONSULTAS PROFESORES
    public void fichaProfesor() {
        System.out.println("\n--- FICHA DE PROFESOR ---");
        String dni = Lector.pedirDNI("DNI del profesor: ");
        
        Profesor profesor = ProfeRepository.findByDni(dni);
        if (profesor != null) {
            System.out.println("\n" + profesor);
        } else {
            System.out.println("Profesor no encontrado.");
        }
    }
    
    public void listadoProfesores() {
        System.out.println("\n--- LISTADO DE TODOS LOS PROFESORES ---");
        ArrayList<Profesor> profesores = ProfeRepository.findAll();
        
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores registrados.");
        } else {
            System.out.println("DNI | Nombre | Apellidos");
            for (Profesor p : profesores) {
                System.out.println(p.getDni() + " | " + p.getNombre() + " | " + p.getApellidos());
            }
        }
    }
    
    public void asignaturasProfesor() {
        System.out.println("\n--- ASIGNATURAS DE UN PROFESOR ---");
        String dni = Lector.pedirDNI("DNI del profesor: ");
        
        if (ProfeRepository.findByDni(dni) == null) {
            System.out.println("Profesor no encontrado.");
            return;
        }
        
        Profesor profesor = ProfeRepository.findByDni(dni);
        ArrayList<Asignatura> asignaturas = AsigRepository.findByProfesorDni(profesor);
        
        if (asignaturas.isEmpty()) {
            System.out.println("El profesor " + profesor.getNombre() + " no imparte ninguna asignatura.");
        } else {
            System.out.println("\nAsignaturas que imparte " + profesor.getNombre() + " " + profesor.getApellidos() + ":");
            System.out.println("Código | Nombre");
            for (Asignatura a : asignaturas) {
                System.out.println(a.getCodigo_asignatura() + " | " + a.getNombre());
            }
        }
    }
    
    //  CONSULTAS ALUMNOS 
    public void fichaAlumno() {
        System.out.println("\n--- FICHA DE ALUMNO ---");
        String dni = Lector.pedirDNI("DNI del alumno: ");
        
        Alumno alumno = AlumRepository.findByDni(dni);
        if (alumno != null) {
            System.out.println("\n" + alumno);
        } else {
            System.out.println("Alumno no encontrado.");
        }
    }
    
    public void asignaturasAlumno() {
        System.out.println("\n--- ASIGNATURAS DE UN ALUMNO (CON PROFESOR) ---");
        String dni = Lector.pedirDNI("DNI del alumno: ");
        
        if (AlumRepository.findByDni(dni) == null) {
            System.out.println("Alumno no encontrado.");
            return;
        }
        
        Alumno alumno = AlumRepository.findByDni(dni);
        Profesor profesor = ProfeRepository.findByDni(dni);
        ArrayList<Asignatura> asignaturas = CursaRepository.findAsignaturasAlumno(dni, profesor);
        
        if (asignaturas.isEmpty()) {
            System.out.println("El alumno " + alumno.getNombre() + " no está matriculado en ninguna asignatura.");
        } else {
            System.out.println("\nAsignaturas matriculadas para " + alumno.getNombre() + " " + alumno.getApellidos() + ":");
            System.out.println("Código | Asignatura | Profesor");
            for (Asignatura a : asignaturas) {
                ProfeRepository.findByDni(a.getProfesor().getDni());
                String nombreProfe = profesor != null ? profesor.getNombre() + " " + profesor.getApellidos() : a.getProfesor().getDni();
                System.out.println(a.getCodigo_asignatura() + " | " + a.getNombre() + " | " + nombreProfe);
            }
        }
    }
    
    //  CONSULTAS ASIGNATURAS 
    public void fichaAsignatura() {
        System.out.println("\n--- FICHA DE ASIGNATURA ---");
        int codigo = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        Asignatura asignatura = AsigRepository.findByCodigo(codigo);
        if (asignatura != null) {
            Profesor profesor = ProfeRepository.findByDni(asignatura.getProfesor().getDni());
            System.out.println("\n=== DETALLES DE ASIGNATURA ===");
            System.out.println("Código: " + asignatura.getCodigo_asignatura());
            System.out.println("Nombre: " + asignatura.getNombre());
            if (profesor != null) {
                System.out.println("Profesor: " + profesor.getNombre() + " " + profesor.getApellidos() + " (DNI: " + profesor.getDni() + ")");
            } else {
                System.out.println("Profesor (DNI): " + asignatura.getProfesor().getDni());
            }
            int cantAlumnos = CursaRepository.countAlumnosAsignatura(codigo);
            System.out.println("Alumnos matriculados: " + cantAlumnos);
        } else {
            System.out.println("Asignatura no encontrada.");
        }
    }
    
    /*public void asignaturasConConteo() {

        System.out.println("\n--- ASIGNATURAS CON NÚMERO DE ALUMNOS MATRICULADOS ---");

        ArrayList<Object[]> resultado = CursaRepository.findAsignaturasConConteo();

        if (resultado.isEmpty()) {
            System.out.println("No hay asignaturas registradas.");
            return;
        }

        for (Object[] fila : resultado) {

            int codigo = (int) fila[0];
            String nombre = (String) fila[1];
            String dniProfesor = (String) fila[2];
            int alumnos = (int) fila[3];

            Profesor profesor = ProfeRepository.findByDni(dniProfesor);

            String nombreProfesor = (profesor != null) ? profesor.getNombre() + " " + profesor.getApellidos() : dniProfesor;

            System.out.println("Código: " + codigo + " | Asignatura: " + nombre + " | Alumnos: " + alumnos + " | Profesor: " + nombreProfesor);
        }
    }*/
}
