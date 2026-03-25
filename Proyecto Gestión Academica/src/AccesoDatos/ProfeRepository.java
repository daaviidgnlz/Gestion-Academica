package AccesoDatos;

import java.sql.*;
import java.util.ArrayList;

import Model.Profesor;

public class ProfeRepository {
    private static Connection con = ConnectionDB.getConnection();
    

    
    public static int create(Profesor profesor) {
        int result = 0;
        String sql = "INSERT INTO profesor (dni, nombre, apellidos) "
                    + "VALUES ('" + profesor.getDni() + "', "
                    + "'" + profesor.getNombre() + "', "
                    + "'" + profesor.getApellidos() + "')";
        try {
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al insertar profesor: " + e.getMessage());
        }
        return result;
    }

    private static Profesor extractProfesorFromResultSet(ResultSet rs) throws SQLException {
        String dni = rs.getString("dni");
        String nombre = rs.getString("nombre");
        String apellidos = rs.getString("apellidos");

        return new Profesor(dni, nombre, apellidos);
    }

    public static Profesor findByDni(String dni) {
        Profesor profesor = null;
        String sql = "SELECT * FROM profesor WHERE dni = '" + dni + "';";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                profesor = extractProfesorFromResultSet(rs);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar profesor: " + e.getMessage());
        }
        return profesor;
    }

    public static ArrayList<Profesor> findAll() {
        ArrayList<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesor;";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Profesor profesor = extractProfesorFromResultSet(rs);
                profesores.add(profesor);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar profesores: " + e.getMessage());
        }
        return profesores;
    }

    public static int update(Profesor profesor) {
        int result = 0;
        String sql = "UPDATE profesor SET nombre = '" + profesor.getNombre() + "', apellidos = '" + profesor.getApellidos() + "' WHERE dni = '" + profesor.getDni() + "';";
        try {
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al actualizar profesor: " + e.getMessage());
        }
        return result;
    }

    public static int deleteByDni(String dni) {
        int result = 0;
        String sql = "DELETE FROM profesor WHERE dni = '" + dni + "';";
        try {
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al eliminar profesor: " + e.getMessage());
        }
        return result;
    }
}
