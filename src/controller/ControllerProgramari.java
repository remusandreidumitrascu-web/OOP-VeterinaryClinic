package controller;

import exceptii.IntervalOcupatException;
import model.*;
import service.Clinica;
import ui.PanouProgramari;

import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// CONTROLLER pentru programari
public class ControllerProgramari {
    private final Clinica clinica;
    private final PanouProgramari view;
    private int numar = 0;

    public ControllerProgramari(Clinica clinica, PanouProgramari view) {
        this.clinica = clinica;
        this.view = view;

        for (MedicVeterinar medic : clinica.getMedici()) {
            view.comboMedic.addItem(medic.getId() + " - " + medic.getNume());
        }
        view.butonProgrameaza.addActionListener(e -> programeaza());
    }

    // reincarca lista de animale si tabelul
    public void actualizeaza() {
        view.comboAnimal.removeAllItems();
        for (Animal a : clinica.getAnimale()) {
            view.comboAnimal.addItem(a.getId());
        }
        view.modelTabel.setRowCount(0);
        for (Programare p : clinica.getProgramari()) {
            view.modelTabel.addRow(new Object[]{p.descriere()});
        }
    }

    private void programeaza() {
        try {
            String idAnimal = (String) view.comboAnimal.getSelectedItem();
            if (idAnimal == null) {
                throw new IllegalArgumentException("Adauga mai intai un animal");
            }
            String idMedic = ((String) view.comboMedic.getSelectedItem()).split(" - ")[0];
            DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime start = LocalDateTime.parse(view.campData.getText().trim(), format);
            int durata = Integer.parseInt(view.campDurata.getText().trim());

            Programare p = new Programare("PR" + (numar + 1), clinica.gasesteAnimal(idAnimal),
                    clinica.gasesteMedic(idMedic), start, durata);
            clinica.adaugaProgramare(p);
            numar++;
            actualizeaza();
        } catch (DateTimeParseException ex) {
            arataEroare("Data trebuie sa fie de forma 2027-01-10 10:00");
        } catch (NumberFormatException ex) {
            arataEroare("Durata trebuie sa fie un numar");
        } catch (IllegalArgumentException | IntervalOcupatException ex) {
            arataEroare(ex.getMessage());
        }
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(view, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}