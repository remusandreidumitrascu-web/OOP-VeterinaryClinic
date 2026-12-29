package model;

public class MedicVeterinar {
    private final String id;
    private String nume;
    private String specializare;

    public MedicVeterinar(String id, String nume, String specializare) {
        this.id = id;
        this.nume = nume;
        this.specializare = specializare;
    }

    public String getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String descriere() {
        return "Dr. " + nume + " - " + specializare;
    }
}