import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Switch Case kullanarak 4 işlem yapan bir hesap makinesi tasarlamaya çalışın.
        Scanner scanner =  new Scanner(System.in);

        String islemler = "1. Toplama İşlemi\n"
                        + "2. Çıkarma İşlemi\n"
                        + "3. Çarpma İşlemi\n"
                        + "4. Bölme İşlemi";
        System.out.println("******************************************");
        System.out.println(islemler);
        System.out.println("******************************************");
        System.out.println("İşlemi Seçiniz: ");
        String islem = scanner.nextLine();

        int a;
        int b;

        switch (islem){
            case "1":
                System.out.println("1. sayıyı giriniz: ");
                a = scanner.nextInt();
                System.out.println("2. sayıyı giriniz: ");
                b = scanner.nextInt();
                System.out.println("İşlemin sonucu: " + (a + b));
            case "2":
                System.out.println("1. sayıyı giriniz: ");
                a = scanner.nextInt();
                System.out.println("2. sayıyı giriniz: ");
                b = scanner.nextInt();
                System.out.println("İşlemin sonucu: " + (a - b));
            case "3":
                System.out.println("1. sayıyı giriniz: ");
                a = scanner.nextInt();
                System.out.println("2. sayıyı giriniz: ");
                b = scanner.nextInt();
                System.out.println("İşlemin sonucu: " + (a * b));
            case "4":
                System.out.println("1. sayıyı giriniz: ");
                a = scanner.nextInt();
                System.out.println("2. sayıyı giriniz: ");
                b = scanner.nextInt();
                System.out.println("İşlemin sonucu: " + (a / b));
        }
    }
}