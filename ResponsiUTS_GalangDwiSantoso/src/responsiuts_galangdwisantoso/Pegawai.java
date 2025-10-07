/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package responsiuts_galangdwisantoso;

// pegawai
abstract class Pegawai {
    private String namaPegawai;
    private String gaji;

    public Pegawai(String namaPegawai, String gaji) {
        this.namaPegawai = namaPegawai;
        this.gaji = gaji;
    }

    abstract String tampilkanInfo();

    public void setNamaPegawai(String namaPegawai) {
        this.namaPegawai = namaPegawai;
    }
    public String getNamaPegawai() {
        return this.namaPegawai;
    }
    public void setGaji(String gaji) {
        this.gaji = gaji;
    }
    public String getGaji() {
        return this.gaji;
    }
}

// turunan pegawai
class PegawaiTetap extends Pegawai {
    private String tunjangan;

    public PegawaiTetap(String namaPegawai, String gaji, String tunjangan) {
        super(namaPegawai, gaji);
        this.tunjangan = tunjangan;
    }

    public void setTunjangan(String tunjangan) {
        this.tunjangan = tunjangan;
    }
    public String getTunjangan() {
        return this.tunjangan;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama Pegawai    : " + getNamaPegawai() + "\nGaji            : " + getGaji() + "\nTunjangan       : " + tunjangan;
    }
}

class PegawaiKontrak extends Pegawai {
    private String lamaKontrak;

    public PegawaiKontrak(String namaPegawai, String gaji, String lamaKontrak) {
        super(namaPegawai, gaji);
        this.lamaKontrak = lamaKontrak;
    }

    public void setLamaKontrak(String lamaKontrak) {
        this.lamaKontrak = lamaKontrak;
    }
    public String getLamaKontrak() {
        return this.lamaKontrak;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama Pegawai    : " + getNamaPegawai() + "\nGaji    : " + getGaji() + "\nLama Kontrak   : " + lamaKontrak;
    }
}
