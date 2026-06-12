package vallegrande.edu.pe.sistemalogin.controller;

import vallegrande.edu.pe.sistemalogin.config.Conexion;
import vallegrande.edu.pe.sistemalogin.model.Usuario;

import java.sql.*;

public class UsuarioController {

    /**
     * Valida las credenciales del usuario contra la base de datos.
     * Usa PreparedStatement para prevenir SQL Injection.
     *
     * @param username nombre de usuario
     * @param password contraseña en texto plano
     * @return Usuario encontrado o null si no existe
     */
    public Usuario login(String username, String password) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al validar usuario: " + e.getMessage());
        }
        return null;
    }
}
