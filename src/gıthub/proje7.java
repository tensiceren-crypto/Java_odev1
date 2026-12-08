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
public class proje7 {

    /**
     * @param args the command line arguments
     */
    //1.özyinelemeli (recursive) metot
    public static long faktoriyel(int k) {
        if (k<=1){
            return 1;
        }
        return k* faktoriyel(k-1);
}
    public static void main(String[] args){ //// 2. main metodu içinden cagırma ( degıskene alarak)
        Scanner input = new Scanner(System.in);
        System.out.println("bir sayi giriniz:");
        int sayi = input.nextInt();
        long sonuc = faktoriyel(sayi);
        System.out.println(sayi + "! =" + sonuc);
    }
}
//dogrudan yazdırma için: System.out.println(faktoriyel(5)); 00