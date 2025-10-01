/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package W03S02;

import java.util.Scanner;


/**
 *
 * @author oktov
 */
public class Person2 {
    public static void main(String args[]){
        String nama, alamat;
        int usia;
        
        System.out.print("Masukkan nama: ");
        nama = new Scanner(System.in).nextLine();
        System.out.print("Masukkan usia: ");
        usia = Integer.valueOf(new Scanner(System.in).nextLine());
        System.out.print("Alamat: ");
        alamat = new Scanner(System.in).nextLine();
        System.out.println("=======================\n");
        
        // instalasi sebuah objek dari kelas manusia
        manusia_SetterGetter objManusia2 = new manusia_SetterGetter();
        objManusia2.setNama(nama);
        objManusia2.setUsia(usia);
        objManusia2.setAlamat(alamat);
        
        // invoking cetak informasi method
        objManusia2.cetakInformasi(objManusia2);
    }
    
}
