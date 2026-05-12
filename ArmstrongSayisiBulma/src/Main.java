import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        /*
        Girilen bir sayının armstrong sayısı olup olmadığını bulmak
        Örneğin, 4 basamaklı bir sayının armstrong sayısı olması için şu şartı sağlaması gerekmektedir.
        1634 = 1^4 + 6^4 + 3^4 + 4^4 (Buradaki üzeri 4ler basamak sayısıdır.)
        371 = 3^3 + 7^3 + 1^3

        Bu programı do while döngüsü yardımıyla yapılabilir.
         */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Değer giriniz: ");
        int sayi = scanner.nextInt();
        System.out.println("Basamak sayısı: ");
        int basamakSayisi = scanner.nextInt();

        int geciciSayi = sayi;
        int toplam = 0;
        do {
            int basamakDegeri = geciciSayi % 10;
            geciciSayi /= 10;
            toplam += Math.pow(basamakDegeri, basamakSayisi);

        }while(geciciSayi > 0);
        if (sayi == toplam){
            System.out.println("Bu bir armstrong sayısıdır: " + sayi);
        }
        else{
            System.out.println("Bu bir armstrong sayısı değildir: " + sayi);
        }
    }
}