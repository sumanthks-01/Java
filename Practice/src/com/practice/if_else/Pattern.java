package com.practice.if_else;

import java.util.Scanner;

public class Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
			
//		square(n);
		hollowSqure(n);
	}
	
	
	public static void square( int size) {
		for (int i = 0; i <size; i++) {
			for(int j=0;j<size;j++) {
				System.out.print("* ");   
				
			}
			System.out.println();
		}
		
	}
	
	
	public static void hollowSqure(int size) {
		for(int i=0;i<size;i++) {
			for(int j=0;j<size;j++) {
				if(i==0 || i==size-1 || j==0|| j==size-1) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
