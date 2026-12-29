package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// VIEW pentru programari
public class PanouProgramari extends JPanel {
    public final JComboBox<String> comboAnimal = new JComboBox<>();
    public final JComboBox<String> comboMedic = new JComboBox<>();
    public final JTextField campData = new JTextField("2027-01-10 10:00");
    public final JTextField campDurata = new JTextField("30");
    public final JButton butonProgrameaza = new JButton("Programeaza");

    public final DefaultTableModel modelTabel =
            new DefaultTableModel(new String[]{"Programare"}, 0) {
                @Override
                public boolean isCellEditable(int rand, int coloana) {
                    return false;
                }
            };

    public PanouProgramari() {
        super(new BorderLayout());

        JPanel formular = new JPanel(new GridLayout(0, 2, 5, 5));
        formular.add(new JLabel("Animal (ID)"));
        formular.add(comboAnimal);
        formular.add(new JLabel("Medic"));
        formular.add(comboMedic);
        formular.add(new JLabel("Data si ora"));
        formular.add(campData);
        formular.add(new JLabel("Durata (minute)"));
        formular.add(campDurata);

        add(formular, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelTabel)), BorderLayout.CENTER);
        add(butonProgrameaza, BorderLayout.SOUTH);
    }
}