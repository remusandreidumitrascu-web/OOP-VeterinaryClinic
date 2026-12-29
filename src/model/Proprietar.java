package model;

public class Proprietar {
    private final String id;
    private String nume;
    private String telefon;

    public Proprietar(String id, String nume, String telefon) {
        if (nume == null || nume.isBlank()) {
            throw new IllegalArgumentException("Numele proprietarului este obligatoriu");
        }
        if (telefon == null || !telefon.matches("\\d{10}")) {
            throw new IllegalArgumentException("Telefonul trebuie sa aiba 10 cifre");
        }
        this.id = id;
        this.nume = nume;
        this.telefon = telefon;
    }

    public String getId() { return id; }
    public String getNume() { return nume; }
    public String getTelefon() { return telefon; }

    public String descriere() {
        return nume + " (" + telefon + ")";
    }
}