public abstract class Kendaraan {

    private String nama;
    private double harga;
     private int stok;
    private String kondisi;

    public Kendaraan(String nama, double harga, int  stok, String kondisi){
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.kondisi = kondisi;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int jumlah) {
        stok = stok - jumlah;
    }

    public void tampilInfo(){
        System.out.println("Nama" + nama);
        System.out.println("Harga Sewa :" + harga + "Per Hari");
        System.out.println("Stok : " + stok);
        System.out.println("Kondisi : " + kondisi);
    }

        public double hitungTotalHarga(int jumlah) {
        return jumlah * harga;
    }

    public abstract double hitungTotalBayar(int jumlah);
}