package com.codegnan.fundementals;

import java.util.Scanner;

public class ArithmeticOperatorsDemo {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	/*	System.out.println("Enter a number ");
		int num=scanner.nextInt();
		// ternary operator
		
		String result=num%2==0?"even":"odd";
		System.out.println(result);*/
		
		System.out.println("Enter a year");
		int year=scanner.nextInt();
		boolean isLeapYear=(year%4==0)&&(year%100!=0||year%400==0);
		String result=isLeapYear?"is leap year":"not a leap year";
		System.out.println(result);
	}

}// even or odd
// year is leap or not.
// positive or negative.
// find greater of two numbers.
// student is pass or fail.
// number is divisble by both 5 and 3.
// if the bill amount is more than 1000 apply 10% discount.


