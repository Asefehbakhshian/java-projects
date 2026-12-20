package com.javacourse;

public class EmployeeSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String employeeName = "Richard";
        int employeeID = 101;
        double monthlySalary = 4500.00;
        double bonus = 500.00;
        double taxRate = 15.0;
        int workingDays = 22;

        double annualSalary = monthlySalary * 12;
        double grossSalary = monthlySalary + bonus;
        double tax = grossSalary * taxRate / 100;
        double netSalary = grossSalary - tax;

        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + netSalary);
        System.out.println(monthlySalary > 4000);
        System.out.println(monthlySalary == 4500);
        System.out.println(netSalary < 4000);
        System.out.println(workingDays >= 20);
        System.out.println(monthlySalary > 4000 && workingDays >= 20);
        System.out.println(monthlySalary > 5000 && bonus > 400.00);
        System.out.println(!(monthlySalary == 4500));
      String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
      System.out.println("The length of the txt string is: " + txt.length());
      String txt1 = "Hello World";
      System.out.println(txt1.toUpperCase());   // Outputs "HELLO WORLD"
System.out.println(txt1.toLowerCase());   // Outputs "hello world"
String txt2 = "Please locate where 'locate' occurs!";
System.out.println(txt2.indexOf("occurs")); // Outputs 7
System.out.println(txt.charAt(25));
String txt3 = "   Hello World   ";
System.out.println("Before: [" + txt3 + "]");
System.out.println("After:  [" + txt3.trim() + "]");
String firstName = "John";
String lastName = "Doe";
System.out.println(firstName + " " + lastName);
String name = "John";
int age = 25;
System.out.println("My name is " + name + " and I am " + age + " years old.");
System.out.println(firstName.concat(lastName));
String a = "Java ";
String b = "is ";
String c = "fun!";
String result = a.concat(b).concat(c);
System.out.println(result);
int x = 10;
int y = 20;
int z = x + y;
System.out.println(z);
String x1 = "10";
int y1 = 20;
String z1 = x1 + y1;  
System.out.println(z1);
System.out.println(Math.max(5,10));
System.out.println(Math.min(5,10));
System.out.println(Math.sqrt(64));
System.out.println(Math.abs(-64.4));
System.out.println(Math.pow(2,3));
System.out.println(Math.round(4.1));
System.out.println(Math.sqrt(64));

	}

}
