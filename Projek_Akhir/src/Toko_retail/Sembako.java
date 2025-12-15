package Toko_retail;

public class Sembako extends Produk {

    public Sembako(String nama, double harga, String kode) {
        super(nama, harga, "SMB-" + kode);
    }

    @Override
    public String getKategori() {
        return "Sembako";
    }

    @Override
    public double hitungSubtotal(int qty) {
        return harga * qty + (harga * 0.12);
    }
}