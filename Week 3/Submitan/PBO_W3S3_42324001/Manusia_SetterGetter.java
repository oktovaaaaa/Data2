/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package W03S02;

/**
 *
 * @author oktov
 */
public class manusia_SetterGetter {

    private String nama, alamat;
    private int usia;

    //constructor oublic
    manusia_SetterGetter() {
    }

    public void setNama(String value) {
        nama = value;
    }

    public void setAlamat(String value) {
        alamat = value;
    }
    
    public void setUsia(int value){
        usia = value;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getUsia() {
        return usia;
    }

    protected void cetakInformasi(manusia_SetterGetter p) {
        System.out.println("Nama:\t" + ((manusia_SetterGetter) p).nama);
        System.out.println("Usia:\t" + ((manusia_SetterGetter) p).usia);
        System.out.println("Alamat:\t" + ((manusia_SetterGetter) p).alamat);
    }

    // method mian internal
    public static void main(String[] args) {
        manusia_SetterGetter orang = new manusia_SetterGetter();
        orang.setNama("Okto");
        orang.setUsia(18);
        orang.setAlamat("Balige");

        orang.cetakInformasi(orang);

    }

}
