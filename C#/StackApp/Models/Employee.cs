namespace StackApp.Models;

public class Employee
{
    public Employee(string firstName, string lastName, decimal salary)
    {
        FirstName = firstName;
        LastName = lastName;
        Salary = salary;
    }

    public string FirstName { get; set; } = string.Empty;
    public string LastName { get; set; }
    public Decimal Salary { get; set; } =0;
    public string FullName => FirstName + " " + LastName;

    public override string ToString()
    {
           return string.Concat(FullName, " ",Salary);      
    }


}