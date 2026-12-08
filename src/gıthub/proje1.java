/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;
import java.util.Scanner;

/**
*örnek 6.25 A ≠ 0 olmak üzere klavyeden katsayıları girilen ikinci dereceden denklemin köklerini hesaplayan program.
***Açıklama:** Program önce klavyeden A, B ve C katsayılarını alır. Sonra D = B² - 4AC formülüyle diskriminantı (delta) hesaplar. Köklerin durumu delta değerine göre belirlenir:
- D > 0 ise iki farklı gerçek kök vardır: x1 = (-B - √D) / (2A) ve x2 = (-B + √D) / (2A)
- D = 0 ise iki kök birbirine eşittir: x1 = x2 = -B / (2A)
- D < 0 ise gerçek kök yoktur, ekrana "Sanal kökler" yazdırılır.
 *Aynı işlemi belirli sayıda tekrar etmem gerektiği
  ve tekrar sayısı baştan belli olduğu için for
kullandım. Tekrar sayısı belli olmasaydı while tercih ederdim.
 * @author Ceren
 */
public class proje1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner input = new Scanner(System.in);
        System.out.println("a katsayisini gririniz:");
        double a = input.nextDouble();
        System.out.println("b katsayisini gririniz:");
        double b = input.nextDouble();
        System.out.println("c katsayisini gririniz:");
        double c = input.nextDouble();
        double d =  b*b-4*a*c;
        
        
        if(d>0){ 
            double x1 = (-b+Math.sqrt(d)/2*a);
            double x2 = (-b-Math.sqrt(d)/2*a); 
            System.out.println("birinci kok:" + x1 + "ikinci kok:" + x2);
        }
        else if(d==0){
            double x1 = -b/2*a;
            double x2 = -b/2*a;
            System.out.println("kökler:" + x1 + x2);
        }
        else {
            System.out.println("sanal kokler vardir.");
        }
        
        
        
        
        
        
        
        
        
        
        
        
               
        
    }
    
}
