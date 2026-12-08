/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author Ceren
 */
public class proje9 {
    //KONSOL ANSI RENK KODLARI
    public static final String RESET = "\u001B[0M";
    public static final String KIRMIZI ="\u001B[31m";
    public static final String BEYAZ = "\u001b[97M";

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException, IOException {
        Random rand = new Random();
        System.out.println("Durdurmak icin Enter tusuna basiniz:");
        //klavyeden gırıs (Enter) gelmedıgı surece dongu devam eder
        while (System.in.available() == 0){
            //0 ile 100 (dahıl) arası rastgele tam sayı uret
            int sayi = rand.nextInt(101);
            //tek cıft kontrolu ve renklı yazdırma
            if(sayi%2==0){
                System.out.println(KIRMIZI + sayi + RESET);
            }else{
                System.out.println(BEYAZ + sayi + RESET);
            }
            //1 SANİYE (100MS) BEKLE
            Thread.sleep(1000);
        }
        System.out.println("program sonlandirildi.");
    }
    
}
