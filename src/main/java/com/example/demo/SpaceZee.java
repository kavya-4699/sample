package com.example.demo;

public class SpaceZee {
	public static void main(String[] args) {
		int rollnum;
		String name;
		String department;
		double cgpa;
		SpaceZee s1=new SpaceZee(); 
		SpaceZee s2 = new SpaceZee();
		int a = 10;
		int b = 40;
		int c = a+b;
		int age_ram = 21;
		int age_kumar = 20;
		int total_age = age_ram + age_kumar;
// Arithmetic operator: 
		System.out.println("result : "+ a+b);
		System.out.println(c);
		
// Relational operator: <,>,<=,>=,==,!=
		
		if(c > 50) {
			System.out.println("If statisfied");			
		}else if(c < 50) {
			System.out.println("Else if condition satisfied");
		}else if(c <= 50) {  
			System.out.println("Else if another condition satisfied");
		}else {
			System.out.println("If not satisfied");
		}
	
//	 Logical  operator	
		System.out.println("Total age is : " + total_age );
		if(total_age == 30) {
			System.out.println("The age is (if)  ") ;
		}else if(total_age == 30 || total_age >= 50) {
			System.out.println("The else if age condition is satisfied");
		}else if(total_age <= 50 || total_age >= 50) {
			System.out.println("The second (age) else if is satisfied");
		}
		else {
			System.out.println("The age is grater than of out expected output");
		}
		
		
// Switch statement
		int d = 1;
		int e = 2;
		int choice = d+e;
		
		switch(choice) {
			case 1:
				System.out.println("Atendance");
				break;
				
			case 2:
				System.out.println("Marks");
				break;
			
			case 3:
			 System.out.println("fees");
			 break;
			 
			case 4 : 
				System.out.println("Registrtion");
				break;
			 
			default:
				System.out.println("Invalid choice");
		}
		
//		 Loops
		
		for(int i =1; i< 100;i++) {
			System.out.println("Employee " + i);			
		}
//		 print roll numbers
		for(int j = 1;j<=60;j++) {
			System.out.println("Student roll number " + j);
		}
		
		// while loop 
		boolean pinIncorrect = true;
		while(pinIncorrect) {
			System.out.println("PIN invalid");
			pinIncorrect =false;
		}
		
//		do-while loop 
		boolean Loginfailed = true;
		do {
			System.out.println("Login attempt");
			Loginfailed = false;
		}while(Loginfailed);
		
		
	}
	
}


