/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasWeek4;

import TugasWeek4.Restoran;

/**
 *
 * @author oktov
 */
public class resto extends Restoran {

    @Override
    public void cetakInformasi() {
        System.out.println("=================================");
        System.out.println("====== INFORMASI RESTORAN =======");
        System.out.println("===========================");

        // untuk manggil method cetak informasi
        super.cetakInformasi();
        System.out.println("=================================");
    }
}