package inheritence;

public class PartTimeEmployee extends Employee{
    int workingHours;
    double hourlyRate;

    double calculateSalary() {
        return workingHours * hourlyRate;
    }
}
