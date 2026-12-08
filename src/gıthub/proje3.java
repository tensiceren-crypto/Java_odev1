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
public class proje3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
         System.out.println("bir tamsayi giriniz:");
         int sayi = input.nextInt();
         int k=sayi;
         while(sayi>0){
             k = sayi%10;
             System.out.print(k);
            sayi=sayi/10;
         }
        
         
    }
    
}
