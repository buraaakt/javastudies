import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*

        Bir aracın kilometrede ne kadar yaktığı ve kaç kilometre yaptığı bilgilerini alın ve sürücünün toplam ne kadar
        ödemesi gerektiğini hesaplayın.

         */

        Scanner scanner = new Scanner(System.in);

        System.out.print("Kilometrede kaç kuruş yakıyor? ");
        double kurus = scanner.nextDouble();
        System.out.print("Kaç kilometre yol yaptınız? ");
        int yol = scanner.nextInt();

        double tutar = yol * kurus;

        System.out.println("Ödemeniz gereken tutar: " + tutar);
    }
}