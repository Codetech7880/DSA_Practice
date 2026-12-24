package Sorting.InsertionSort.Day3;

class Employee {

    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Main {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Rahul", 40000),
            new Employee("Aman", 25000),
            new Employee("Sachin", 50000),
            new Employee("Karan", 30000)
        };

        for (int i = 1; i < employees.length; i++) {

            Employee key = employees[i];
            int j = i - 1;

            while (j >= 0 && employees[j].salary > key.salary) {

                employees[j + 1] = employees[j];
                j--;
            }

            employees[j + 1] = key;
        }

        for (Employee emp : employees) {
            System.out.println(emp.name + " : " + emp.salary);
        }
    }
}
