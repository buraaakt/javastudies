import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         /*

        Kullanıcıdan Vize1, Vize2 ve Final notunu alarak bir harf hesaplama sistemi yapmaya çalışın.
        Ayrıca kullanıcıdan okuldaki genel ortalamasını alarak,
        DD alma ve 2.50'nin altında olma koşuluna göre ekrana bir tavsiye mesajı yazdırın.

        Vize1 toplam notun %30'una etki edecek.

        Vize2 toplam notun %30'una etki edecek.

        Final toplam notun %40'ına etki edecek.

        Toplam Not >= 90 -------> AA

        Toplam Not >= 85 -------> BA

        Toplam Not >= 80 -------> BB

        Toplam Not >= 75 -------> CB

        Toplam Not >= 70 -------> CC

        Toplam Not >= 65 -------> DC

        Toplam Not >= 55 -------> FD

        Toplam Not < 55 --------> FF

         */

        Scanner scanner = new Scanner(System.in);

        System.out.print("1. Vize puanınızı giriniz: ");
        int vize1 = scanner.nextInt();

        System.out.print("2. Vize puanınızı giriniz: ");
        int vize2 = scanner.nextInt();

        System.out.print("Final puanınızı giriniz: ");
        int finalnot =  scanner.nextInt();

        System.out.print("Okul ortalamanızı giriniz (örnek: 3,00): ");
        double ortalama = scanner.nextDouble();

        float toplam = (float) ((vize1* 30 / 100) + (vize2 * 30 / 100) + (finalnot * 40 / 100));

        if (toplam >= 90){
            System.out.println("Notunuz AA");
        }
        else if (toplam >= 85){
            System.out.println("Notunuz BA");
        }
        else if (toplam >= 80){
            System.out.println("Notunuz BB");
        }
        else if (toplam >= 75){
            System.out.println("Notunuz CB");
        }
        else if (toplam >= 70){
            System.out.println("Notunuz CC");
        }
        else if (toplam >= 65){
            System.out.println("Notunuz DC");
        }
        else if (toplam >= 60){
            System.out.println("Notunuz DD");
            if (ortalama < 2.50){
                System.out.println("Ortalamanız 2.5 altında ve notunuz DD. Dersi tekrar almayı düşünün");
            }
        }
        else if (toplam >= 55){
            System.out.println("Notunuz FD");
        }
        else {
            System.out.println("Kaldınız.");
        }

    }
}