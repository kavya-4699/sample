package com.example.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;


public class StudentEx {

    String name;

    static String collegeName = "ABC engineering college";
    StudentEx(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("CollegeName : " + collegeName );

    }

    public static void main(String[] args) {

//        Student s1 = new Student("Kavya");
//        Student s2 = new Student("priya");
//        s1.display();
//        s2.display();
    	
    	ArrayList<String> student = new ArrayList<>(); // Maintain order, allows duplicate
		    student.add("kavya");
		    student.add("priya");
		    student.add("Roopasri");
		    student.add("kavya");
		    student.add("sneha");
//		    System.out.println("students list : " + student);
//		    student.remove("priya");
//		    System.out.println("students list : " + student);
		    try {
		    	System.out.println(student.get(6));
		    }catch(IndexOutOfBoundsException e) {
		    	System.out.println("Student records not found");
		    }
//    	HashSet<String> clubs= new HashSet<>(); // Will not maintain order, dont allow duplicates
//	    	clubs.add("music");
//	    	clubs.add("dance");
//	    	clubs.add("music");
//	    	clubs.add("drinks");
//	    	System.out.println("clubs inside : " + clubs);
//	    HashMap<Integer,String> colleges = new HashMap<>(); // simlar to arraylist
//	    	colleges.put(1,"ABC engineering college");
//	    	colleges.put(2, "ABC Arts");
//	    	colleges.put(3, "Dentist college");
//	    	colleges.put(4, "ABC engineering college");
//	    	System.out.println("College list : "+ colleges);
//	    Queue<String> fees=new LinkedList<>(); // maintain order,allows duplicate
//		    fees.add("Thilothamma");
//		    fees.add("lalitha");
//		    fees.add("Jai");
//		    fees.add("lalitha");
//		    System.out.println("Students fees : " + fees);
		    // arraylis,hashmap,queue these are similar.
	    
	    
	    	
    }

}