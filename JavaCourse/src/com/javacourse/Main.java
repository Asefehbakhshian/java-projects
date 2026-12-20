package com.javacourse;
class Person {

protected void show() {

System.out.println("Hello");

}

}

 class Studentz extends Person {

void display() {

show();

}
	    }
 class Player {
	 void Playerdisplay() {
		 show();
		 //Error because of not being a subclass of class Person//
	 }
 }
public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studentz s1 = new Studentz();
		s1.display();
	}
}
