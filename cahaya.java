/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal1.increment;

/**
 *
 * @author muzan
 */
public class cahaya {
    public static void main(String[] args) {
        double kecepatanCahaya = 300000; // km/s
        double jarakBumiBulan = 384400; // km
        double jarakBumiMatahari = 150000000; // km
        
        double waktuBulan = jarakBumiBulan / kecepatanCahaya;
        double waktuMatahari = jarakBumiMatahari / kecepatanCahaya;
        
        System.out.println("Waktu tempuh cahaya Ke Bulan = " + waktuBulan + " detik");
        System.out.println("Waktu tempuh cahaya ke Matahari = " + waktuMatahari + " detik");
        // TODO code application logic here
    }
    
}
