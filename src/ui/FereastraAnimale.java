package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// VIEW: doar componente vizuale, fara logica aplicatiei
public class FereastraAnimale extends JFrame {
    public final JTextField campId = new JTextField();
    public final JTextField campNume = new JTextField();
    public final JTextField campVarsta = new JTextField();
    public final JTextField campProprietar = new JTextField();
    public final JTextField campTelefon = new JTextField();
    public final JComboBox<String> comboSpecie =
            new JComboBox<>(new String[]{"Caine", "Pisica", "Pasare"});
    public final JTextField campRasa = new JTextField();
    public final JCheckBox bifa = new JCheckBox("Pisica de interior / Pasare care zboara");

    public final JCheckBox filtruSpecie = new JCheckBox("Filtreaza si dupa specie");

    public final JButton butonAdauga = new JButton("Adauga");
    public final JButton butonModifica = new JButton("Modifica numele");
    public final JButton butonSterge = new JButton("Sterge");
    public final JButton butonCauta = new JButton("Cauta dupa nume");
    public final JButton butonToate = new JButton("Arata toate");

    public final DefaultTableModel modelTabel =
            new DefaultTableModel(new String[]{"ID", "Animal", "Proprietar"}, 0) {
                @Override
                public boolean isCellEditable(int rand, int coloana) {
                    return false;
                }
            };
    public final JTable tabel = new JTable(modelTabel);

    public final PanouProgramari panouProgramari = new PanouProgramari();
    public final PanouFacturare panouFacturare = new PanouFacturare();
    public final PanouMedicamente panouMedicamente = new PanouMedicamente();
    public final JTabbedPane taburi = new JTabbedPane();

    public FereastraAnimale() {
        super("Clinica veterinara");

        JPanel formular = new JPanel(new GridLayout(0, 2, 5, 5));
        adaugaRand(formular, "ID", campId);
        adaugaRand(formular, "Nume animal", campNume);
        adaugaRand(formular, "Varsta", campVarsta);
        adaugaRand(formular, "Nume proprietar", campProprietar);
        adaugaRand(formular, "Telefon", campTelefon);
        adaugaRand(formular, "Specie", comboSpecie);
        adaugaRand(formular, "Rasa (doar caine)", campRasa);
        adaugaRand(formular, "", bifa);

        JPanel butoane = new JPanel();
        butoane.add(butonAdauga);
        butoane.add(butonModifica);
        butoane.add(butonSterge);
        butoane.add(butonCauta);
        butoane.add(filtruSpecie);
        butoane.add(butonToate);

        JPanel panouAnimale = new JPanel(new BorderLayout());
        panouAnimale.add(formular, BorderLayout.NORTH);
        panouAnimale.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panouAnimale.add(butoane, BorderLayout.SOUTH);

        taburi.addTab("Animale", panouAnimale);
        taburi.addTab("Programari", panouProgramari);
        taburi.addTab("Facturare", panouFacturare);
        taburi.addTab("Medicamente", panouMedicamente);
        add(taburi);

        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void adaugaRand(JPanel panou, String eticheta, JComponent camp) {
        panou.add(new JLabel(eticheta));
        panou.add(camp);
    }
}