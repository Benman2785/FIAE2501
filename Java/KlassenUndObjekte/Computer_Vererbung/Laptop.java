package Java.KlassenUndObjekte.Computer_Vererbung;

public class Laptop extends Computer {
    private double gewicht; // in kg
    
    // Konstruktor
    public Laptop(String CPU, String RAM, double gewicht) {
        super(CPU, RAM);
        this.gewicht = gewicht;
    }
    // Getter und Setter
    public double getGewicht() {
        return gewicht;
    }
    public void setGewicht(double gewicht) {
        this.gewicht = gewicht;
    }
}