package com.practice.if_else;

import java.util.Scanner;

public class MultipleOf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int num = sc.nextInt();
		
		MultipleOf5(num);
		MultipleOf10(num);
		MultipleOf3n5(num);
		MultipleOf3n5n7(num);
		sc.close();
	}
	
	
	public static void MultipleOf5(int num) {
		if(num%5==0) {
			 System.out.println("Divisible by 5");
		} else {
			System.out.println("Not divisible");
		}
	}
	
	public static void MultipleOf10(int num) {
		if(num%10==0) {
			System.out.println("Divisible by 10");
		} else {
			System.out.println("Not divisible");
		}
	}
		
		public static void MultipleOf3n5 (int num) {
			if(num%3==0 && num%5==0) {
				System.out.println("Divisible ");
			} else {
				System.out.println("Not divisible");
			}
	}
		
		public static void MultipleOf3n5n7 (int num) {
			if(num%3==0 && num%5==0 && num%7==0) {
				System.out.println("Divisible ");
			} else {
				System.out.println("Not divisible");
			}
		}

}
