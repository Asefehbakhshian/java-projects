package com.javacourse;
import java.util.Scanner;
public class OddEvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
 Scanner input = new Scanner (System.in);
System.out.print("Enter a number:");
int number =input.nextInt();

			if (number % 2 == 0)

			{ System.out.println(number + " is an even number");

			}

			else

			{ System.out.println(number + " is an odd number");

			}

			input.close();
		

	}

}
