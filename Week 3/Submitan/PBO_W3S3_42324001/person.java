/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package W03S02;

/**
 *
 * @author oktov
 */
import java.util.Scanner;

public class person {
    
    public static void main(String[] args){
        String nama, alamat;
        int usia;
        
        System.out.print("Masukkan nama: "); nama = new Scanner (System.in).nextLine();
        System.out.print("Masukkan Usia: "); usia = Integer.valueOf(new Scanner(System.in).nextLine());
        System.out.print("Alamat: ");
        alamat = new Scanner(System.in).nextLine();
        
        System.out.println("===============================================\n");
        
        manusia objManusia = new manusia(nama, alamat, usia);
        objManusia.cetakInformasi();  //INVOKE PROSEDUR MELALUI OBJEK yang telah dibuat
    }
    
}
