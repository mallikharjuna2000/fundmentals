package com.codegnan.fundementals;

import java.util.Scanner;

public class GradeCalculator {
public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter Marks : ");
	int marks=scanner.nextInt();
	char grade=marks>=90?'O':
		marks>=80?'s':
			marks>=70?'a':
				marks>=60?'b':
					marks>=50?'c':
						marks>=40?'d':'f';
						System.out.println("Student marks : "+marks+
								"grade is : "+grade);
}
}
