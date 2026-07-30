import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBDMysql {
    // Datos de la base de datos
    private static final String DB_URL = "jdbc:mysql://localhost/libreria";
    private static final String USER = "root";
    private static final String PASS = "root";

    // Método para obtener la conexión
    public static Connection getConexion() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(DB_URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos.");
            System.out.println(e.getMessage());
        }
        return con;
    }
}
