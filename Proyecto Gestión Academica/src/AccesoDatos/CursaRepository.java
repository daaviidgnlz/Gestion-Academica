package AccesoDatos;

import java.sql.*;
import java.util.ArrayList;

import Model.Asignatura;
import Model.Profesor;

public class CursaRepository {
    
    public static int create(String dniAlumno, int codigoAsignatura) {
        int result = 0;
        String sql = "INSERT INTO cursa (dni_alumno, codigo_asignatura) "
                    + "VALUES ('" + dniAlumno + "', " + codigoAsignatura + ")";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al matricular alumno: " + e.getMessage());
        }
        return result;
    }

    public static int delete(String dniAlumno, int codigoAsignatura) {
        int result = 0;
        String sql = "DELETE FROM cursa WHERE dni_alumno = '" + dniAlumno + "' AND codigo_asignatura = " + codigoAsignatura + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al desmatricular alumno: " + e.getMessage());
        }
        return result;
    }

    public static boolean existe(String dniAlumno, int codigoAsignatura) {
        String sql = "SELECT 1 FROM cursa WHERE dni_alumno = '" + dniAlumno + "' AND codigo_asignatura = " + codigoAsignatura + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            return rs.next();
        } catch (Exception e) {
            System.out.println("Error al verificar matrícula: " + e.getMessage());
        }
        return false;
    }

    public static ArrayList<Asignatura> findAsignaturasAlumno(String dniAlumno, Profesor profesor) {
        ArrayList<Asignatura> asignaturas = new ArrayList<>();
        String sql = "SELECT a.codigo_asignatura, a.nombre, a.dni_profesor FROM asignatura a " +
                     "INNER JOIN cursa c ON a.codigo_asignatura = c.codigo_asignatura " +
                     "WHERE c.dni_alumno = '" + dniAlumno + "';";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                asignaturas.add(new Asignatura(rs.getString("nombre"), profesor , rs.getInt("codigo_asignatura")));
            }
        } catch (Exception e) {
            System.out.println("Error al obtener asignaturas del alumno: " + e.getMessage());
        }
        return asignaturas;
    }

    public static int countAlumnosAsignatura(int codigoAsignatura) {
        String sql = "SELECT COUNT(*) as cantidad FROM cursa WHERE codigo_asignatura = " + codigoAsignatura + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("cantidad");
            }
        } catch (Exception e) {
            System.out.println("Error al contar alumnos: " + e.getMessage());
        }
        return 0;
    }

    public static ArrayList<Object[]> findAsignaturasConConteo() {
        ArrayList<Object[]> resultado = new ArrayList<>();
        String sql = "SELECT a.codigo_asignatura, a.nombre, a.dni_profesor, COUNT(c.dni_alumno) as cantidad " +
                     "FROM asignatura a LEFT JOIN cursa c ON a.codigo_asignatura = c.codigo_asignatura " +
                     "GROUP BY a.codigo_asignatura, a.nombre, a.dni_profesor " +
                     "ORDER BY cantidad DESC;";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                resultado.add(new Object[]{
                    rs.getInt("codigo_asignatura"),
                    rs.getString("nombre"),
                    rs.getString("dni_profesor"),
                    rs.getInt("cantidad")
                });
            }
        } catch (Exception e) {
            System.out.println("Error al obtener asignaturas con conteo: " + e.getMessage());
        }
        return resultado;
    }
}
