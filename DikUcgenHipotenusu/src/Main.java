import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Bir dik üçgenin hipotenüsü olmayan kenarlarının değerlerini alıp üçgenin hipotesünü hesapla.

        Scanner scanner =  new Scanner(System.in);

        int a;
        int b;

        System.out.print("Birinci kenar : ");
        a = scanner.nextInt();
        System.out.print("İkinci kenar : ");
        b = scanner.nextInt();

        double h = Math.sqrt(a * a + b * b);

        System.out.println("Hipotenüs : " + h);



    }
}