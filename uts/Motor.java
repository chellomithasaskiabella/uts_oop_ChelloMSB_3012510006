public class Motor extends Kendaraan{
    private String jenisMotor;
    private String transmisi;

    public Motor(String nama, double harga, int  stok, String kondisi, String trasmisi) {
        super(nama, harga, stok, kondisi);
        this.jenisMotor = jenisMotor;
        this.transmisi = transmisi;
    }

    @Override
    public double hitungTotalBayar(int jumlah) {
        return hitungTotalHarga(jumlah);
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Jenis Motor Matic or Sport" + jenisMotor);
    }

    
}