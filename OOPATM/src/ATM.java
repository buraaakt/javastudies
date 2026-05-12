import java.util.Scanner;

public class ATM {
    public void calis(Hesap hesap){
        Login login = new Login();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bankamıza hoşgeldiniz.");
        System.out.println("*************************************************");
        System.out.println("Kullanıcı Girişi");
        System.out.println("*************************************************");
        int giris_hakki = 3;

        while (true){
            if (login.login(hesap)){
                System.out.println("Giriş Başarılı");
                break;
                
            }
        }

    }
}
