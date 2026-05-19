public class Kasir {

    private String namaKasir;

    public Kasir (String namaKasir){
        this.namaKasir = namaKasir;
    }
    
    public void transaksi(Kendaraan m, int jumlah) {
        double hargaAkhir = 0.0;

        if(jumlah > m.getStok()) {
            System.out.println("Out Of Stock");
        } else {
            hargaAkhir = m.hitungTotalBayar(jumlah);
            m.setStok(jumlah);
        }

        //Syarat polymorphism
        System.out.println("=====SORUM INDAH=====");
        System.out.println("Nama Kasir :" + namaKasir);
        System.out.println("Jumlah Sewa Unit :" + jumlah);
        System.out.println("Total Harga :" + hargaAkhir);
        System.out.println("Sisa Stok :" + m.getStok());
    }
}