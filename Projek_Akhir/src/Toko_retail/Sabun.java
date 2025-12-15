package Toko_retail;

public class Sabun extends Produk {
    
    public Sabun(String nama, double harga, String kode) {
        super(nama, harga, "SBN-" + kode);
    }
    
    @Override
    public String getKategori() {
        return "Sabun";
    }
    
    
     @Override
    public double hitungSubtotal(int qty) {
        return harga * qty; // makanan tanpa pajak
    }
}