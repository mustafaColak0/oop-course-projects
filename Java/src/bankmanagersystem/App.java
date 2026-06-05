package bankmanagersystem;

public class App {
    public static void main(String[] args) {
        System.out.println("=== " + BankAccount.getBankName() + " Yönetim Sistemine Hoş Geldiniz ===\n");

        // DİKKAT: Henüz hiç hesap açmadık! Ama statik metodu çağırabiliyoruz:
        System.out.println("Sistemdeki Toplam Hesap Sayısı: " + BankAccount.getTotalAccountsCreated());

        System.out.println("\n--- Hesaplar Oluşturuluyor ---");
        // İki ayrı müşteri hesabı açıyoruz
        BankAccount hesap1 = new BankAccount("Mustafa", 5000);
        BankAccount hesap2 = new BankAccount("Ahmet", 7500);

        // Şimdi tekrar statik sayaca bakalım
        System.out.println("\nSistemdeki Toplam Hesap Sayısı: " + BankAccount.getTotalAccountsCreated());

        // Hesap işlemlerini yapalım
        hesap1.deposit(1500);
        
        // Bilgileri ekrana basalım
        hesap1.displayAccountInfo();
        hesap2.displayAccountInfo();

        System.out.println("\n--- Merkez Bankası Faiz Kararı ---");
        // Faiz oranını değiştirmek için tek bir hesaba gitmiyoruz.
        // Direkt BankAccount sınıfı üzerinden faiz oranını değiştiriyoruz ve TÜM hesapları etkiliyor!
        BankAccount.setInterestRate(0.0825); // Faiz %8.25 oldu
    }
}