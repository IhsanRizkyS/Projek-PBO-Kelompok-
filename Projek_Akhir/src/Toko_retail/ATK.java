package Toko_retail;

public class ATK extends Produk {

    public ATK(String nama, double harga, String kode) {
        super(nama, harga, "ATK-" + kode );
    }

    @Override
    public String getKategori() {
        return "ATK";
    }

    @Override
    public double hitungSubtotal(int qty) {
        return harga * qty + (harga * 0.95); 
    }
}