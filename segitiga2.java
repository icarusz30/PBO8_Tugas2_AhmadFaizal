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
public class segitiga2 {
    public static void main(String[] args) {
        double a = 5;
        double b = 7;
        
        double c = Math.sqrt((a * a) + (b * b));
        double keliling = a + b + c;
        
        System.out.println("Sisi miring (c) = " + c);
        System.out.println("Keliling segitiga = " + keliling);
        // TODO code application logic here
    }
    
    
}
