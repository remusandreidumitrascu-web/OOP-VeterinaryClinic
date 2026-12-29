package model;

public class Caine extends Animal {
    private String rasa;

    public Caine(String id, String nume, int varsta, Proprietar proprietar, String rasa) {
        super(id, nume, varsta, proprietar);
        this.rasa = rasa;
    }

    @Override
    public String getSpecie() {
        return "Caine";
    }

    @Override
    public String descriere() {
        return super.descriere() + ", rasa " + rasa;
    }
}