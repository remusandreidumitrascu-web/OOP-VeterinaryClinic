package model;

public class Consultatie implements Facturabil {
    private final Programare programare;
    private String diagnostic;

    public Consultatie(Programare programare, String diagnostic) {
        this.programare = programare;
        this.diagnostic = diagnostic;
    }

    @Override
    public double calculeazaCost() {
        return 150;
    }

    @Override
    public String getDenumire() {
        return "Consultatie: " + diagnostic;
    }
}