/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package W03S02;

/**
 *
 * @author oktov
 */
public class manusia {

    String nama, alamat;
    int usia;

    public manusia() {} //konstruktor 

    //konstruktor dengan parameter 
    public manusia(String nama, String alamat, int usia) {
        this.nama = nama;
        this.alamat = alamat;
        this.usia = usia;
    }

    protected void cetakInformasi() {
        System.out.println("Nama:\t" + nama);
        System.out.println("Usia:\t" + usia);
        System.out.println("Alamat:\t" + alamat);

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        manusia m1 = new manusia("Okto", "Medan", 20);
        m1.cetakInformasi();
    }

}
