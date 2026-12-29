package model;

import java.time.LocalDateTime;

public class Programare {
    private final String id;
    private final Animal animal;
    private final MedicVeterinar medic;
    private final LocalDateTime start;
    private final int durataMinute;

    public Programare(String id, Animal animal, MedicVeterinar medic,
                      LocalDateTime start, int durataMinute) {
        if (durataMinute <= 0) {
            throw new IllegalArgumentException("Durata trebuie sa fie pozitiva");
        }
        this.id = id;
        this.animal = animal;
        this.medic = medic;
        this.start = start;
        this.durataMinute = durataMinute;
    }

    public String getId() { return id; }
    public Animal getAnimal() { return animal; }
    public LocalDateTime getStart() { return start; }

    public LocalDateTime getSfarsit() {
        return start.plusMinutes(durataMinute);
    }

    public boolean seSuprapune(Programare alta) {
        return medic.getId().equals(alta.medic.getId())
                && start.isBefore(alta.getSfarsit())
                && alta.start.isBefore(getSfarsit());
    }

    public String descriere() {
        return id + ": " + start.toLocalDate() + " " + start.toLocalTime()
                + " - " + animal.getNume() + " la " + medic.getNume();
    }
}