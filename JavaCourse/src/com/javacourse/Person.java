package com.javacourse;

public class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee1 extends Person {
    int employeeId;
    double salary;

    Employee1(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;
    double bonus;

    Manager(String name, int age, int employeeId, double salary, String department, double bonus) {
        super(name, age, employeeId, salary);
        this.department = department;
        this.bonus = bonus;
    }

    double calculateTotalSalary() {
        return salary + bonus;
    }

    void displayManager() {
        System.out.println("Department: " + department);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Manager m = new Manager("Sara", 40, 101, 60000, "Sales", 10000);

        System.out.println("--- Person Info (from Person) ---");
        m.displayPerson();

        System.out.println("--- Employee Info (from Employee) ---");
        m.displayEmployee();

        System.out.println("--- Manager Info (from Manager) ---");
        m.displayManager();
    }
}