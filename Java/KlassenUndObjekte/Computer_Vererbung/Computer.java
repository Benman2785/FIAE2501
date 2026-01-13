package Java.KlassenUndObjekte.Computer_Vererbung;

public class Computer {
    private String CPU;
    private String RAM;

    // Konstruktor
    public Computer(String CPU, String RAM) {
        this.CPU = CPU;
        this.RAM = RAM;
    }
    // Getter und Setter
    public String getCPU() {
        return CPU;
    }
    public void setCPU(String CPU) {
        this.CPU = CPU;
    }
    public String getRAM() {
        return RAM;
    }
    public void setRAM(String RAM) {
        this.RAM = RAM;
    }
}