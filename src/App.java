import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class App extends JFrame {

    private JTextField txtNumero, txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JComboBox<String> comboTipo;

    private JTable tabla;
    private DefaultTableModel modelo;

    private ArrayList<Envio> lista = new ArrayList<>();

    public App() {

        setTitle("Sistema de Envíos");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5,5));


        JPanel panel = new JPanel(new GridLayout(3,4,5,5));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        panel.add(new JLabel("Número"));
        txtNumero = new JTextField();
        panel.add(txtNumero);

        panel.add(new JLabel("Tipo"));
        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Fluvial"});
        panel.add(comboTipo);

        panel.add(new JLabel("Cliente"));
        txtCliente = new JTextField();
        panel.add(txtCliente);

        panel.add(new JLabel("Código"));
        txtCodigo = new JTextField();
        panel.add(txtCodigo);

        panel.add(new JLabel("Peso"));
        txtPeso = new JTextField();
        panel.add(txtPeso);

        panel.add(new JLabel("Distancia"));
        txtDistancia = new JTextField();
        panel.add(txtDistancia);

        add(panel, BorderLayout.NORTH);


        modelo = new DefaultTableModel();
        modelo.addColumn("Cliente");
        modelo.addColumn("Código");
        modelo.addColumn("Tipo");
        modelo.addColumn("Peso");
        modelo.addColumn("Distancia");
        modelo.addColumn("Tarifa");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);


        JPanel botones = new JPanel();

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");

        botones.add(btnAgregar);
        botones.add(btnEliminar);

        add(botones, BorderLayout.SOUTH);


        btnAgregar.addActionListener(e -> agregar());
        btnEliminar.addActionListener(e -> eliminar());
    }

    private void agregar() {
        try {
            String cliente = txtCliente.getText();
            String codigo = txtCodigo.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());

            int tipoIndex = comboTipo.getSelectedIndex();
            String tipoTexto = comboTipo.getSelectedItem().toString();

            Envio envio = null;

            if (tipoIndex == 0) envio = new Terrestre(cliente,codigo,peso,distancia);
            if (tipoIndex == 1) envio = new Aereo(cliente,codigo,peso,distancia);
            if (tipoIndex == 2) envio = new Fluvial(cliente,codigo,peso,distancia);

            lista.add(envio);

            modelo.addRow(new Object[]{
                    cliente,
                    codigo,
                    tipoTexto,
                    peso,
                    distancia,
                    envio.calcularTarifa()
            });

        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();

        if (fila >= 0) {
            modelo.removeRow(fila);
            lista.remove(fila);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
        }
    }

    public static void main(String[] args) {
        new App().setVisible(true);
    }
}