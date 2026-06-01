package com.practice.if_else;

import java.util.Scanner;

public class Digits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		TwoDigits(num);
		ThreeDigits(num);
		ThreeDigitsMultOF10(num);
		ThreeDigitsMultOF2_5_10(num);
		sc.close();
	}
	
	
	
	
	public static void TwoDigits(int num) {
		if(num>=10 && num<100) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}
	
	public static void ThreeDigits(int num) {
		if(num>=100 && num<1000) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}
	
	public static void ThreeDigitsMultOF10(int num) {
		if(num>=100 && num<1000 && num%10==0) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}
	
	public static void ThreeDigitsMultOF2_5_10(int num) {
		if(num>=100 && num<1000 && num%2==0 && num%5==0 && num%10==0 ) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	}

}
