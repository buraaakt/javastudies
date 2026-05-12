import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         /*
        BKI Kosullu - Kullanıcıdan alınan boy ve kilo değerlerine göre beden kitle indeksini hesaplayın ve şu kurallara göre

                BKİ 18.5'un altındaysa --------> zayıf

                BKİ 18.5 ile 25 arasındaysa ---> Normal

                BKİ 25 ile 30 arasındaysa -----> Fazla Kilolu

                BKİ 30'un üstündeyse ----------> Obez
         */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Lütfen kilonuzu giriniz: ");
        double kilo = scanner.nextDouble();

        System.out.println("Lütfen boyunuzu metre cinsinden giriniz (örneğin 1,90): ");
        double boy = scanner.nextDouble();

        double bki = kilo / (boy * boy);

        if (bki < 18.5){
            System.out.println("BKİ'ye göre zayıfsınız. BKİ: " + bki);
        }
        else if (18.5 < bki && bki < 25){
            System.out.println("BKİ'ye göre kilonuz normal. BKİ: " + bki);
        }
        else if (25 < bki && bki < 30){
            System.out.println("BKİ'ye göre fazla kilolusunuz. BKİ: " + bki);
        }
        else {
            System.out.println("BKİ'ye göre obezsiniz. BKİ: " + bki);
        }
    }
}