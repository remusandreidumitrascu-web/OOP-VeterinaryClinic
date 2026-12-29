package ui;

import javax.swing.*;
import java.awt.*;

// VIEW pentru consultatii, vaccinari si facturi
public class PanouFacturare extends JPanel {
    public final JComboBox<String> comboProgramare = new JComboBox<>();
    public final JTextField campDiagnostic = new JTextField();
    public final JButton butonConsultatie = new JButton("Adauga consultatie");

    public final JComboBox<String> comboAnimal = new JComboBox<>();
    public final JTextField campVaccin = new JTextField();
    public final JTextField campPret = new JTextField();
    public final JButton butonVaccinare = new JButton("Adauga vaccinare");

    public final JButton butonFactura = new JButton("Emite factura pentru animalul ales");
    public final JTextArea zonaText = new JTextArea();

    public PanouFacturare() {
        super(new BorderLayout());

        JPanel formular = new JPanel(new GridLayout(0, 2, 5, 5));
        formular.add(new JLabel("Programare"));
        formular.add(comboProgramare);
        formular.add(new JLabel("Diagnostic"));
        formular.add(campDiagnostic);
        formular.add(new JLabel(""));
        formular.add(butonConsultatie);
        formular.add(new JLabel("Animal (ID)"));
        formular.add(comboAnimal);
        formular.add(new JLabel("Vaccin"));
        formular.add(campVaccin);
        formular.add(new JLabel("Pret vaccin (lei)"));
        formular.add(campPret);
        formular.add(new JLabel(""));
        formular.add(butonVaccinare);

        zonaText.setEditable(false);
        add(formular, BorderLayout.NORTH);
        add(new JScrollPane(zonaText), BorderLayout.CENTER);
        add(butonFactura, BorderLayout.SOUTH);
    }
}