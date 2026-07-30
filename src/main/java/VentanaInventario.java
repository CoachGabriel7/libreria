import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class VentanaInventario extends JFrame {

    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtPrecio;

    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnMostrar;
    private JButton btnLimpiar;

    private JTable tabla;
    private DefaultTableModel modelo;

    private Inventario inventario;

    public VentanaInventario() {

        inventario = new Inventario();

        setTitle("Inventario de Libros");

        setSize(750,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        panelSuperior.setLayout(new GridLayout(4,2,5,5));

        panelSuperior.setBorder(
                BorderFactory.createTitledBorder("Datos del Libro")
        );

        panelSuperior.add(new JLabel("Título"));

        txtTitulo = new JTextField();

        panelSuperior.add(txtTitulo);

        panelSuperior.add(new JLabel("Autor"));

        txtAutor = new JTextField();

        panelSuperior.add(txtAutor);

        panelSuperior.add(new JLabel("Precio"));

        txtPrecio = new JTextField();

        panelSuperior.add(txtPrecio);

        add(panelSuperior,BorderLayout.NORTH);

        modelo = new DefaultTableModel();

        modelo.addColumn("Título");

        modelo.addColumn("Autor");

        modelo.addColumn("Precio");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll,BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        btnAgregar = new JButton("Agregar");

        btnBuscar = new JButton("Buscar");

        btnEditar = new JButton("Editar");

        btnEliminar = new JButton("Eliminar");

        btnMostrar = new JButton("Mostrar Todos");

        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnAgregar);

        panelBotones.add(btnBuscar);

        panelBotones.add(btnEditar);

        panelBotones.add(btnEliminar);

        panelBotones.add(btnMostrar);

        panelBotones.add(btnLimpiar);

        add(panelBotones,BorderLayout.SOUTH);

        btnAgregar.addActionListener((ActionEvent e) -> {

            try {

                String titulo = txtTitulo.getText();

                String autor = txtAutor.getText();

                double precio = Double.parseDouble(txtPrecio.getText());

                Libros libro = new Libros(titulo, autor, precio);

                inventario.agregarLibros(libro);

                JOptionPane.showMessageDialog(this,
                        "Libro agregado correctamente.");

                cargarTabla();

                limpiarCampos();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Precio inválido.");

            }

        });

        btnBuscar.addActionListener((ActionEvent e) -> {

            String titulo = txtTitulo.getText();

            Libros libro = inventario.buscarLibro(titulo);

            if (libro != null) {

                txtAutor.setText(libro.getAutor());

                txtPrecio.setText(String.valueOf(libro.getPrecio()));

            } else {

                JOptionPane.showMessageDialog(this,
                        "Libro no encontrado.");

            }

        });

        btnEliminar.addActionListener((ActionEvent e) -> {

            String titulo = txtTitulo.getText();

            boolean eliminado = inventario.eliminarLibro(titulo);

            if (eliminado) {

                JOptionPane.showMessageDialog(this,
                        "Libro eliminado.");

                cargarTabla();

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No existe ese libro.");

            }

        });

        btnEditar.addActionListener((ActionEvent e) -> {

            try {

                String titulo = txtTitulo.getText();

                String autor = txtAutor.getText();

                double precio = Double.parseDouble(txtPrecio.getText());

                boolean editado =
                        inventario.editarLibro(
                                titulo,
                                titulo,
                                autor,
                                precio
                        );

                if (editado) {

                    JOptionPane.showMessageDialog(this,
                            "Libro actualizado.");

                    cargarTabla();

                    limpiarCampos();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "No se pudo actualizar.");

                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Precio inválido.");

            }

        });

        btnMostrar.addActionListener((ActionEvent e) -> {

            cargarTabla();

        });

        btnLimpiar.addActionListener((ActionEvent e) -> {

            limpiarCampos();

        });

        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int fila = tabla.getSelectedRow();

                if (fila >= 0) {

                    txtTitulo.setText(modelo.getValueAt(fila, 0).toString());

                    txtAutor.setText(modelo.getValueAt(fila, 1).toString());

                    txtPrecio.setText(modelo.getValueAt(fila, 2).toString());

                }

            }

        });

        cargarTabla();

    }

    private void cargarTabla() {

        modelo.setRowCount(0);

        ArrayList<Libros> lista = inventario.obtenerLibros();

        for (Libros libro : lista) {

            modelo.addRow(new Object[]{

                    libro.getTitulo(),

                    libro.getAutor(),

                    libro.getPrecio()

            });

        }

    }

    private void limpiarCampos() {

        txtTitulo.setText("");

        txtAutor.setText("");

        txtPrecio.setText("");

        txtTitulo.requestFocus();

    }

}