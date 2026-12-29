package service;
import exceptii.IntervalOcupatException;
import model.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Clinica {
    private final Map<String, Animal> animale = new LinkedHashMap<>();
    private final Map<String, MedicVeterinar> medici = new LinkedHashMap<>();
    private final Map<String, Medicament> medicamente = new LinkedHashMap<>();
    private final Map<String, List<Facturabil>> servicii = new LinkedHashMap<>();
    private final List<Programare> programari = new ArrayList<>();

    public Clinica() {
        medici.put("M1", new MedicVeterinar("M1", "Dan Ionescu", "chirurgie"));
        medici.put("M2", new MedicVeterinar("M2", "Maria Popa", "medicina interna"));
        adaugaMedicament(new Medicament("Amoxicilina", 5));
    }

    public void adaugaAnimal(Animal animal) {
        if (animale.containsKey(animal.getId())) {
            throw new IllegalArgumentException("Exista deja un animal cu acest ID");
        }
        animale.put(animal.getId(), animal);
    }

    public Animal gasesteAnimal(String id) {
        Animal animal = animale.get(id);
        if (animal == null) {
            throw new IllegalArgumentException("Nu exista animal cu ID-ul " + id);
        }
        return animal;
    }

    public boolean stergeAnimal(String id) {
        programari.removeIf(p -> p.getAnimal().getId().equals(id));
        servicii.remove(id);
        return animale.remove(id) != null;
    }

    public List<Animal> getAnimale() {
        return new ArrayList<>(animale.values());
    }

    public List<Animal> cautaAnimal(String nume) {
        List<Animal> rezultate = new ArrayList<>();
        for (Animal animal : animale.values()) {
            if (animal.getNume().equalsIgnoreCase(nume)) {
                rezultate.add(animal);
            }
        }
        return rezultate;
    }

    // supraincarcare: cautare dupa nume si specie
    public List<Animal> cautaAnimal(String nume, String specie) {
        List<Animal> rezultate = cautaAnimal(nume);
        rezultate.removeIf(a -> !a.getSpecie().equalsIgnoreCase(specie));
        return rezultate;
    }

    public MedicVeterinar gasesteMedic(String id) {
        MedicVeterinar medic = medici.get(id);
        if (medic == null) {
            throw new IllegalArgumentException("Nu exista medic cu ID-ul " + id);
        }
        return medic;
    }

    public List<MedicVeterinar> getMedici() {
        return new ArrayList<>(medici.values());
    }

    public void adaugaProgramare(Programare noua) throws IntervalOcupatException {
        for (Programare existenta : programari) {
            if (existenta.seSuprapune(noua)) {
                throw new IntervalOcupatException("Medicul este ocupat in acel interval");
            }
        }
        programari.add(noua);
    }

    public Programare gasesteProgramare(String id) {
        for (Programare p : programari) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Nu exista programarea " + id);
    }

    // sortare cronologica
    public List<Programare> getProgramari() {
        List<Programare> sortate = new ArrayList<>(programari);
        sortate.sort(Comparator.comparing(Programare::getStart));
        return sortate;
    }

    public void adaugaServiciu(String idAnimal, Facturabil serviciu) {
        servicii.computeIfAbsent(idAnimal, k -> new ArrayList<>()).add(serviciu);
    }

    public Factura emiteFactura(String numar, String idAnimal) {
        Animal animal = gasesteAnimal(idAnimal);
        if (!servicii.containsKey(idAnimal)) {
            throw new IllegalArgumentException("Nu exista servicii de facturat");
        }
        Factura factura = new Factura(numar, animal.getProprietar());
        for (Facturabil serviciu : servicii.remove(idAnimal)) {
            factura.adaugaServiciu(serviciu);
        }
        return factura;
    }

    public void adaugaMedicament(Medicament m) {
        if (medicamente.containsKey(m.getNume().toLowerCase())) {
            throw new IllegalArgumentException("Medicamentul exista deja");
        }
        medicamente.put(m.getNume().toLowerCase(), m);
    }

    public Medicament gasesteMedicament(String nume) {
        Medicament m = medicamente.get(nume.toLowerCase());
        if (m == null) {
            throw new IllegalArgumentException("Nu exista medicamentul " + nume);
        }
        return m;
    }

    public List<Medicament> getMedicamente() {
        return new ArrayList<>(medicamente.values());
    }
}