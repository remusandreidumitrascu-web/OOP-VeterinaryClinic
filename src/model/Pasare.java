package model;

public class Pasare extends Animal {
    private boolean poateZbura;

    public Pasare(String id, String nume, int varsta, Proprietar proprietar, boolean poateZbura) {
        super(id, nume, varsta, proprietar);
        this.poateZbura = poateZbura;
    }

    @Override
    public String getSpecie() {
        return "Pasare";
    }

    @Override
    public String descriere() {
        String zbor = poateZbura ? "zboara" : "nu zboara";
        return super.descriere() + ", " + zbor;
    }
}