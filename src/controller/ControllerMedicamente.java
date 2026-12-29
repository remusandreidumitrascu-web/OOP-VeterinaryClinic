package controller;

import exceptii.StocInsuficientException;
import model.Medicament;
import service.Clinica;
import ui.PanouMedicamente;

import javax.swing.JOptionPane;

// CONTROLLER pentru medicamente
public class ControllerMedicamente {
    private final Clinica clinica;
    private final PanouMedicamente view;

    public ControllerMedicamente(Clinica clinica, PanouMedicamente view) {
        this.clinica = clinica;
        this.view = view;

        view.butonAdauga.addActionListener(e -> adauga());
        view.butonElibereaza.addActionListener(e -> elibereaza());
        actualizeaza();
    }

    private void actualizeaza() {
        view.modelTabel.setRowCount(0);
        for (Medicament m : clinica.getMedicamente()) {
            view.modelTabel.addRow(new Object[]{m.descriere()});
        }
    }

    private void adauga() {
        try {
            int stoc = Integer.parseInt(view.campCantitate.getText().trim());
            clinica.adaugaMedicament(new Medicament(view.campNume.getText().trim(), stoc));
            actualizeaza();
        } catch (NumberFormatException ex) {
            arataEroare("Cantitatea trebuie sa fie un numar");
        } catch (IllegalArgumentException ex) {
            arataEroare(ex.getMessage());
        }
    }

    private void elibereaza() {
        try {
            int cantitate = Integer.parseInt(view.campCantitate.getText().trim());
            clinica.gasesteMedicament(view.campNume.getText().trim()).elibereaza(cantitate);
            actualizeaza();
        } catch (NumberFormatException ex) {
            arataEroare("Cantitatea trebuie sa fie un numar");
        } catch (IllegalArgumentException | StocInsuficientException ex) {
            arataEroare(ex.getMessage());
        }
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(view, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}