public class Main {
    
    public static void main(String[] args) {
        Kendaraan m1 = new Mobil("Toyota", 75000, 8, "Aman", 8, "Manual");
        Kendaraan m2 = new Motor("Yamaha", 100000, 6, "Aman", "Metic");
        Kasir k = new Kasir ("Zafran");
    
        m1.tampilInfo();
        k.transaksi(m1, 1); //polymorphism

        System.out.println();
        System.out.println();
        
        m2.tampilInfo();
        k.transaksi(m2, 6);

    }

}

//penerapan encapsulation
//penerapan inharitance
//penerapan abstraction : saya mengunakannya di bagian 
//gggg
//penerapan polymorphism : saya mengunakannya di bagian main