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
public class proje2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner(System.in);
         System.out.println("bir b sayisi giriniz:");
         double b = input.nextDouble();
         boolean bulundu = false;
         
         for(int a=0; a<=100; a++){
             int deger = (a*a*a)-(a*a);
             if(deger == b){
                 System.out.println(a);
                 bulundu = true;
                 break; 
             }
            
             }
             if(!bulundu){
                 System.out.println("0-100 arasinda oyle bir sayi yoktur.");
             
         }
          input.close();
        
                  
             }
    
    }

