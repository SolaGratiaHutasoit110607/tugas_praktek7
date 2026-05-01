// File: Main.java
public class Main {
    public static void main(String[] args) {
        StudentRegistration regis = new StudentRegistration();

        // Uji coba pertama: Skenario Sukses (Nama: Sola Hutasoit, Umur: 20)
        try {
            System.out.println("Uji Coba 1: Pendaftaran Normal");
            regis.register("Sola Hutasoit", 20);
        } catch (InvalidNameException | InvalidAgeException e) {
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------------------");

        // Uji coba kedua: Skenario Nama Kosong
        try {
            System.out.println("Uji Coba 2: Nama Kosong");
            regis.register("", 20);
        } catch (InvalidNameException e) {
            // Memberikan pesan error jika nama kosong
            System.err.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------------------");

        // Uji coba ketiga: Skenario Umur di bawah 16 (Menggunakan nama Sola Hutasoit)
        try {
            System.out.println("Uji Coba 3: Umur di bawah 16");
            regis.register("Sola Hutasoit", 15);
        } catch (InvalidNameException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            // Memberikan pesan error karena umur 15 tidak memenuhi syarat
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------------------");
    }
}