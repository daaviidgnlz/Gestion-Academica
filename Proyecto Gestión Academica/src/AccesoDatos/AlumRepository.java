package AccesoDatos;

import java.sql.*;
import java.util.ArrayList;

import Model.Alumno;

public class AlumRepository {
    
    public static int create(Alumno alumno) {
        int result = 0;
        String sql = "INSERT INTO alumno (dni, nombre, apellidos) "
                    + "VALUES ('" + alumno.getDni() + "', "
                    + "'" + alumno.getNombre() + "', "
                    + "'" + alumno.getApellidos() + "')";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }
        return result;
    }

    private static Alumno extractAlumnoFromResultSet(ResultSet rs) throws SQLException {
        String dni = rs.getString("dni");
        String nombre = rs.getString("nombre");
        String apellidos = rs.getString("apellidos");

        return new Alumno(dni, nombre, apellidos);
    }

    public static Alumno findByDni(String dni) {
        Alumno alumno = null;
        String sql = "SELECT * FROM alumno WHERE dni = '" + dni + "';";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                alumno = extractAlumnoFromResultSet(rs);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar alumno: " + e.getMessage());
        }
        return alumno;
    }

    public static ArrayList<Alumno> findAll() {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM alumno;";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Alumno alumno = extractAlumnoFromResultSet(rs);
                alumnos.add(alumno);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar alumnos: " + e.getMessage());
        }
        return alumnos;
    }

    public static int update(Alumno alumno) {
        int result = 0;
        String sql = "UPDATE alumno SET nombre = '" + alumno.getNombre() + "', apellidos = '" + alumno.getApellidos() + "' WHERE dni = '" + alumno.getDni() + "';";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al actualizar alumno: " + e.getMessage());
        }
        return result;
    }

    public static int deleteByDni(String dni) {
        int result = 0;
        String sql = "DELETE FROM alumno WHERE dni = '" + dni + "';";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al eliminar alumno: " + e.getMessage());
        }
        return result;
    }
}
