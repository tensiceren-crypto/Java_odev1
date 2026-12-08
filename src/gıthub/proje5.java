/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Ceren
 */
public class proje5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Random rand = new Random();
        Scanner input = new Scanner(System.in);
       
        int hedef = rand.nextInt(100) +1;
        int denemesayisi=0;
        System.out.println("aklimdan bir sayi tuttum. hadi tahmin ett!");
        int tahmin = input.nextInt();
        
        
        
         
        while(tahmin!=hedef){
            if(tahmin<hedef){
                System.out.println("daha buyuk bir sayi girin:");
            }
            else if(tahmin>hedef){
                System.out.println("daha kucuk bir ssyi giriniz:");
            }
            denemesayisi++;
            tahmin = input.nextInt();
            
            }
            System.out.println("tebrikler!" + denemesayisi + " denemede dogru bildiniz:");
        
            
        }
         
        
        
         
    }
    

