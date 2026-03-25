package AccesoDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    private static Connection con; 

    private static final String URL = "jdbc:mysql://localhost:3306/gestion_academica";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private ConnectionDB() {
    }

    public static Connection getConnection() {

        if (con == null) {

            try {
                con = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión a la base de datos realizada correctamente");

            } catch (SQLException e) {
                System.out.println("Error al conectar con la base de datos");
                e.printStackTrace();
            }
        }

        return con;
    }
}