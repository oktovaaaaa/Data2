/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package W03S02;

/**
 *
 * @author oktov
 */
//public class inheritance_manusia {
//    
//}
class Manusia {

    String nama;
    int umur;

    //constructor manusia
    public Manusia(String nama, int umur) {
        // Menggunakan 'this' untuk merujuk ke atribut kelas
        this.nama = nama;
        this.umur = umur;
        System.out.println("Constructor manusia dipanggil untuk: " + nama);
    }

    public void perkenalan() {
        System.out.println("Halo, nama saya " + nama + ", umur " + umur + " tahun.");

    }
}

// kelas turunan (Child Class)
class Mahasiswa extends Manusia {

    String nim;

// constructor mahasiswa
    public Mahasiswa(String nama, int umur, String nim) {
// memanggil constructor dari kelas induk 
        super(nama, umur);
        // Menggunakan 'this' untuk merujuk ke atribut kelas
        this.nim = nim;
        System.out.println("Consturctor Mahasiswa dipanggil dengan NIM" + nim);
    }

// override method
    @Override
    public void perkenalan() {
        System.out.println("Halo, saya " + nama + ",umur " + umur + " tahun , dan NIM saya " + nim + ".");
    }
}

// main class
public class inheritance_manusia{
    public static void main(String[]args){
        Manusia orang = new Manusia("Okto", 100);
        orang.perkenalan();
        
        System.out.println("==========");
        
        Mahasiswa mhs = new Mahasiswa("Popo", 90, "42324001");
        mhs.perkenalan();
    }
}