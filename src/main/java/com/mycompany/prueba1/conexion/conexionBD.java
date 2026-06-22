package com.mycompany.prueba1.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {

    private static final String URL =
            "jdbc:mariadb://localhost:3306/actividad_sena";

    private static final String USER = "root";

    private static final String PASSWORD = "root";

    public static Connection obtenerConexion() throws SQLException {

        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}