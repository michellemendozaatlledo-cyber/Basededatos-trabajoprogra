package Socio;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Asegúrate de poner el puerto correcto y tu contraseña de MySQL[cite: 2]
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private static final String USUARIO = "root";
    private static final String CLAVE = "motalinda"; 

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}//jdbc:mysql://127.0.0.1:3306/?user=root