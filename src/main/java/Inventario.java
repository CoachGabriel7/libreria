import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Inventario {
    private final ArrayList<Libros> libros;
    public Inventario() {
        libros = new ArrayList<>();
    }

    public void agregarLibros(Libros libros) {

        String sql = "INSERT INTO libros(titulo, autor, precio) VALUES (?, ?, ?)";

        try {
            Connection con = ConexionBDMysql.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libros.getTitulo());
            ps.setString(2, libros.getAutor());
            ps.setDouble(3, libros.getPrecio());

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }
    public ArrayList<Libros> obtenerLibros() {

        ArrayList<Libros> listaLibros = new ArrayList<>();

        String sql = "SELECT * FROM libros";

        try {

            Connection con = ConexionBDMysql.getConexion();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Libros libros = new Libros(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getDouble("precio")

                );
                listaLibros.add(libros);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listaLibros;
    }
    public Libros buscarLibro(String titulo) {

        String sql = "SELECT * FROM libros WHERE titulo = ?";

        try {

            Connection con = ConexionBDMysql.getConexion();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, titulo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Libros libros = new Libros(

                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getDouble("precio")

                );

                rs.close();
                ps.close();
                con.close();

                return libros;

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return null;

    }

    public boolean eliminarLibro(String titulo) {

        String sql = "DELETE FROM libros WHERE titulo = ?";

        try {

            Connection con = ConexionBDMysql.getConexion();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, titulo);

            int filas = ps.executeUpdate();

            ps.close();
            con.close();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return false;

    }

    public boolean editarLibro(
            String tituloActual,
            String nuevoTitulo,
            String nuevoAutor,
            double nuevoPrecio
    ) {

        String sql = "UPDATE libros SET titulo = ?, autor = ?, precio = ? WHERE titulo = ?";

        try {

            Connection con = ConexionBDMysql.getConexion();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nuevoTitulo);
            ps.setString(2, nuevoAutor);
            ps.setDouble(3, nuevoPrecio);
            ps.setString(4, tituloActual);

            int filas = ps.executeUpdate();

            ps.close();
            con.close();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return false;

    }
}
