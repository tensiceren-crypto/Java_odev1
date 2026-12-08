/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;
import java.util.Scanner;

/**
 *
 * @author Ceren
 */
public class proje4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner(System.in);
         System.out.println("bir sayi giriniz:");
         int sayi = input.nextInt();
         int ort = 0;
         if(sayi>=100 && sayi<=999){
             int m = sayi%10;
             int n = (sayi/10)%10;
             int k = sayi/100;
             ort += (m+n+k)/3; 
             System.out.println("ortalama:" + ort);
         }
         else{
             System.out.println("lütfen 100 ile 999 arasi bir sayi giriniz:");
         }
    }
    
}
