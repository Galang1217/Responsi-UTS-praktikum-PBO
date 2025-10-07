/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package responsiuts_galangdwisantoso;

public class Main {
    public static void main(String[] args) { 
        // 1. Output Produk Elektronik
        System.out.println("1. Output Produk");
        Produk elektronik = new Elektronik("Laptop", 5000000, 5);
        System.out.println(elektronik.tampilkanInfo());
        System.out.println();

        // 2. Output Pegawai Tetap
        System.out.println("2. Output Pegawai Tetap");
        Pegawai pegawaiTetap = new PegawaiTetap("Siswoyo", "5000000", "1000000");
        System.out.println(pegawaiTetap.tampilkanInfo());
        System.out.println();

        // 3. Output Polimorfisme Produk dan Pegawai
        System.out.println("3. Output Polimorfisme");
        Produk snack = new Makanan("Nabati", 2000, "2023-10-01");
        System.out.println(snack.tampilkanInfo());
        System.out.println();

        Pegawai pegawaiKontrak = new PegawaiKontrak("Perdi", "3000000", "1 bulan");
        System.out.println(pegawaiKontrak.tampilkanInfo());
    }
}