package model;
import exceptii.StocInsuficientException;
public class Medicament {
    private final String nume;
    private int stoc;

    public Medicament(String nume, int stoc) {
        if (nume == null || nume.isBlank() || stoc < 0) {
            throw new IllegalArgumentException("Medicament invalid");
        }
        this.nume = nume;
        this.stoc = stoc;
    }

    public String getNume() { return nume; }

    public void elibereaza(int cantitate) throws StocInsuficientException {
        if (cantitate <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie sa fie pozitiva");
        }
        if (cantitate > stoc) {
            throw new StocInsuficientException("Stoc insuficient pentru " + nume);
        }
        stoc -= cantitate;
    }

    public String descriere() {
        return nume + " - stoc: " + stoc;
    }
}