package Controlador;

import AccesoDatos.*;
import Model.*;
import helpers.Lector;

public class GestionController {

    // =============== PROFESORES ===============
    public void altaProfesor() {
        System.out.println("\n--- ALTA DE PROFESOR ---");
        String dni = Lector.pedirDNI("DNI: ");
        
        if (ProfeRepository.findByDni(dni) != null) {
            System.out.println("El profesor ya existe.");
            return;
        }
        
        String nombre = Lector.pedirNombre("Nombre: ");
        String apellidos = Lector.pedirApellido("Apellidos: ");
        
        Profesor profesor = new Profesor(dni, nombre, apellidos);
        ProfeRepository.create(profesor);
    }
    
    public void consultaProfesor() {
        System.out.println("\n--- CONSULTA DE PROFESOR ---");
        String dni = Lector.pedirDNI("DNI del profesor: ");
        
        Profesor profesor = ProfeRepository.findByDni(dni);
        if (profesor != null) {
            System.out.println(profesor);
        } else {
            System.out.println("Profesor no encontrado.");
        }
    }
    
    public void modificarProfesor() {
        System.out.println("\n--- MODIFICAR PROFESOR ---");
        String dni = Lector.pedirDNI("DNI del profesor: ");
        
        Profesor profesor = ProfeRepository.findByDni(dni);
        if (profesor == null) {
            System.out.println("Profesor no encontrado.");
            return;
        }
        
        System.out.println("Dejar vacío para mantener el valor actual.");
        String nombre = Lector.getLector().nextLine();
        if (nombre.isEmpty()) {
            nombre = null;
        }
        
        String apellidos = Lector.getLector().nextLine();
        if (apellidos.isEmpty()) {
            apellidos = null;
        }
        
        if (nombre != null) profesor.setNombre(nombre);
        if (apellidos != null) profesor.setApellidos(apellidos);
        
        ProfeRepository.update(profesor);
    }
    
    public void borrarProfesor() {
        System.out.println("\n--- BORRAR PROFESOR ---");
        String dni = Lector.pedirDNI("DNI del profesor: ");
        
        if (ProfeRepository.findByDni(dni) == null) {
            System.out.println("Profesor no encontrado.");
            return;
        }
        
        ProfeRepository.deleteByDni(dni);
    }

    public void listarProfesores() {
        System.out.println("\n--- LISTADO DE PROFESORES ---");
        ProfeRepository.findAll().forEach(System.out::println);
    }
    
    // =============== ALUMNOS ===============
    public void altaAlumno() {
        System.out.println("\n--- ALTA DE ALUMNO ---");
        String dni = Lector.pedirDNI("DNI: ");
        
        if (AlumRepository.findByDni(dni) != null) {
            System.out.println("El alumno ya existe.");
            return;
        }
        
        String nombre = Lector.pedirNombre("Nombre: ");
        String apellidos = Lector.pedirApellido("Apellidos: ");
        
        Alumno alumno = new Alumno(dni, nombre, apellidos);
        AlumRepository.create(alumno);
    }
    
    public void consultaAlumno() {
        System.out.println("\n--- CONSULTA DE ALUMNO ---");
        String dni = Lector.pedirDNI("DNI del alumno: ");
        
        Alumno alumno = AlumRepository.findByDni(dni);
        if (alumno != null) {
            System.out.println(alumno);
        } else {
            System.out.println("Alumno no encontrado.");
        }
    }
    
    public void modificarAlumno() {
        System.out.println("\n--- MODIFICAR ALUMNO ---");
        String dni = Lector.pedirDNI("DNI del alumno: ");
        
        Alumno alumno = AlumRepository.findByDni(dni);
        if (alumno == null) {
            System.out.println("Alumno no encontrado.");
            return;
        }
        
        System.out.println("Dejar vacío para mantener el valor actual.");
        String nombre = Lector.getLector().nextLine();
        if (nombre.isEmpty()) {
            nombre = null;
        }
        
        String apellidos = Lector.getLector().nextLine();
        if (apellidos.isEmpty()) {
            apellidos = null;
        }
        
        if (nombre != null) alumno.setNombre(nombre);
        if (apellidos != null) alumno.setApellidos(apellidos);
        
        AlumRepository.update(alumno);
    }
    
    public void borrarAlumno() {
        System.out.println("\n--- BORRAR ALUMNO ---");
        String dni = Lector.pedirDNI("DNI del alumno: ");
        
        if (AlumRepository.findByDni(dni) == null) {
            System.out.println("Alumno no encontrado.");
            return;
        }
        
        AlumRepository.deleteByDni(dni);
    }

