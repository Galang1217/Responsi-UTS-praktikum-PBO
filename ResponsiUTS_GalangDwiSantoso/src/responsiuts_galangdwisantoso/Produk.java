/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package responsiuts_galangdwisantoso;

// produk
abstract class Produk {
    private String namaProduk;
    private double harga;

    public Produk(String namaProduk, double harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    abstract String tampilkanInfo();

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }
    public String getNamaProduk() {
        return this.namaProduk;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }
    public double getHarga() {
        return this.harga;
    }
}

// turunan produk
class Elektronik extends Produk {
    private int garansi;

    public Elektronik(String namaProduk, double harga, int garansi) {
        super(namaProduk, harga);
        this.garansi = garansi;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }
    public int getGaransi() {
        return this.garansi;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama Produk     : " + getNamaProduk() + "\nHarga           : " + getHarga() + "\nGaransi         : " + garansi + " tahun";
    }
}

class Makanan extends Produk {
    private String tanggalKadaluarsa;

    public Makanan(String namaProduk, double harga, String tanggalKadaluarsa) {
        super(namaProduk, harga);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }

    public void setTanggalKadaluarsa(String tanggalKadaluarsa) {
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }
    public String getTanggalKadaluarsa() {
        return this.tanggalKadaluarsa;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama Produk     : " + getNamaProduk() + "\nHarga    : " + getHarga() + "\nTanggal Kadaluarsa    : " + tanggalKadaluarsa;
    }
}


