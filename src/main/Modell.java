package main;

public class Modell implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private Karakter karakter;

    public Modell() {
        this.karakter = null;
    }

    public Karakter getKarakter() {
        return karakter;
    }

    public void setKarakter(Karakter karakter) {
        this.karakter = karakter;
    }

    @Override
    public String toString() {
        if (karakter == null) {
            return "Nincs kiválasztott karakter!";
        }
        return karakter.toString();
    }
}
