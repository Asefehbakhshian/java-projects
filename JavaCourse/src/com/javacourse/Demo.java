package com.javacourse;

public class Demo {
	void greet() {
		System.out.println("Hello Students");
		}

	void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d = new Demo();
		d.greet();
        d.add(10, 20);
	}

}
