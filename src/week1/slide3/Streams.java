package week1.slide3;

import java.io.*;
import java.util.Scanner;

public class Streams {

	public static void main(String[] args) {
		
		/*
		// Writing to the file
		
		PrintWriter outputStream = null;
		Scanner keyboard = new Scanner(System.in);
		
		try {
			outputStream = new PrintWriter(
					// second parameter: true -> do not create a new empty file, append the current one.
					new FileOutputStream("src/week1/slide3/example-1.txt", true));
			
			System.out.println("Enter three lines of text:");
			String line = null;
			int count;
			
			for (count=1; count<=3; count++) {
				line = keyboard.nextLine();
				outputStream.println(count + " " + line);
			}
		}
		// creating a file can cause the FileNotFoundException if the new file cannot be made
		catch(FileNotFoundException e) {
			System.out.println("Error opening the file out.txt. " 
					+ e.getMessage());
			System.exit(0);
		}
		finally {
			if (outputStream != null) {
				outputStream.close();
				System.out.println("... written to out.txt.");
			}
			keyboard.close();
		}
		*/
		
		// Reading a file name from the keyboard
		
		String filename = null;
		try {
			Scanner keyboard = new Scanner(System.in);
			// example input: src/week1/slide3/example-1.txt
			System.out.println("Enter the filename:");
			filename = keyboard.next();
			
			BufferedReader inputStream = new BufferedReader(
					new FileReader(filename));
			String line = null;
			line = inputStream.readLine();
			System.out.println("The first line in " + filename + " is: " + line);
			inputStream.close();
			keyboard.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("File " + filename + " not found.");
		}
		catch(IOException e) {
			System.out.println("Error reading from file " + filename);
		}
		
		
	}

}
