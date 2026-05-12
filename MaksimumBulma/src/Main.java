import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Maksimum bulma - Kullanıcıdan alınan 3 sayıdan en büyük sayıyı bulma

        Scanner scanner = new Scanner(System.in);

        System.out.println("Lütfen birinci sayıyı giriniz: ");
        int a = scanner.nextInt();

        System.out.println("Lütfen ikinci sayıyı giriniz: ");
        int b = scanner.nextInt();

        System.out.println("Lütfen üçüncü sayıyı giriniz: ");
        int c = scanner.nextInt();


        if (a>b && a>c){
            System.out.println("En büyük sayı: " + a);
        }

        else if (b>a && b>c){
            System.out.println("En büyük sayı: " + b);
        }

        else {
            System.out.println("En büyük sayı: " + c);
        }
    }
}