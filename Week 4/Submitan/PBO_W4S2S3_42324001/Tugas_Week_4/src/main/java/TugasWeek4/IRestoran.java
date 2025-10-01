/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package TugasWeek4;

import java.util.ArrayList;

/**
 *
 * @author oktov
 */
public interface IRestoran {
    void setNamaRestoran(String value);
    void setAlamat(String value);
    void setTahunBerdiri(int value);
    void setJenisMakanan(String value);
    void setJumlahMeja(int value);
    void setSedangBuka(boolean value);
    void setRating(double value);
    void setJlhPegawai(int value);
    void setDaftarMenu(ArrayList<String> value);
    void setNoTelp(String value);
}
