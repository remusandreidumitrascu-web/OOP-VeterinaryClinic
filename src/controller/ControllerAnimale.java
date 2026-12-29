package controller;

import model.*;
import service.Clinica;
import ui.FereastraAnimale;

import javax.swing.JOptionPane;
import java.util.List;

// CONTROLLER: raspunde la butoane si face legatura dintre view si model
public class ControllerAnimale {
    private final Clinica clinica;
    private final FereastraAnimale view;

    public ControllerAnimale(Clinica clinica, FereastraAnimale view) {
        this.clinica = clinica;
        this.view = view;

        view.butonAdauga.addActionListener(e -> executa(this::adauga));
        view.butonModifica.addActionListener(e -> executa(this::modifica));
        view.butonSterge.addActionListener(e -> executa(this::sterge));
        view.butonCauta.addActionListener(e -> cauta());
        view.butonToate.addActionListener(e -> afiseaza(clinica.getAnimale()));
    }

    private void executa(Runnable actiune) {
        try {
            actiune.run();
        } catch (NumberFormatException ex) {
            arataEroare("Varsta trebuie sa fie un numar");
        } catch (IllegalArgumentException ex) {
            arataEroare(ex.getMessage());
        }
    }

    private void adauga() {
        String id = view.campId.getText().trim();
        String nume = view.campNume.getText().trim();
        if (id.isEmpty() || nume.isEmpty()) {
            throw new IllegalArgumentException("ID-ul si numele sunt obligatorii");
        }
        int varsta = Integer.parseInt(view.campVarsta.getText().trim());
        if (varsta < 0) {
            throw new IllegalArgumentException("Varsta nu poate fi negativa");
        }
        Proprietar p = new Proprietar("P-" + id,
                view.campProprietar.getText().trim(),
                view.campTelefon.getText().trim());

        boolean bifat = view.bifa.isSelected();
        Animal animal;
        switch (view.comboSpecie.getSelectedIndex()) {
            case 0:
                animal = new Caine(id, nume, varsta, p, view.campRasa.getText().trim());
                break;
            case 1:
                animal = new Pisica(id, nume, varsta, p, bifat);
                break;
            default:
                animal = new Pasare(id, nume, varsta, p, bifat);
        }
        clinica.adaugaAnimal(animal);
        afiseaza(clinica.getAnimale());
    }

    private void cauta() {
        String nume = view.campNume.getText().trim();
        if (view.filtruSpecie.isSelected()) {
            String specie = (String) view.comboSpecie.getSelectedItem();
            afiseaza(clinica.cautaAnimal(nume, specie));
        } else {
            afiseaza(clinica.cautaAnimal(nume));
        }
    }

    private void modifica() {
        clinica.gasesteAnimal(idSelectat()).setNume(view.campNume.getText().trim());
        afiseaza(clinica.getAnimale());
    }

    private void sterge() {
        clinica.stergeAnimal(idSelectat());
        afiseaza(clinica.getAnimale());
    }

    private String idSelectat() {
        int rand = view.tabel.getSelectedRow();
        if (rand < 0) {
            throw new IllegalArgumentException("Selecteaza un animal din tabel");
        }
        return (String) view.modelTabel.getValueAt(rand, 0);
    }

    private void afiseaza(List<Animal> animale) {
        view.modelTabel.setRowCount(0);
        for (Animal a : animale) {
            view.modelTabel.addRow(new Object[]{
                    a.getId(), a.descriere(), a.getProprietar().descriere()});
        }
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(view, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}