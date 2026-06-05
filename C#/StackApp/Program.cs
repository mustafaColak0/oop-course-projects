using StackApp.Models;

var stack_numbers = new StackApp.Models.Stack <int> (new int[]{1,2,3});
stack_numbers.Push(10);

System.Console.WriteLine(stack_numbers.Peek());

var cities =new List<string>()
{
    "İstanbul","Ankara","Samsun"
};

var stack_cities =new StackApp.Models.Stack<string>(cities);
System.Console.WriteLine(stack_cities.Peek());

var stack_employees =new StackApp.Models.Stack<Employee>(new Employee[]
{
    new Employee("Ahmet","Güneş",27),
    new Employee("Can","Şirin",19),
    new Employee("Aslı","Ekin",36)
});
System.Console.WriteLine(stack_employees.Peek());