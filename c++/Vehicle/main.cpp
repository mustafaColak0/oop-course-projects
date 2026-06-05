
#include <iostream>
#include <string>
using std::string;

class Vehicle{

protected:
    string manufacturer;
    int year;
    string color;

public:
    string getManufacturer(){

      return manufacturer;
    }
    void setManufacturer(string value){
      manufacturer =value; //this -> manufacturer =value;
    }
    int getYear(){
      return year;
    }
    void setYear(int value){
    year=value; //this -> year =value;
  }
  string getColor(){
    return color;
  }
  void setColor(string value){
    color=value;
  }
  Vehicle (){
    std::cout << "\n An instance has been derived from Vehicle."<< std::endl;
  }
  Vehicle(string manufacturer,int year,string color):Vehicle(){
    
    std::cout << "\n An instance with full parameters derived from Vehicle."<< std::endl;
    
    this -> manufacturer =manufacturer;
    this -> year =year;
    this -> color=color;

  }
 virtual void start(){
    std::cout << "\n Vehicle has been started.";
 }

 virtual void stop()

 {
    std::cout << "\n Vehicle has been stopped.";
 }

 virtual void drive() // virtual : değiştirilebilir

 {
    std::cout << "\n Vehicle is being driven.... ";
 }
 virtual string toString()
 {
  return manufacturer + " - "+std::to_string(year)+" - "+color;
 }

};
// --- Alt Sınıf 1: Car ---
class Car : public Vehicle
{
public:
  Car()
  {
    std::cout << "\nAn instance has been derived from Car "<< std::endl;
  }
  Car(string manufacturer,int year,string color):Vehicle(manufacturer,year,color)
  {
    std::cout << "\nAn instance with full parameters has been derived from Car "<< std::endl;
  }
void openSunrootf()

{
  std::cout << "The sunroof has been opened "<< std::endl;
}
void drive() override
{
std::cout << "The car manufacturer by " << this->manufacturer << " is being driven" << std::endl;
}

};
// --- Alt Sınıf 2: Truck --
class Truck : public Vehicle
{
  public:
  Truck()
  {
    std::cout << "\nAn instance has been derived from Truck "<< std::endl;
  }
  Truck(string manufacturer,int year,string color):Vehicle(manufacturer,year,color)
  {
    std::cout << "\nAn instance with full parameters has been derived from Truck "<< std::endl;
  }
void transport()

{
  std::cout << "Truck is transporting heavy goods "<< std::endl;
}
};
// --- Alt Sınıf 3: Bus--
class Bus:  public Vehicle{

public:
  Bus(string manufacturer,int year,string color):Vehicle(manufacturer,year,color)
  {
    std::cout << "\nAn instance with full parameters has been derived from Bus class. "<< std::endl;
  }

  void scheduling()
  {
    std::cout << "Scheduled." <<std::endl;
  }
  void drive() override
  {
    std::cout <<"The bus manufacturer by " << this->manufacturer << " is being driven" << std::endl;
  }


};
// --- Alt Sınıf 4: SchoolBus--
class SchoolBus :public Bus{
  public:
  SchoolBus(string manufacturer,int year,string color):Bus(manufacturer,year,color)
  {
    std::cout << "\nAn instance with full parameters has been derived from SchoolBus "<< std::endl;
  }
  void getFare()
  {
     std::cout << "getFare has been called."<< std::endl;
  }
  void drive() override
  {
    std::cout <<"The Schoolbus manufacturer by " << this->manufacturer << " is being driven" << std::endl;
  }
};

int main() {

    // 1. Araç Denemesi
    Vehicle item2=Vehicle("Skoda", 2019, "Red");
    std::cout << "Vehicle" << item2.getManufacturer() << std::endl;
    
    // 2. Araba Denemesi
    Car item1 = Car();
    item1.setManufacturer("TOGG");
    item1.setYear(2023);
    item1.setColor("Purple");
    std::cout <<  item1.toString() << std::endl;
    item1.openSunrootf();
   
    // 3. Parametreli Araba Denemesi
    Car item3 = Car("Opel",2020,"Black");
    item3.setManufacturer("Opel");
    std::cout << item3.toString() << std::endl;
    item3.openSunrootf();
    

    // 4. Truck Denemmesi
    std::cout << "--- TRUCK DENEMESI BASLIYOR ---" << std::endl;
    Truck item4=Truck("Scania",2014,"white");
    std::cout << item4.toString() << std::endl;
    item4.transport();
  

    //5. Bus Denemesi
    std::cout << "--- BUS DENEMESİ BASLIYOR ---" << std::endl;
    Bus item5 =Bus("Anadolu Isuzi",2026,"Black");
    std::cout << item5.toString() << std::endl;
    item5.scheduling();
   

    SchoolBus item6=SchoolBus("Isuzi",2015,"Yellow");
    std::cout << "Vehicle" << item6.toString() << std::endl;
    item6.scheduling();
    item6.getFare();
    
     item1.drive();
     item1.stop();
     item3.drive();
     item3.stop();
     item4.drive();
     item4.stop();
     item5.drive();
     item5.stop();
     item6.drive();
     item6.stop();
    
    char c = getchar();
    return 0;
}

