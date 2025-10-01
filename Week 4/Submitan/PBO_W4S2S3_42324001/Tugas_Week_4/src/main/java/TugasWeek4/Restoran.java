/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package TugasWeek4;

import java.util.ArrayList;

/**
 *
 * @author oktov
 */
public class Restoran implements IRestoran {

    private int TahunBerdiri, JumlahMeja, JlhPegawai;
    private String NamaRestoran, Alamat, JenisMakanan, NoTelp;
    private ArrayList<String> daftarMenu;
    private boolean sedangBuka;
    private double Rating;

    public Restoran() {
    }

    @Override
    public void setTahunBerdiri(int value) {
        this.TahunBerdiri = value;
    }

    @Override
    public void setJumlahMeja(int value) {
        this.JumlahMeja = value;
    }

    @Override
    public void setJlhPegawai(int value) {
        this.JlhPegawai = value;
    }

    @Override
    public void setNamaRestoran(String value) {
        this.NamaRestoran = value;
    }

    @Override
    public void setAlamat(String value) {
        this.Alamat = value;
    }

    @Override
    public void setJenisMakanan(String value) {
        this.JenisMakanan = value;
    }

    @Override
    public void setDaftarMenu(ArrayList<String> value) {
        this.daftarMenu = value;
    }

    @Override
    public void setSedangBuka(boolean value) {
        this.sedangBuka = value;
    }

    @Override
    public void setRating(double value) {
        this.Rating = value;
    }

    @Override
    public void setNoTelp(String value) {
        this.NoTelp = value;
    }

// method getter
    public String getNamaRestoran() {
        return this.NamaRestoran;
    }

    public String getAlamat() {
        return this.Alamat;
    }

    public double getRating() {
        return this.Rating;
    }

    public boolean isSedangBuka() {
        return this.sedangBuka;
    }

    public String getNoTelp() {
        return this.NoTelp;
    }

    public int getTahunBerdiri() {
        return this.TahunBerdiri;
    }

    public String getJenisMakanan() {
        return this.JenisMakanan;
    }

    public int getJumlahMeja() {
        return this.JumlahMeja;
    }

    public int getJlhPegawai() {
        return this.JlhPegawai;
    }

    public ArrayList<String> getDaftarMenu() {
        return this.daftarMenu;
    }

    public void cetakInformasi() {
        System.out.println("|Nama    :" + getNamaRestoran());
        System.out.println("|Alamat  :" + getAlamat());
        System.out.println("|Tahun Berdiri :" + getTahunBerdiri());
        System.out.println("|Jenis Makanan:" + getJenisMakanan());
        System.out.println("|Jumlah Meja:" + getJumlahMeja());
        System.out.println("|Status  :" + (isSedangBuka() ? "Buka" : "Tutup"));
        System.out.println("|Rating :" + getRating());
        System.out.println("|Daftar Menu :" + getDaftarMenu());
        System.out.println("|No Telp  :" + getNoTelp());
    }
}
