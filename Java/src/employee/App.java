import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// 1. Java'ya Employee nesnesini sıralamayı öğretmek için Comparable ekledik
class Employee implements Comparable<Employee> {
    String fullName;
    double salary;

    // Constructor (Yapıcı Metot)
    public Employee(String fullName, double salary) {
        this.fullName = fullName;
        this.salary = salary;
    }

    // Collections.sort() çalıştığında maaşa göre sıralama yapması için kural
    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }

    // Ekranda düzgün görünmesi için toString metodunu ezdik
    @Override
    public String toString() {
        return fullName + " (Maaş: " + salary + ")";
    }
}

public class App {
    public static void main(String[] args) throws Exception {

        // 'fullName:' ve 'salary:' kısımlarını sildik, sadece değerleri bıraktık
        List<Employee> employees = Arrays.asList(
            new Employee("Ahmet Can", 20d),
            new Employee("Asli Polat", 25d),
            new Employee("Ece Güney", 27d),
            new Employee("Mehmet Günsur", 28d),
            new Employee("Atakan Çelik", 30d)
        );

        writelist(employees);
        
        Collections.sort(employees); // Artık hata vermeden maaşa göre sıralayacak!
        
        System.out.println("------");
        
        writelist(employees);

    } // main metodu burada bitiyor!

    // writelist metodunu doğru yere, yani App class'ının içine aldık
    private static void writelist(Iterable<?> collection) {
        for (Object item : collection) {
            System.out.println(item);
        }
    }
}