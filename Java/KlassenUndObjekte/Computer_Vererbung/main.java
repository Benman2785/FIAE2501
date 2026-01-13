package Java.KlassenUndObjekte.Computer_Vererbung;

public class main {
    public static void main(String[] args) {
        Computer meinComputer = new Computer("AMD Ryzen 7 5800X3D", "32GB DDR4-3200CL14");
        Laptop meinLaptop = new Laptop("AMD Ryzen 7 5800U", "16GB DDR4-3200CL16", 2.33);
        Smartphone meinSmartphone = new Smartphone("Snapdragon 888", "8GB", 24);

        System.out.println("Desktop CPU: " + meinComputer.getCPU());
        System.out.println("Desktop RAM: " + meinComputer.getRAM());

        System.out.println("Laptop CPU: " + meinLaptop.getCPU());
        System.out.println("Laptop RAM: " + meinLaptop.getRAM());
        System.out.println("Laptop Gewicht: " + meinLaptop.getGewicht() + " kg");

        System.out.println("Smartphone CPU: " + meinSmartphone.getCPU());
        System.out.println("Smartphone RAM: " + meinSmartphone.getRAM());
        System.out.println("Smartphone Akku Laufzeit: " + meinSmartphone.getAkkuLaufzeit() + " h");
    }
}
