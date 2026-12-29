package model;

public class Pisica extends Animal {
    private boolean deInterior;

    public Pisica(String id, String nume, int varsta, Proprietar proprietar, boolean deInterior) {
        super(id, nume, varsta, proprietar);
        this.deInterior = deInterior;
    }

    @Override
    public String getSpecie() {
        return "Pisica";
    }

    @Override
    public String descriere() {
        String tip = deInterior ? "de interior" : "de exterior";
        return super.descriere() + ", " + tip;
    }
}