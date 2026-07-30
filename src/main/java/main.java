import javax.swing.*;
import java.sql.Connection;

public class main {
    public static void main(String[] args) {
        Connection con = ConexionBDMysql.getConexion();
        if (con != null) {
            System.out.println("Conexión exitosa con MySQL");
        } else {
            System.out.println("Error al conectar");
        }
        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (
                    ClassNotFoundException |
                    InstantiationException |
                    IllegalAccessException |
                    UnsupportedLookAndFeelException ex
            ) {
                System.out.println(
                        "No se pudo aplicar el diseño del sistema."
                );
            }
            VentanaInventario ventana =
                    new VentanaInventario();
            ventana.setVisible(true);
        });
    }
}