import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JComboBox cboPelicula;
    private JSpinner spEntradas;
    private JButton btnComprar;
    private JTextArea txtListado;
    private JButton btnVentas;
    private JButton btnReset;
    private JComboBox cboBusqueda;
    private JLabel lbVentas;

    private Cine cliente=new Cine();
    private double xmen;
    private double mario;
    private double bat;

    int asientosDisponibles = 24;
    int asientosDisponibles1 = 24;
    int asientosDisponibles2 = 24;

    public Ventana() {

        this.xmen = 2.25f;
        this.mario = 3.25f;
        this.bat = 3.75f;

        spEntradas.setModel(new SpinnerNumberModel(1,1,4,1));

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNombre.setText("");
                txtApellido.setText("");
                cboPelicula.setSelectedIndex(0);
                spEntradas.setValue(1);
            }
        });

        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //Guardar info
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                String pelicula = cboPelicula.getSelectedItem().toString();
                int entradas = Integer.parseInt(spEntradas.getValue().toString());

                //precio
                double precio1 = 0.0;

                if(pelicula.equals("XMEN")){
                    if(entradas <= asientosDisponibles){
                        precio1 = xmen * entradas;
                        asientosDisponibles -= entradas; // Se descuentan las entradas compradas
                        JOptionPane.showMessageDialog(null, "El precio de la película XMEN es: " + xmen +
                                ", total de las entradas es: " + precio1 + ". Quedan " + asientosDisponibles + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay suficientes asientos disponibles. Solo quedan " + asientosDisponibles + ".");
                    }
                }

                if(pelicula.equals("MARIO")){
                    if(entradas <= asientosDisponibles1){
                        precio1 = mario * entradas;
                        asientosDisponibles1 -= entradas; // Se descuentan las entradas compradas
                        JOptionPane.showMessageDialog(null, "El precio de la película MARIO es: " + mario +
                                ", total de las entradas es: " + precio1 + ". Quedan " + asientosDisponibles1 + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay suficientes asientos disponibles. Solo quedan " + asientosDisponibles1 + ".");
                    }
                }

                if(pelicula.equals("BATMAN")){
                    if(entradas <= asientosDisponibles2){
                        precio1 = bat * entradas;
                        asientosDisponibles2 -= entradas; // Se descuentan las entradas compradas
                        JOptionPane.showMessageDialog(null, "El precio de la película BATMAN es: " + bat +
                                ", total de las entradas es: " + precio1 + ". Quedan " + asientosDisponibles2 + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay suficientes asientos disponibles. Solo quedan " + asientosDisponibles2 + ".");
                    }
                }

                double precio = precio1;
                Cliente a = new Cliente(nombre, apellido, pelicula, entradas,precio);
                cliente.encolar(a);
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Obtener la película seleccionada en el combo
                String busqueda = cboBusqueda.getSelectedItem().toString();
                double totalVentas = 0.0;

                // Buscar dentro de la cola de clientes
                StringBuilder resultado = new StringBuilder();
                for (Cliente c : cliente.getListadoClientes()) { // usamos un getter (lo agregamos abajo)
                    if (c.getPelicula().equalsIgnoreCase(busqueda)) {
                        resultado.append(c.toString());
                        totalVentas += c.getPrecio();
                    }
                }

                // Si no hay resultados, mostramos mensaaje
                if (resultado.length() == 0) {
                    resultado.append("No hay clientes registrados para la película: ").append(busqueda);
                    lbVentas.setText("Total ventas: $0.00");
                } else {
                    lbVentas.setText("Total ventas (" + busqueda + "): $" + String.format("%.2f", totalVentas));
                }

                // Mostrar en el área de texto
                txtListado.setText(resultado.toString());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
