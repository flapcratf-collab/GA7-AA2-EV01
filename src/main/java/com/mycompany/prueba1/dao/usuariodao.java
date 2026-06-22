package com.mycompany.prueba1.dao;

import com.mycompany.prueba1.conexion.conexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class usuariodao {

    public boolean validarIngreso(String nombre,String contraseña) {
            String sql ="SELECT * FROM usuarios "+ "WHERE nombre =? AND contraseña=?";

        try {

            Connection conexion =
                    conexionBD.obtenerConexion();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString (1, nombre);
            ps.setString (2, contraseña);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return false;
    }
    
    public void insertarUsuario(String nombre, String contraseña) {

    String sql =
            "INSERT INTO usuarios(nombre, contraseña) VALUES (?, ?)";

    try {

        Connection conexion =
                conexionBD.obtenerConexion();

        PreparedStatement ps =
                conexion.prepareStatement(sql);

        ps.setString(1, nombre);
        ps.setString(2, contraseña);

        ps.executeUpdate();

        System.out.println("Usuario insertado");

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
    public void consultarUsuarios() {

    String sql = "SELECT * FROM usuarios";

    try {

        Connection conexion =
                conexionBD.obtenerConexion();

        PreparedStatement ps =
                conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getString("nombre")
                    + " - "
                    + rs.getString("contraseña")
            );
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
    public void actualizarUsuario(
        String nombre,
        String nuevaContraseña) {

    String sql =
            "UPDATE usuarios SET contraseña=? WHERE nombre=?";

    try {

        Connection conexion =
                conexionBD.obtenerConexion();

        PreparedStatement ps =
                conexion.prepareStatement(sql);

        ps.setString(1, nuevaContraseña);
        ps.setString(2, nombre);

        ps.executeUpdate();

        System.out.println("Usuario actualizado");

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
    public void eliminarUsuario(String nombre) {

    String sql =
            "DELETE FROM usuarios WHERE nombre=?";

    try {

        Connection conexion =
                conexionBD.obtenerConexion();

        PreparedStatement ps =
                conexion.prepareStatement(sql);

        ps.setString(1, nombre);

        ps.executeUpdate();

        System.out.println("Usuario eliminado");

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }
}
}