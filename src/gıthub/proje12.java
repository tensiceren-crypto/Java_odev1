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
public class proje12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("bir sayi giriniz:");
        int n = input.nextInt();
        double ustfaktorıyel=1;
        
        for(double i =1; i<=n; i++){
            ustfaktorıyel = Math.pow(i, ustfaktorıyel);
         
        }
         System.out.println(n + " sayisinin ustel faktoriyeli: " + (long) ustfaktorıyel);
       
    }
    
}
