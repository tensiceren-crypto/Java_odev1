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
public class proje6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
         int sayac=0;
         for(int i=1; i<=9; i++){
             for(int j=0; j<=9; j++){
                 for(int k=0; k<=9; k++){
                     for(int m=0; m<=9; m++){
                         if(i+j==k+m){
                           int sayi =(1000*i)+(100*j)+(10*k)+m;
                             System.out.println(sayi);
                             sayac++;
                         }  
                      
                         
                     }
                 }
             }
         }
         System.out.println(sayac + "  tane sayi bulundu."  );
         
    }
    
}
