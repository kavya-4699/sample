package com.example.demo;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class ExceptionHandling {
	
	public static void main(String[] args) {
//		try {
//			int result = 10/0;			
//			System.out.println("The result is " + result );
//		}catch(Exception e){
//			System.out.println("Cannot divide by zero");
//		}finally {
//			System.out.println("This default");
//		}
		try {
			// Write file
			FileWriter fw = new FileWriter("student.txt");
			fw.write("kavya");
			fw.close();
			System.out.println("Data saved");	
			
			// Read file
			FileReader  fr = new FileReader("student.txt");
			int ch;
			while((ch = fr.read())!= -1) {
//				System.out.print((char)ch); 
				System.out.println((char)ch); 
			}
			fr.close();
			
			// File creation
			File file=new File("student.txt");
			if(file.createNewFile()) {
				System.out.println("File created");				
			}
			
			// Delete File
			if(file.delete()) {
				System.out.println("File deleted");
			}
		}catch(Exception e) {
			System.out.println("Error");
		}
	}

}


