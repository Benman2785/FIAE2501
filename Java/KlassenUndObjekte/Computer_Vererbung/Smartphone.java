package Java.KlassenUndObjekte.Computer_Vererbung;

public class Smartphone extends Computer {
    private double akkuLaufzeit; // in h
    
    // Konstruktor
    public Smartphone(String CPU, String RAM, double akkuLaufzeit) {
        super(CPU, RAM);
        this.akkuLaufzeit = akkuLaufzeit;
    }
    // Getter und Setter
    public double getAkkuLaufzeit() {
        return akkuLaufzeit;
    }
    public void setAkkuLaufzeit(double akkuLaufzeit) {
        this.akkuLaufzeit = akkuLaufzeit;
    }
}