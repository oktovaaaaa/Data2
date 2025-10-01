/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasWeek4;

import java.util.ArrayList;



/**
 *
 * @author oktov
 */

/*

4. Lakukan penerapan konsep inheritance, encapsulation, interface pada tugas proyek
yang telah anda bangun pada week 2. 



5. Berikan rincian dan analisa inheritance, encapsulation, interface dari proyek anda.
Buatlah laporan anda dalam bentuk softcopy.

Untuk pertama saya jelaskan interface di file IRestoran.java ini adalah interface yang dimana interface itu ibarat kontrak karena kelas yang 
mengimplementasikannya wajib menggunakan semua method yang ada pada interface karena ini berbeda dengan inheritance yang dimana inheritance tidak wajib
menggunakan properti atau methodnya.

isi dari file interface nya adalah method dan untuk kelas anakannyasaya buat hanya 1  jadi method set nya saya masukkan semua karena anak nya hanya 1 dan suah pasti 
menggunakan semua methodnya dan di program ini anak class nya yaitu restoran SBB yang di depan del.
lalu class restoran mengimplementasikan clas IRestoran karena itu adalah kata kunci untuk interface.
Override untuk mengaanti method dari kelas induk di kelas anak dan this gunanya untuk merujuk pada objek saat ini  lalu akan mereturn nilai 
ke setiap properti atau atribut dan pada kelas induk Restoran.java disinilah saya menyimpan nilainya dan nilainya akan dipanggil dengan menggunakan \
syntax "super". method cetak informasi lalu akan ditampilkan seperti pada syntax yang ada di kelas anak dengan memanggil method cetak informasi dari Restoran.java atu
kelas induk.

*/



public class main {
    
    
    public static void main(String[] args){
        
        resto  restoSBB = new resto();
        
//        method setter untuk ngisi data
        restoSBB.setNamaRestoran("Restoran SBB it Del");
        restoSBB.setAlamat("Jl Sitoluama Bypass");
        restoSBB.setTahunBerdiri(2001);
        restoSBB.setJenisMakanan("Makanan berat");
        restoSBB.setJumlahMeja(20);
        restoSBB.setSedangBuka(true);
        restoSBB.setRating(4.9);
        restoSBB.setJlhPegawai(5);
        ArrayList<String> menuRestoran = new  ArrayList<>();
        menuRestoran.add("Mie ayam");
        menuRestoran.add("Indomie");
        restoSBB.setDaftarMenu(menuRestoran);
        restoSBB.setNoTelp("0881 0808 1110");
        
        restoSBB.setSedangBuka(true);
        
        
        restoSBB.cetakInformasi();
    }
}