    public void listarAlumnos() {
        System.out.println("\n--- LISTADO DE ALUMNOS ---");
        AlumRepository.findAll().forEach(System.out::println);
    }
    
    // =============== ASIGNATURAS ===============
    public void altaAsignatura() {
        System.out.println("\n--- ALTA DE ASIGNATURA ---");
        int codigo = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        if (AsigRepository.findByCodigo(codigo) != null) {
            System.out.println("La asignatura ya existe.");
            return;
        }
        
        String nombre = Lector.pedirNombre("Nombre: ");
        String dniProfesor = Lector.pedirDNI("DNI del profesor: ");
        
        if (ProfeRepository.findByDni(dniProfesor) == null) {
            System.out.println("El profesor no existe. No se puede crear la asignatura sin profesor.");
            return;
        }
        
        Asignatura asignatura = new Asignatura(nombre, new Profesor(dniProfesor, nombre, dniProfesor), codigo);
        AsigRepository.create(asignatura);
    }
    
    public void consultaAsignatura() {
        System.out.println("\n--- CONSULTA DE ASIGNATURA ---");
        int codigo = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        Asignatura asignatura = AsigRepository.findByCodigo(codigo);
        if (asignatura != null) {
            System.out.println(asignatura);
        } else {
            System.out.println("Asignatura no encontrada.");
        }
    }
    
    public void modificarAsignatura() {
        System.out.println("\n--- MODIFICAR ASIGNATURA ---");
        int codigo = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        Asignatura asignatura = AsigRepository.findByCodigo(codigo);
        if (asignatura == null) {
            System.out.println("Asignatura no encontrada.");
            return;
        }
        
        System.out.println("Dejar vacío para mantener el valor actual.");
        String nombre = Lector.getLector().nextLine();
        if (nombre.isEmpty()) {
            nombre = null;
        }
        
        String dniProfesor = Lector.getLector().nextLine();
        if (dniProfesor.isEmpty()) {
            dniProfesor = null;
        }
        
        if (nombre != null) asignatura.setNombre(nombre);
        if (dniProfesor != null) {
            if (ProfeRepository.findByDni(dniProfesor) != null) {
                asignatura.getProfesor().setDni(dniProfesor);
            } else {
                System.out.println("El profesor no existe.");
                return;
            }
        }
        
        AsigRepository.update(asignatura);
    }
    
    public void borrarAsignatura() {
        System.out.println("\n--- BORRAR ASIGNATURA ---");
        int codigo = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        if (AsigRepository.findByCodigo(codigo) == null) {
            System.out.println("Asignatura no encontrada.");
            return;
        }
        
        AsigRepository.deleteByCodigo(codigo);
    }

    public void listarAsignaturas() {
        System.out.println("\n--- LISTADO DE ASIGNATURAS ---");
        AsigRepository.findAll().forEach(System.out::println);
    }
    
    // =============== MATRÍCULA ===============
    public void matricularAlumno() {
        System.out.println("\n--- MATRICULAR ALUMNO ---");
        String dniAlumno = Lector.pedirDNI("DNI del alumno: ");
        
        if (AlumRepository.findByDni(dniAlumno) == null) {
            System.out.println("El alumno no existe.");
            return;
        }
        
        int codigoAsignatura = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        if (AsigRepository.findByCodigo(codigoAsignatura) == null) {
            System.out.println("La asignatura no existe.");
            return;
        }
        
        if (CursaRepository.existe(dniAlumno, codigoAsignatura)) {
            System.out.println("El alumno ya está matriculado en esta asignatura.");
            return;
        }
        
        CursaRepository.create(dniAlumno, codigoAsignatura);
    }
    
    public void desmatricularAlumno() {
        System.out.println("\n--- DESMATRICULAR ALUMNO ---");
        String dniAlumno = Lector.pedirDNI("DNI del alumno: ");
        
        if (AlumRepository.findByDni(dniAlumno) == null) {
            System.out.println("El alumno no existe.");
            return;
        }
        
        int codigoAsignatura = Lector.pedirCodigoAsignatura("Código de asignatura: ");
        
        if (AsigRepository.findByCodigo(codigoAsignatura) == null) {
            System.out.println("La asignatura no existe.");
            return;
        }
        
        if (!CursaRepository.existe(dniAlumno, codigoAsignatura)) {
            System.out.println("El alumno no está matriculado en esta asignatura.");
            return;
        }
        
        CursaRepository.delete(dniAlumno, codigoAsignatura);
    }
}
