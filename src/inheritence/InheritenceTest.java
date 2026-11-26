package inheritence;

public class InheritenceTest {
    public static void main(String[] args) {


        FullTimeEmployee emp1 = new FullTimeEmployee();

        emp1.name = "Rahim";
        emp1.id = 101;
        emp1.baseSalary = 30000;
        emp1.bonus = 5000;

        System.out.println("Full-Time Employee");
        emp1.displayInfo();
        System.out.println("Salary: " + emp1.calculateSalary());

        System.out.println("-------------------");

        // Part-Time Employee Object
        PartTimeEmployee emp2 = new PartTimeEmployee();

        emp2.name = "Karim";
        emp2.id = 102;
        emp2.workingHours = 80;
        emp2.hourlyRate = 200;

        System.out.println("Part-Time Employee");
        emp2.displayInfo();
        System.out.println("Salary: " + emp2.calculateSalary());
    }
}