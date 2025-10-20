import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPoder;
    private JComboBox cmbFacción;
    private JComboBox cbmFuncion;
    private JButton btnListar;
    private JTextArea txtListado;
    private JButton calcularAtaqueButton;
    private JButton nuevaColaButton;
    private JTextArea textArea1;
    private JButton añadirButton;
    private JPanel lbAtk;
    private JComboBox cbmFuncionc;

    private ColaRobot robot=new ColaRobot();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().lbAtk);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public Ventana() {
        añadirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Guardar info
                int codigo= Integer.parseInt(txtCodigo.getText());
                String nombre = txtNombre.getText();
                String faccion = cmbFacción.getSelectedItem().toString();
                int poder = Integer.parseInt(txtPoder.getText());
                String funcion =cbmFuncion.getSelectedItem().toString();

                Robot r = new Robot(codigo, nombre, faccion, poder, funcion);
                robot.encolar(r);
            }
        });

        calcularAtaqueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                robot.calcularAtk(txtListado);
            }
        });


        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mostrar en el área de texto
                txtListado.setText(robot.toString());
            }
        });


        nuevaColaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtener la película seleccionada en el combo
                String busqueda = cbmFuncionc.getSelectedItem().toString();

                // Buscar dentro de la cola de clientes
                StringBuilder resultado = new StringBuilder();
                for (Robot c : robot.getListadoTransformer()) { // usamos un getter (lo agregamos abajo)
                    if (c.getFuncion().equalsIgnoreCase(busqueda)) {
                        resultado.append(c.toString());
                    }
                }

                // Mostrar en el área de texto
                textArea1.setText(resultado.toString());
            }

        });
    }
}
