package AccesoDatos;

import java.sql.*;
import java.util.ArrayList;

import Model.Asignatura;
import Model.Profesor;

public class AsigRepository {
    
    public static int create(Asignatura asignatura) {
        int result = 0;
        String sql = "INSERT INTO asignatura (codigo_asignatura, nombre, dni_profesor) "
                    + "VALUES (" + asignatura.getCodigo_asignatura() + ", "
                    + "'" + asignatura.getNombre() + "', "
                    + "'" + asignatura.getProfesor().getDni() + "')";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al insertar asignatura: " + e.getMessage());
        }
        return result;
    }

    private static Asignatura extractAsignaturaFromResultSet(ResultSet rs) throws SQLException {
        int codigo = rs.getInt("codigo_asignatura");
        String nombre = rs.getString("nombre");
        String dniProfesor = rs.getString("dni");
        String nombreProfesor = rs.getString("nombre_profesor");
        String apellidosProfesor = rs.getString("apellidos");

        return new Asignatura(nombre, new Profesor(dniProfesor, nombreProfesor, apellidosProfesor), codigo);
    }

    public static Asignatura findByCodigo(int codigo) {
        Asignatura asignatura = null;
        String sql = "SELECT a.codigo_asignatura, a.nombre, p.dni, p.nombre as nombre_profesor, p.apellidos FROM asignatura as a JOIN profesor as p ON a.dni_profesor = p.dni WHERE a.codigo_asignatura  = " + codigo + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                asignatura = extractAsignaturaFromResultSet(rs);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar asignatura: " + e.getMessage());
        }
        return asignatura;
    }

    public static ArrayList<Asignatura> findAll() {
        ArrayList<Asignatura> asignaturas = new ArrayList<>();
        String sql = "SELECT * FROM asignatura;";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Asignatura asignatura = extractAsignaturaFromResultSet(rs);
                asignaturas.add(asignatura);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar asignaturas: " + e.getMessage());
        }
        return asignaturas;
    }

    public static ArrayList<Asignatura> findByProfesorDni(Profesor profesor) {
        ArrayList<Asignatura> asignaturas = new ArrayList<>();
        String sql = "SELECT a.codigo_asignatura, a.nombre FROM asignatura AS a WHERE a.dni_profesor = '" + profesor.getDni() + "';";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Asignatura asignatura = new Asignatura(rs.getString("nombre"), profesor, rs.getInt("codigo_asignatura"));
                asignaturas.add(asignatura);
            }
        } catch (Exception e) {
            System.out.println("Error al buscar asignaturas del profesor: " + e.getMessage());
        }
        return asignaturas;
    }

    public static int update(Asignatura asignatura) {
        int result = 0;
        String sql = "UPDATE asignatura SET nombre = '" + asignatura.getNombre() + "', dni_profesor = '" + asignatura.getProfesor().getDni() + "' WHERE codigo_asignatura = " + asignatura.getCodigo_asignatura() + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al actualizar asignatura: " + e.getMessage());
        }
        return result;
    }

    public static int deleteByCodigo(int codigo) {
        int result = 0;
        String sql = "DELETE FROM asignatura WHERE codigo_asignatura = " + codigo + ";";
        try {
            Connection con = ConnectionDB.getConnection();
            Statement st = con.createStatement();
            result = st.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error al eliminar asignatura: " + e.getMessage());
        }
        return result;
    }
}
