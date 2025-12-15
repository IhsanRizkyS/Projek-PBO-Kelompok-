package Toko_retail;

public class Minuman extends Produk {

    public Minuman(String nama, double harga, String kode) {
        super(nama, harga, "MNM-" + kode);
    }

    @Override
    public String getKategori() {
        return "Minuman";
    }

    @Override
    public double hitungSubtotal(int qty) {
        return harga * qty; 
    }
}
