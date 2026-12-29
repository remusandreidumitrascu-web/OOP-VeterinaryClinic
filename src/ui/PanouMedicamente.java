package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// VIEW pentru medicamente
public class PanouMedicamente extends JPanel {
    public final JTextField campNume = new JTextField();
    public final JTextField campCantitate = new JTextField();
    public final JButton butonAdauga = new JButton("Adauga medicament");
    public final JButton butonElibereaza = new JButton("Elibereaza");

    public final DefaultTableModel modelTabel =
            new DefaultTableModel(new String[]{"Medicament"}, 0) {
                @Override
                public boolean isCellEditable(int rand, int coloana) {
                    return false;
                }
            };

    public PanouMedicamente() {
        super(new BorderLayout());

        JPanel formular = new JPanel(new GridLayout(0, 2, 5, 5));
        formular.add(new JLabel("Nume medicament"));
        formular.add(campNume);
        formular.add(new JLabel("Cantitate"));
        formular.add(campCantitate);

        JPanel butoane = new JPanel();
        butoane.add(butonAdauga);
        butoane.add(butonElibereaza);

        add(formular, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelTabel)), BorderLayout.CENTER);
        add(butoane, BorderLayout.SOUTH);
    }
}