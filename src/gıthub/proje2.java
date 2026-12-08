/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;
import java.util.Scanner;

/**
 * Proje (Örnek 6.40)

**Soru:** Klavyeden girilen b tamsayısına göre a - a² = b şartını sağlayan 0 < a < 100 tamsayısını bulan programı yazınız.

**Açıklama:** Program b değerini klavyeden alır. a değerinin alabileceği aralık (1-99) belli olduğu için for döngüsüyle her a değeri tek tek denenir.
Döngü içinde if ile a - a*a ifadesinin b'ye eşit olup olmadığı kontrol edilir. Eşitse a yazdırılır.
Hiçbir değer şartı sağlamazsa "değer yok" mesajı verilir.

Kullanılan yapılar: Scanner (veri alma), for (tekrar sayısı belli olduğu için), if (şart kontrolü), boolean (çözüm bulundu mu bilgisi).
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

