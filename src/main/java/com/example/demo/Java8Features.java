package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Java8Features {
	
	
	public static void main(String[] args) {
//		@FunctionalInterface
//		interface Attendancce {
//			void mark();
//		}
//		Attendancce g = () -> System.out.println("Attendance mark");
//		g.mark();	
		
//		@FunctionalInterface
//		interface Notification{
//			void send();
//		}
//		
//		Notification n  = () -> System.out.println("Your sessoin will be start in 1 hour");
//		System.err.println("Your session will be start in 1 hour");
//		n.send();		
		
		// without Stream API
		
//		ArrayList<Integer> marks =  new ArrayList<>();
//		marks.add(50);
//		marks.add(90);
//		marks.add(40);
//		marks.add(30);
//		for(Integer m:marks) {
//			if(m > 30) {
//				System.out.println("Greater than 50 : " + m );
//			}
//		}
		
		// With Stream API 
		int[] marks = {100,30,90,40,50};

		Arrays.stream(marks)
		      .filter(m -> m > 60)
		      .forEach(System.out::println);
		Arrays.stream(marks)
				.map(m->m+5)
				.forEach(System.out::println);
		// Sorted
		Arrays.stream(marks)
				.sorted()
				.forEach(System.out::println);
		// Count
		long count =Arrays.stream(marks).count();
		System.out.println("Students count : "+ count );
		
		// Distinct
		Arrays.stream(marks)
				.distinct()
				.forEach(System.out::println);

		//  limit
		Arrays.stream(marks)
		.limit(2)
		.forEach(System.out::println);
		
		// Max
		int max = Arrays.stream(marks)
						.max()
						.getAsInt();
		System.out.println("Max value is : " + max);
		
		// Min
		int min = Arrays.stream(marks)
				.min()
				.getAsInt();
		System.out.println("Max value is : " + min);
		
		// reduce
		int total = Arrays.stream(marks)
				.reduce(0,(a,b)->a+b);
		System.out.println("Total value is : "+total);
		
		
		
		Arrays.stream(marks)
				.filter(m->m>=50) // 100,90,50
				.map(m->m+5) // 105,95,55
				.sorted() // 55,95,105
				.forEach(System.out::println);
		
	}

}
