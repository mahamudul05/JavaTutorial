package inheritence;


    class FullTimeEmployee extends Employee {

        double bonus;

        double calculateSalary() {
            return baseSalary + bonus;
        }
    }
