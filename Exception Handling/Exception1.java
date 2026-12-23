// -------------------Exception handling------------


//  What Is Exception Handling?
// Exception Handling is a mechanism in Java used to handle runtime problems and maintain the normal flow of program execution.
// Java provides five important keywords for exception handling:
// 1.	try
// 2.	catch
// 3.	finally
// 4.	throw
// 5.	throws
// Each keyword has a specific purpose.

//  Why Do We Use Exception Handling?
// Exception Handling is used for the following reasons:
// 1.	To prevent abnormal program termination where recovery is possible.
// 2.	To maintain the normal flow of program execution.
// 3.	To handle runtime problems.
// 4.	To provide meaningful error messages.
// 5.	To separate error-handling code from normal program logic.
// 6.	To propagate exceptions between methods.
// 7.	To release resources properly.
// 8.	To improve application reliability and maintainability.


//-----------------------------------------------------------------


//  Types of Exceptions in Java
// Java exceptions are commonly classified into two major categories:
// 1.	Checked Exceptions      2. Unchecked Exceptions

//  Checked Exceptions
// Checked Exceptions are exceptions that the compiler checks at compile time.
// The programmer must either:
// •	Handle the exception using try-catch, or
// •	Declare it using throws.


//  Unchecked Exceptions
// Unchecked Exceptions are exceptions that are not checked by the compiler.
// They generally occur due to programming mistakes or invalid operations during runtime.
// Examples:
// •	ArithmeticException
// •	NullPointerException
// •	ArrayIndexOutOfBoundsException
// •	NumberFormatException
// •	ClassCastException


// Example of Exception Handling in Java


// import java.io.*;
// import java.io.BufferedReader;
// import java.io.InputStreamReader;


// public class Exception1 {

// 	public static void main(String[] args) throws Exception {
		
// 		try {
// 			int a = 10;
// 			int b = 0;
// 			int c = b/a;
			
// 			System.out.println("C = " + c);
			
// 		}
// 		catch(Exception e)
// 		{
// 			System.out.println("Error is " + e);
// 		}
		
// 		finally {
// 			System.out.println("Re-Check the code ");
// 		}
		
		
// 		for(int i=0; i<10; i++) {
			
// 			System.out.println(i);
// 			Thread.sleep(1000);
			
// 			try {
// 			System.out.println(i);
// 			Thread.sleep(1000);
// 			}
// 			catch(Exception e) {
// 				System.out.println(e);
