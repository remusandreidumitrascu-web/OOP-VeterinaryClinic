package model;

import java.util.ArrayList;
import java.util.List;

public class Factura {
    private final String numar;
    private final Proprietar proprietar;
    private final List<Facturabil> servicii = new ArrayList<>();

    public Factura(String numar, Proprietar proprietar) {
        this.numar = numar;
        this.proprietar = proprietar;
    }

    public void adaugaServiciu(Facturabil serviciu) {
        servicii.add(serviciu);
    }

    public double calculeazaTotal() {
        double total = 0;
        for (Facturabil serviciu : servicii) {
            total += serviciu.calculeazaCost();
        }
        return total;
    }

    public String descriere() {
        String text = "Factura " + numar + " - " + proprietar.getNume();
        for (Facturabil serviciu : servicii) {
            text += "\n  " + serviciu.getDenumire() + ": " + serviciu.calculeazaCost() + " lei";
        }
        return text + "\n  Total: " + calculeazaTotal() + " lei";
    }
}