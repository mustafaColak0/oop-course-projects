#include <iostream>
#include <cstdlib> // Rastgele sayi üretimi (rand) tüneli için
#include <ctime>   // Zamana bagli rastgelelik (srand) için

using std::cin;
using std::cout;
using std::endl;
using std::string;

enum Choice
{
    Stone = 1,
    Paper = 2,
    Scissors = 3
};

class GameObject
{
protected:
    Choice choice;

public:
    GameObject()
    {
        choice = Stone;
    }
    void setChoice(Choice c)
    {
        choice = c;
    }
    Choice getChoice()
    {
        return choice;
    }

    string getChoiceName()
    {
        if (choice == Stone)
            return "Tas";
        if (choice == Paper)
            return "Kagit";
        if (choice == Scissors)
            return "Makas";
        return "Bilinmiyor";
    }
};

class RockPaperScissors
{
private:
    Choice playerChoice;
    Choice ComputerChoice;

public:
    void generateComputerChoice()
    {
        int randomNum = (rand() % 3) + 1; // 1 ile 3 arasında sayı üret
        ComputerChoice = static_cast<Choice>(randomNum);
    }
    void setPlayerChoice(int input)
    {
        playerChoice = static_cast<Choice>(input);
    }
    string getChoiceName(Choice c)
    {
        if (c == Stone)
            return "Tas";
        if (c == Paper)
            return "Kagit";
        if (c == Scissors)
            return "Makas";
        return "Bilinmiyor";
    }
    // Arenadaki kapışma mantığı (Kurallar)
    void playRound()
    {
        generateComputerChoice();

        cout << "\n[Sizin Seciminiz]: " << getChoiceName(playerChoice) << endl;
        cout << "[Bilgisayarin Secimi]: " << getChoiceName(ComputerChoice) << endl;
        cout << "-----------------------------------------" << endl;

        // Beraberlik Durumu
        if (playerChoice == ComputerChoice)
        {
            cout << "=> Mac berabere! Siperler korundu." << endl;
        }
        // Oyuncunun Kazandığı Durumlar
        else if ((playerChoice == Stone && ComputerChoice == Scissors) ||
                 (playerChoice == Paper && ComputerChoice == Stone) ||
                 (playerChoice == Scissors && ComputerChoice == Paper))
        {
            cout << "=> Tebrikler, KAZANDINIZ! Siber galibiyet!" << endl;
        }
        // Bilgisayarın Kazandığı Durumlar
        else
        {
            cout << "=> Bilgisayar kazandi! Sistem hacklendi, tekrar deneyin." << endl;
        }
    }
};

int main()
{
    srand(time(0));

    RockPaperScissors game;
    int userIn;

    cout << "=========================================" << endl;
    cout << "   1. ADIM: TAS-KAGIT-MAKAS SECIM TESTI  " << endl;
    cout << "=========================================" << endl
         << std::endl;

    while (true)
    {
        cout << "\nSeciminizi yapin:\n[1] Tas\n[2] Kagit\n[3] Makas\n[0] Oyundan Cik\n>> Secim: ";
        cin >> userIn;

        if (userIn == 0)
        {
            cout << "\nOperasyon sonlandirildi. Siperlerden cekiliyoruz!" << endl;
            break;
        }

        if (userIn < 1 || userIn > 3)
        {
            cout << "\n[HATA] Gecersiz veri paketi firlattiniz! 1, 2 veya 3 girin." << endl;
            continue;
        }

        // Seçimi gönder ve raundu oynat
        game.setPlayerChoice(userIn);
        game.playRound();
        cout << "=========================================" << endl;
    }
    return 0;
}