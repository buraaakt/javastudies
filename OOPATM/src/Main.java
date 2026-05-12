public class Main {
    public static void main(String[] args) {
        // OOP ATM programı

        // Login Class'ı Kullanıcı Girişini kontrol edecek.

        // Hesap Class'ı hesap işlemlerini yapacak.

        // ATM ise atm'yi çalıştıracak

        ATM atm = new ATM();

        Hesap hesap = new Hesap("Burak", "1234", 2000)
        atm.calis(hesap);
        System.out.println("Programdan çıkılıyor...");
    }
}
