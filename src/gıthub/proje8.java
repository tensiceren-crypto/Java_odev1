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
public class proje8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
         System.out.println("bir satir sayisi giriniz:");
         int satir = input.nextInt();
         
         for(int i=1; i<=satir; i++){
             for(int j=i; j>=1; j--){
                 System.out.print(j + " " );   
         }
             System.out.println();
    }   
    
}
}