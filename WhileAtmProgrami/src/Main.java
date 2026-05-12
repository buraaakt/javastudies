import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        /*

        While döngüsü yardımıyla bir tane ATM programı yapmaya çalışın.

        İşlemler
        1. İşlem : Bakiye Öğrenme
        2. İşlem : Para Çekme
        3. İşlem : Para Yatırma
        Çıkış : q
         */

        Scanner scanner = new Scanner(System.in);


        int bakiye = 1000;


        String islemler = "1. İşlem : Bakiye Öğrenme\n"
                        + "2. İşlem : Para Çekme\n"
                        + "3. İşlem : Para Yatırma\n"
                        + "Çıkış : q";

        System.out.println("****************************************");
        System.out.println(islemler);
        System.out.println("****************************************");


        while (true){
            System.out.println("Lütfen yapılacak işlemi seçiniz (1, 2, 3, q): ");
            String islem = scanner.nextLine();

            if (islem.equals("q")){
                System.out.println("Programdan çıkılıyor.");
                break;
            }
            else if(islem.equals("1")){
                System.out.println("Bakiyeniz: " + bakiye);
            }
            else if(islem.equals("2")){
                System.out.println("Çekmek istediğiniz miktar: ");
                int a = scanner.nextInt();
                scanner.nextLine();
                if (a > bakiye){
                    System.out.println("Bu kadar bakiyeniz yok!");
                }
                else{
                    bakiye -= a;
                    System.out.println("Bakiyeniz: " + bakiye);
                }
            }
            else if(islem.equals("3")){
                System.out.println("Yatırmak istediğiniz miktar: ");
                int a = scanner.nextInt();
                scanner.nextLine();
                bakiye += a;
                System.out.println("Yeni bakiyeniz: " + bakiye);
            }
            else {
                System.out.println("Yanlış bir işlem girdiniz.");
            }
        }
    }
}