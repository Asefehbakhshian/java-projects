package com.javacourse;

public class HelloWorld {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("Welcome to Java programming course");
String name = "Asefeh";
System.out.println(name);
Double marks = 70.5;
System.out.println (marks);
char letter = 'A';
System.out.println (letter);
int x = 3;
int y = 5;
System.out.println (x+y);
System.out.println (x-y);
System.out.println (x*y);
System.out.println (x/y);
System.out.println (x%y);
System.out.println (x>=2);
System.out.println (x<=2);
System.out.println (y==10);
System.out.println (y==5);
System.out.println (x!=y);
x+=10;
System.out.println (x);
x-=17;
x+=10;
System.out.println (x);
y++;
y--;
System.out.println (y);
System.out.println (y++);
System.out.println (++y);
String result = (marks>=60)? "pass":"fail";
System.out.println (result);
double Java = 85;
double SQL = 75;
double Networking = 90;
double total_marks = Java + SQL + Networking;
double average_marks = total_marks / 3;
String status = (average_marks >= 60)? "pass":"fail";
System.out.println(total_marks);
System.out.println(average_marks);
System.out.println(status);
int z = 10;
System.out.println(z);
System.out.println(z == 10);
System.out.println(z != 10);
System.out.println(z > 5);
System.out.println(z < 5);
System.out.println(z += 5);
System.out.println(z -= 5);
System.out.println(z *= 5);
System.out.println(z /= 5);
System.out.println(z %= 3);
System.out.println(z++);
System.out.println(++z);
System.out.println(marks >= 60);

	}

}
