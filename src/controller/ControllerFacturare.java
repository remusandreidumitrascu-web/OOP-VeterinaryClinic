package controller;

import model.*;
import service.Clinica;
import ui.PanouFacturare;

import javax.swing.JOptionPane;

// CONTROLLER pentru consultatii, vaccinari si facturi
public class ControllerFacturare {
    private final Clinica clinica;
    private final PanouFacturare view;
    private int numar = 0;

    public ControllerFacturare(Clinica clinica, PanouFacturare view) {
        this.clinica = clinica;
        this.view = view;

        view.butonConsultatie.addActionListener(e -> executa(this::consultatie));
        view.butonVaccinare.addActionListener(e -> executa(this::vaccinare));
        view.butonFactura.addActionListener(e -> executa(this::factura));
    }

    // reincarca listele cand se schimba tabul
    public void actualizeaza() {
        view.comboProgramare.removeAllItems();
        for (Programare p : clinica.getProgramari()) {
            view.comboProgramare.addItem(p.getId());
        }
        view.comboAnimal.removeAllItems();
        for (Animal a : clinica.getAnimale()) {
            view.comboAnimal.addItem(a.getId());
        }
    }

    private void executa(Runnable actiune) {
        try {
            actiune.run();
        } catch (NumberFormatException ex) {
            arataEroare("Pretul trebuie sa fie un numar");
        } catch (IllegalArgumentException ex) {
            arataEroare(ex.getMessage());
        }
    }

    private void consultatie() {
        String id = (String) view.comboProgramare.getSelectedItem();
        String diagnostic = view.campDiagnostic.getText().trim();
        if (id == null || diagnostic.isEmpty()) {
            throw new IllegalArgumentException("Alege o programare si scrie diagnosticul");
        }
        Programare p = clinica.gasesteProgramare(id);
        clinica.adaugaServiciu(p.getAnimal().getId(), new Consultatie(p, diagnostic));
        view.zonaText.append("Consultatie adaugata pentru " + p.getAnimal().getNume() + "\n");
        view.campDiagnostic.setText("");
    }

    private void vaccinare() {
        String id = (String) view.comboAnimal.getSelectedItem();
        String vaccin = view.campVaccin.getText().trim();
        if (id == null || vaccin.isEmpty()) {
            throw new IllegalArgumentException("Alege un animal si scrie vaccinul");
        }
        double pret = Double.parseDouble(view.campPret.getText().trim());
        if (pret < 0) {
            throw new IllegalArgumentException("Pretul nu poate fi negativ");
        }
        Animal animal = clinica.gasesteAnimal(id);
        clinica.adaugaServiciu(id, new Vaccinare(animal, vaccin, pret));
        view.zonaText.append("Vaccinare adaugata pentru " + animal.getNume() + "\n");
        view.campVaccin.setText("");
        view.campPret.setText("");
    }

    private void factura() {
        String id = (String) view.comboAnimal.getSelectedItem();
        if (id == null) {
            throw new IllegalArgumentException("Adauga mai intai un animal");
        }
        Factura factura = clinica.emiteFactura("F" + (numar + 1), id);
        numar++;
        view.zonaText.append("\n" + factura.descriere() + "\n\n");
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(view, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}