package ui;

import exceptii.IntervalOcupatException;
import exceptii.StocInsuficientException;
import model.*;
import service.Clinica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Meniu {
    private final Clinica clinica = new Clinica();
    private final Scanner in = new Scanner(System.in);
    private int nrProgramari = 0;
    private int nrFacturi = 0;

    public void porneste() {
        while (true) {
            System.out.println("\n--- Clinica veterinara ---");
            System.out.println("1.Adauga animal   2.Listeaza   3.Cauta   4.Modifica   5.Sterge");
            System.out.println("6.Programare      7.Lista programari");
            System.out.println("8.Consultatie     9.Vaccinare   10.Factura");
            System.out.println("11.Medicamente    12.Elibereaza medicament   13.Adauga medicament");
            System.out.println("0.Iesire");
            String optiune = citeste("Optiune");
            try {
                switch (optiune) {
                    case "1": adaugaAnimal(); break;
                    case "2": afiseaza(clinica.getAnimale()); break;
                    case "3":
                        String nume = citeste("Nume");
                        String specie = citeste("Specie (Enter pentru toate)");
                        afiseaza(specie.isEmpty()
                                ? clinica.cautaAnimal(nume)
                                : clinica.cautaAnimal(nume, specie));
                        break;
                    case "4":
                        clinica.gasesteAnimal(citeste("ID")).setNume(citeste("Nume nou"));
                        System.out.println("Modificat");
                        break;
                    case "5":
                        boolean sters = clinica.stergeAnimal(citeste("ID"));
                        System.out.println(sters ? "Sters" : "ID inexistent");
                        break;
                    case "6": programeaza(); break;
                    case "7":
                        for (Programare p : clinica.getProgramari()) {
                            System.out.println(p.descriere());
                        }
                        break;
                    case "8": consultatie(); break;
                    case "9": vaccinare(); break;
                    case "10":
                        String id = citeste("ID animal");
                        Factura factura = clinica.emiteFactura("F" + (nrFacturi + 1), id);
                        nrFacturi++;
                        System.out.println(factura.descriere());
                        break;
                    case "11":
                        for (Medicament m : clinica.getMedicamente()) {
                            System.out.println(m.descriere());
                        }
                        break;
                    case "12":
                        Medicament m = clinica.gasesteMedicament(citeste("Nume medicament"));
                        m.elibereaza(citesteNumar("Cantitate"));
                        System.out.println(m.descriere());
                        break;
                    case "13":
                        clinica.adaugaMedicament(
                                new Medicament(citeste("Nume medicament"), citesteNumar("Stoc")));
                        System.out.println("Adaugat");
                        break;
                    case "0": return;
                    default: System.out.println("Optiune invalida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Eroare: trebuie un numar");
            } catch (DateTimeParseException e) {
                System.out.println("Eroare: data trebuie sa fie de forma 2027-01-10 10:00");
            } catch (IllegalArgumentException | IntervalOcupatException
                     | StocInsuficientException e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }
    }

    private void adaugaAnimal() {
        String id = citeste("ID animal");
        String nume = citeste("Nume animal");
        if (id.isEmpty() || nume.isEmpty()) {
            throw new IllegalArgumentException("ID-ul si numele sunt obligatorii");
        }
        int varsta = citesteNumar("Varsta");
        if (varsta < 0) {
            throw new IllegalArgumentException("Varsta nu poate fi negativa");
        }
        Proprietar p = new Proprietar("P-" + id, citeste("Nume proprietar"), citeste("Telefon"));

        String specie = citeste("Specie (1.Caine 2.Pisica 3.Pasare)");
        Animal animal;
        switch (specie) {
            case "1":
                animal = new Caine(id, nume, varsta, p, citeste("Rasa"));
                break;
            case "2":
                animal = new Pisica(id, nume, varsta, p,
                        citeste("De interior? (da/nu)").equalsIgnoreCase("da"));
                break;
            case "3":
                animal = new Pasare(id, nume, varsta, p,
                        citeste("Zboara? (da/nu)").equalsIgnoreCase("da"));
                break;
            default:
                throw new IllegalArgumentException("Specie invalida");
        }
        clinica.adaugaAnimal(animal);
        System.out.println("Adaugat");
    }

    private void programeaza() throws IntervalOcupatException {
        Animal animal = clinica.gasesteAnimal(citeste("ID animal"));
        for (MedicVeterinar medic : clinica.getMedici()) {
            System.out.println(medic.getId() + ": " + medic.descriere());
        }
        MedicVeterinar medic = clinica.gasesteMedic(citeste("ID medic"));
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime start = LocalDateTime.parse(citeste("Data si ora (2027-01-10 10:00)"), format);
        Programare p = new Programare("PR" + (nrProgramari + 1), animal, medic,
                start, citesteNumar("Durata in minute"));
        clinica.adaugaProgramare(p);
        nrProgramari++;
        System.out.println("Salvat: " + p.descriere());
    }

    private void consultatie() {
        Programare p = clinica.gasesteProgramare(citeste("ID programare (ex. PR1)"));
        Consultatie c = new Consultatie(p, citeste("Diagnostic"));
        clinica.adaugaServiciu(p.getAnimal().getId(), c);
        System.out.println("Consultatie inregistrata");
    }

    private void vaccinare() {
        Animal animal = clinica.gasesteAnimal(citeste("ID animal"));
        String vaccin = citeste("Vaccin");
        int pret = citesteNumar("Pret vaccin (lei)");
        if (pret < 0) {
            throw new IllegalArgumentException("Pretul nu poate fi negativ");
        }
        clinica.adaugaServiciu(animal.getId(), new Vaccinare(animal, vaccin, pret));
        System.out.println("Vaccinare inregistrata");
    }

    private void afiseaza(List<Animal> lista) {
        if (lista.isEmpty()) {
            System.out.println("Niciun animal");
        }
        for (Animal a : lista) {
            System.out.println(a.getId() + ": " + a.descriere()
                    + " - " + a.getProprietar().descriere());
        }
    }

    private int citesteNumar(String eticheta) {
        return Integer.parseInt(citeste(eticheta));
    }

    private String citeste(String eticheta) {
        System.out.print(eticheta + ": ");
        return in.nextLine().trim();
    }
}