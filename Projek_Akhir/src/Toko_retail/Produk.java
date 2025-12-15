package Toko_retail;

public abstract class Produk {
    protected String nama;
    protected double harga;
    protected String kode;

    public Produk(String nama, double harga, String kode) {
        this.nama = nama;
        this.harga = harga;
        this.kode = kode;
    }

    public abstract String getKategori();

    public abstract double hitungSubtotal(int qty);

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKode() {
        return kode;
    }

    public String getInfoProduk() {
        return String.format("%s - Rp %,.0f", nama, harga);
    }
}