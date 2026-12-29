package model;

public abstract class Animal {
    private final String id;
    private String nume;
    private int varsta;
    private Proprietar proprietar;

    public Animal(String id, String nume, int varsta, Proprietar proprietar) {
        this.id = id;
        this.nume = nume;
        this.varsta = varsta;
        this.proprietar = proprietar;
    }

    public String getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }

    public Proprietar getProprietar() {
        return proprietar;
    }

    public abstract String getSpecie();

    public String descriere() {
        return getSpecie() + " " + nume + ", " + varsta + " ani";
    }
    public void setNume(String nume) {
        if (nume == null || nume.isBlank()) {
            throw new IllegalArgumentException("Numele este obligatoriu");
        }
        this.nume = nume;
    }
}