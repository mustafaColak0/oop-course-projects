package bankmanagersystem;

public class BankAccount {
   // 1. Nesneye Özel Değişkenler (Her hesabın bakiyesi ve sahibi farklıdır)
    private String accountHolder;
    private double balance;
    private String accountNumber;

    // 2. STATİC Değişkenler (Tüm hesaplar için Ortak / Tek bir kopya var)
    private static String bankName = "Siber Bank";
    private static double interestRate = 0.05; // %5 sabit faiz oranı
    private static int totalAccountsCreated = 0; // Toplam açılan hesap sayacı

    // Yapıcı Metot (Constructor)
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        
        // Statik sayacı kullanarak otomatik hesap numarası üretiyoruz kanka
        totalAccountsCreated++; 
        this.accountNumber = "SB-" + (1000 + totalAccountsCreated);
        
        System.out.println("[Sistem] " + accountHolder + " için " + this.accountNumber + " nolu hesap başarıyla açıldı.");
    }

    // Normal Metotlar (Sadece o nesnenin bakiyesini etkiler)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " hesabına " + amount + " TL yatırıldı. Güncel Bakiye: " + balance + " TL");
        }
    }

    public void displayAccountInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Banka Adı      : " + bankName); // Statik değişkene eriştik
        System.out.println("Hesap Sahibi   : " + accountHolder);
        System.out.println("Hesap Numarası : " + accountNumber);
        System.out.println("Bakiye         : " + balance + " TL");
        System.out.println("Mevcut Faiz Oranı : %" + (interestRate * 100));
        System.out.println("----------------------------------------");
    }

    // 3. STATİC Metotlar (Nesne oluşturmadan, direkt sınıf ismiyle çağrılır)
    // Bu metotların içinde "this.balance" gibi nesneye özel değişkenler KULLANILAMAZ!
    
    public static void setInterestRate(double newRate) {
        interestRate = newRate;
        System.out.println("[Banka Güncellemesi] Tüm hesaplar için yeni faiz oranı: %" + (newRate * 100));
    }

    public static int getTotalAccountsCreated() {
        return totalAccountsCreated;
    }

    public static String getBankName() {
        return bankName;
    } 
}
