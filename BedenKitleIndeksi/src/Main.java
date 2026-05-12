import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        Kullanıcıdan aldığınız boy ve kilo değerlerine göre kullanıcının beden kitle indeksini bulun.

        Beden Kitle İndeksi : Kilo / Boy(m) * Boy(m)
         */

        Scanner scanner = new Scanner(System.in);
        System.out.println("Lütfen kilonuzu giriniz: ");
        double kilo =  scanner.nextDouble();
        System.out.println("Kilonuz : " + kilo + " Lütfen boyunuzu giriniz: ");
        double boy =  scanner.nextDouble();
        double bki = kilo / (boy * boy);
        System.out.println("BKİ sonucunuz: " + bki);

    }
}