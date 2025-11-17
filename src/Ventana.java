import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTabbedPane tabbedPane1;
    private JList lstNomina;
    private JButton btnOrdenar;
    private JButton btnSalario;
    private JLabel lblSumar;

    Empresa miEmpresa = new Empresa();

    public void llenarJList(){
        DefaultListModel dlm= new DefaultListModel<>();
        for(Empleado e:miEmpresa.getNomina()){
            dlm.addElement(e);
        }
        lstNomina.setModel(dlm);
    }

    public Ventana() {
        llenarJList();
        lblSumar.setText(("Sumatoria de sueldo ID impar: " + miEmpresa.suma(0)));
        btnOrdenar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miEmpresa.ordenar();
                llenarJList();
            }
        });
        btnSalario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miEmpresa.ordenarSalario();
                llenarJList();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
