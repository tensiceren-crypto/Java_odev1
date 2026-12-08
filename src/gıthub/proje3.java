/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gıthub;
import java.util.Scanner;

/**
 Örnek-6.48: Klavyeden girilen pozitif tamsayıyı tersten yazdıran program.
 Klavyeden girilen bir tamsayıyı tersten yazdıran programı yazınız.
Açıklama: Program sayıyı klavyeden alır. while döngüsü sayı 0'dan büyük olduğu sürece çalışır.
Her turda sayi % 10 işlemiyle sayının son rakamı bulunup ekrana yazdırılır, sonra sayi / 10 işlemiyle
son rakam sayıdan atılır. Sayı 0 olunca tüm rakamlar yazılmış olur ve döngü biter.
Sayının kaç basamaklı olduğu önceden bilinmediği için tekrar sayısı belli değildir.
Bu yüzden for yerine,
şart sağlandığı sürece çalışan while kullandım.

**Kullanılan yapılar:** Scanner (veri alma), while (tekrar sayısı belli olmadığı için), % operatörü
(son rakamı bulma), / operatörü (son rakamı atma).
 * @author Ceren
 */
public class proje3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
         System.out.println("bir tamsayi giriniz:");
         int sayi = input.nextInt();
         int k=sayi;
         while(sayi>0){
             k = sayi%10;
             System.out.print(k);
            sayi=sayi/10;
         }
        
         
    }
    
}
