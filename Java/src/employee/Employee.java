public class Employee implements Comparable<Object> {
    private String fullName;
    private Double salary;

    public String getFullName() {
        return fullName;
    }

    public Double getSalary() {
        return salary;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Employee(String fullName,Double salary) {
        this.fullName =fullName;
        this.salary=salary;
    }

    public Employee(Object fullName2, Object salary2) {
       
    }

    @Override
    public String toString() {
        return getFullName() + " " + getSalary();
    }

    @Override
    public int compareTo(Object other) {
        if(other instanceof Employee){
            Employee emp=(Employee)other; //unboxing - cast
            return (int)Math.round(this.getSalary()-emp.getSalary());
        }
        throw new RuntimeException("An error occured.'");
    }
}
