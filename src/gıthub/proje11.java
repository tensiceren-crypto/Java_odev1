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
public class proje11 {

    /**
     * @param args the command line arguments
     */
   
        public static void hanoi(int n, char kaynak, char yardimci, char hedef) {
         if(n==1){
             System.out.println(kaynak + "->" + hedef);
             return;
         }
         hanoi(n-1,kaynak,hedef,yardimci);
         System.out.println(kaynak + "->" + hedef);
         hanoi(n-1,yardimci,kaynak,hedef);
         
    }
     public static void main(String[]args){
         Scanner input = new Scanner(System.in);
         System.out.print("disk sayisini giriniz:");
         int n= input.nextInt();
         System.out.println("\nTaşıma Adımları:");
         hanoi(n,'A','B','C');
    }
    
}
