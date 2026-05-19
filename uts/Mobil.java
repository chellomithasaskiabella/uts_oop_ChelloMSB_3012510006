public class Mobil extends Kendaraan{
    private int jumlahKursi;
    private String transmisi;

    public Mobil(String nama, double harga, int  stok, String kondisi, int jumlahKursi, String trasmisi) {
        super(nama, harga, stok, kondisi);
        this.jumlahKursi = jumlahKursi;
        this.transmisi = transmisi;
    }

    @Override
    public double hitungTotalBayar(int jumlah) {
        return hitungTotalHarga(jumlah);
    }

    @Override
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("Jumlah Kursi" + jumlahKursi);
        System.out.println("Transmisi Manual or Metic" + transmisi);
    }
}
