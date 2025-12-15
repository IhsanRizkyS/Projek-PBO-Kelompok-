package Toko_retail;

public class Makanan extends Produk {

    public Makanan(String nama, double harga, String kode) {
        super(nama, harga, "MKN-" + kode);
    }

    @Override
    public String getKategori() {
        return "Makanan";
    }

    @Override
    public double hitungSubtotal(int qty) {
        return harga * qty; 
    }
}