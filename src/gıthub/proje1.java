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
