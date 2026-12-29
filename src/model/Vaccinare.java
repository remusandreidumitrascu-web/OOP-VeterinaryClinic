package model;

public class Vaccinare implements Facturabil {
    private final Animal animal;
    private String vaccin;
    private double pretVaccin;

    public Vaccinare(Animal animal, String vaccin, double pretVaccin) {
        this.animal = animal;
        this.vaccin = vaccin;
        this.pretVaccin = pretVaccin;
    }

    @Override
    public double calculeazaCost() {
        return pretVaccin + 50;   // vaccin + manopera
    }

    @Override
    public String getDenumire() {
        return "Vaccin " + vaccin + " pentru " + animal.getNume();
    }
}