package Socio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO {
    public boolean registrar(Socio socio) {
        String sql = "INSERT INTO socio (nombre, correo, telefono) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getCorreo());
            ps.setString(3, socio.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { 
            return false; 
        }
    }

    public List<Socio> listar() {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socio";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Socio s = new Socio();
                s.setId(rs.getInt("id"));
                s.setNombre(rs.getString("nombre"));
                s.setCorreo(rs.getString("correo"));
                s.setTelefono(rs.getString("telefono"));
                lista.add(s);
            }
        } catch (SQLException e) {}
        return lista;
    }
}
