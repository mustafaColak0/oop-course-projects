
#include <iostream>
#include <string>
using std::string;

// --- Temel Sınıf (Base Class) ---
class Person{
    protected:
        string name;
        int age;

        public:
        Person(){
            this->name ="Bilinmiyor";
            this->age =0;        
        }
        Person(string name,int age)
        {
            this->name=name;
            this->age=age;
        }


      virtual void displayInfo() {
        std::cout << "Ad: " << name << ", Yas: " << age << std::endl;
    }
};

// --- Alt Sınıf 1: Student ---
class Student: public Person{
private:
    string studentNumber;

public:
Student() : Person() {
        this->studentNumber = "000000";
}

        Student(string name, int age, string studentNumber) : Person(name, age) {
        this->studentNumber = studentNumber;
    }
    void displayInfo()override{
        Person::displayInfo();
        std::cout << ", Oğrenci No: " << studentNumber <<std::endl;

    }
};

class Teacher : public Person {
private:
    string branch;
    
public:
    Teacher() : Person() {
        this->branch = "Belirtilmedi";
    }
Teacher(string name, int age, string branch) : Person(name, age) {
        this->branch = branch;
    }
    void displayInfo() override{
        Person::displayInfo();
        std::cout <<", Brans:" << branch << std::endl;
    }
};

int main(){

    std::cout << "=========================================" << std::endl;
    std::cout << "      Kalitim Projesi " << std::endl;
    std::cout << "=========================================" << std::endl << std::endl;
    std::cout << "--- 1. Adim: Temel Sinif Testi ---" <<std::endl;
    
    Person kisi1("Mustafa",20);
    kisi1.displayInfo();
    std::cout << std::endl;

    std::cout << "--- 2. Adim: Ogrenci Nesnesi ve Bilgileri ---" << std::endl;
    // Öğrenci nesnesi oluşturalım
    Student ogr1("Mustafa", 20, "20264012");
    std::cout << "Ogrenci nesnesi basariyla yaratildi." << std::endl;
    ogr1.displayInfo();
    std::cout << std::endl;

    std::cout << "--- 2. Adim: Ogretmen Nesnesi ve Bilgileri ---" << std::endl;
    // Öğretmen nesnesi oluşturalım
    Teacher hoca1("Ahmet Hoca", 45, "Bilgisayar Muhendisligi");
    std::cout << "Ogretmen nesnesi basariyla yaratildi." << std::endl;
    hoca1.displayInfo();
    std::cout << std::endl;

    char c = getchar();
    return 0;
}

