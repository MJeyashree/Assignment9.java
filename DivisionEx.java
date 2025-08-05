import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/* 1. Program to check if person is eligible to vote or not.
int[] arr = {2, 5, 1, 4, 0, 7};
int quotient = arr[7] / arr[4];
Develop a Java program which handles any unexpected situations that may arise during execution.

2. Demonstrate multiple catch blocks: accept two numbers as strings, then convert them to integers, and perform division, and catch the 
following exceptions: InputMismatchException, NumberFormatException, ArithmeticException and Exception.

3. Write a program to illustrate how to throw a ClassNotFoundException.

4. Write a method to parse a string to an integer. Throw an exception if the string is not a valid number. Handle it using try-catch.

5. Create a program where try block contains a return statement. Ensure that finally block executes before the method returns. Show this with output.

6. Write a Java program to accept a 4-digit ATM PIN from the user and validate whether it meets the following conditions:
--->It must be exactly 4 digits long.
--->It should contain only numeric characters.
--->It must not start with 0.
Display an appropriate message whether the PIN is valid or invalid.

7. Write a Java program that shows exception propagation across multiple methods (method1 calls method2 calls method3, which throws the exception). Handle the exception in method1.

8. Design a login system that throws AuthenticationException if the username or password is incorrect. Handle it and display a login failure message.

9. Create a method to read a file from disk. Handle FileNotFoundException and IOException using try-catch-finally.

10. Write a Java program to manage a voting system where a person must be at least 18 years old to be eligible to vote. Use a custom exception to handle the scenario when an ineligible person tries to register for voting. Display appropriate messages for eligible and ineligible voters
*/
/* 1.int[] arr = {2, 5, 1, 4, 0, 7};
     int quotient = arr[7] / arr[4];
     Develop a Java program which handles any unexpected situations that may arise during execution. */

class DivisionEx{
	public static void main(String[] args){
		int[] arr={2,5,1,4,0,7};
		try{
			int quotient = arr[7]/arr[4];
			System.out.println("The Quotient is : " + quotient);
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Error: Array Index out of bound Exception" + e.getMessage());
		}catch(ArithmeticException e){
			System.out.println("Error:Division by Zero Error" + e.getMessage());
		}catch(Exception e){
			System.out.println("Error:Unexpected Error " + e.getMessage());
	    }		
	}
}

    /*      OUTPUT
	Error: Array Index out of bound ExceptionIndex 7 out of bounds for length 6   */
	
	
/* 2. Demonstrate multiple catch blocks: accept two numbers as strings, then convert them to integers, and perform division, and catch the 
following exceptions: InputMismatchException, NumberFormatException, ArithmeticException and Exception.*/

class MultyCatch{
	public static void main(String[] args){

		try{
				String s1="100";
		         String s2="0";
			int n1=Integer.parseInt(s1);
			int n2=Integer.parseInt(s2);
			int result = n1/n2;
			System.out.println("Result : " + result);
		}
		catch(InputMismatchException e){
			System.out.println("Input Missmatch Exception : Invalid Input"+e.getMessage());
		}
		catch(NumberFormatException e){
			System.out.println("Number Format Exception : Pls Enter a Valid Input"+e.getMessage());
		}
		catch(ArithmeticException e){
			System.out.println("Arithmetic Exception : Cannot Divide by Zero"+ e.getMessage());
		}
		catch(Exception e){
			System.out.println("Exception : Unexpected Error Occured"+e.getMessage());
		}
	}
}

        /*                    OUTPUT 
	   Arithmetic Exception : Cannot Divide by Zero/ by zero   */

			
/* 3. Write a program to illustrate how to throw a ClassNotFoundException.*/

class ClassNotFound{
	public static void main(String[] args){
		try{
			System.out.println(Class.forName("ClassNotFound"));
			System.out.println(Class.forName("Sindhu"));
			System.out.println(Class.forName("Nandhu"));
		}
		catch(ClassNotFoundException e){
			System.out.println("Error : ClassNotFoundException : " + e.getMessage());
		}
	}
}

          /*  OUTPUT
		  class ClassNotFound
          Error : ClassNotFoundException : Sindhu   */

// 4.Write a method to parse a string to an integer. Throw an exception if the string is not a valid number. Handle it using try-catch.

class StrToInt{
	static int parseStrToInt(String string){
		try{
			System.out.print("Successfully Converted :");
			return Integer.parseInt(string);
		}catch(NumberFormatException e){
			System.out.println("Invalid,String can't be Converted to Int " + string);
		    return 0;
		}
	}
	public static void main(String[] args){
		System.out.println(parseStrToInt("321"));
		System.out.println(parseStrToInt("xyz"));
	}
}

      /*     OUTPUT
	Successfully Converted :321
	Successfully Converted :Invalid,String can't be Converted to Int xyz
*/

//5. Create a program where try block contains a return statement. Ensure that finally block executes before the method returns. Show this with output.

class StudTeach{
	static String studMarks(){
		try{
			System.out.println("Teacher Give 98 Mark for Student");
			return "Student got 98 Marks";
		}
		finally{
			System.out.println("Teacher Sign the Answer Sheet");
		}
	}
	public static void main(String[] args){
		System.out.println("Result : " + studMarks());
	}
}

           /*  OUTPUT
		Teacher Give 98 Mark for Student
		Teacher Sign the Answer Sheet
		Result : Student got 98 Marks   */

/*6.Write a Java program to accept a 4-digit ATM PIN from the user and validate whether it meets the following conditions:
--->It must be exactly 4 digits long.
--->It should contain only numeric characters.
--->It must not start with 0.
Display an appropriate message whether the PIN is valid or invalid.*/

class AtmPin{
	static boolean isValidNum(String pin){
		try{
		    if(pin.length() != 4){
				return false;
		    }
			if(pin.charAt(0)=='0'){
				return false;
		    }
		    for(int i=0; i < pin.length(); i++){
				//if(pin.charAt(i) > 49 && pin.charAt(i) < 57){
				if(!Character.isDigit(pin.charAt(i))){
					return false;
			    }
		    }
		    return true;
        }catch(Exception e){
			System.out.println("Exception Occured " + e.getMessage());
			return false;
		}
	}
	public static void main(String[] args){
		String pin=null; //throwing Exception
		String pin1="ABCD";     // Not Valid
		String pin2="9893";   // Valid
		if(isValidNum(pin)){
			System.out.println("The PIN is Valid");
		}else{
			System.out.println("The PIN is Not Valid");
		}
	}
}
         /*    OUTPUT
	 Exception Occured Cannot invoke "String.length()" because "<parameter1>" is null
The PIN is Not Valid    */

  
/*7.Write a Java program that shows exception propagation across multiple methods (method1 calls method2 calls method3, which throws the 
exception). Handle the exception in method1. */

class ExceptionPropagation{
	static void wordLen(){
		String word = null;
		System.out.println(word.length());
	}
	static void wordLen1(){
		wordLen();
	}
	static void wordLen2(){
		try{
			wordLen1();
		}
		catch(NullPointerException npe){
			System.out.println("Exception Handled in WordLen2 " + npe.getMessage());
		}
	}
	public static void main(String[] args){
		wordLen2();
	}
}

    /*      OUTPUT
	Exception Handled in WordLen2 Cannot invoke "String.length()" because "<local0>" is null   */
	
/*8.Design a login system that throws AuthenticationException if the username or password is incorrect. Handle it and display a login failure 
message. */

class Authentication{
	public static void main(String[] args){
		String userName="JsriMadhav";
	    String passWord="krish25@";
	    Scanner scan=new Scanner(System.in);
	    try{
			System.out.println("Enter User Name : ");
	        String uName=scan.nextLine();
		    if(!userName.equals(uName)){
				throw new Exception("Incorrect User Name");
		    }
	        System.out.println("Enter the Password : ");
		    String pWord=scan.nextLine();
		    if(!passWord.equals(pWord)){
				throw new Exception("Incorrect Password");
		    }
		    System.out.println("Authentication Successfully");
	    }
	    catch(Exception e){
			System.out.println("Unauthorized Access : " + e.getMessage());
	    }
	    System.out.println("Executed Successfully");
    }
}
		/*   OUTPUT 
	Enter User Name :
	JsriMadhav
	Enter the Password :
	Krish25
	Unauthorized Access : Incorrect Password
	Executed Successfully    */


/*9.Create a method to read a file from disk. Handle FileNotFoundException and IOException using try-catch-finally. */

class ReadFile{
	public static void main(String[] args){
		try{
			FileReader fRead=new FileReader("C:\\Users\\ELCOT\\Desktop\\myGit\\java\\array.java");
            int rData=fRead.read();
			System.out.println("File Reading Successfully");
		}catch(FileNotFoundException fnfe){
			System.out.println("Error Found: " + fnfe.getMessage());
		}catch(IOException ioe){
			System.out.println("IO Exception :" + ioe.getMessage());
		}
	}
}

       /* OUTPUT
	File Reading Successfully   */
	
/* 10. Write a Java program to manage a voting system where a person must be at least 18 years old to be eligible to vote. Use a custom 
exception to handle the scenario when an ineligible person tries to register for voting. Display appropriate messages for eligible and 
ineligible voters . */

class VotingSystem{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Age : ");
		int age = scan.nextInt();
		try{
			if(age < 18){
				throw new Exception("Under 18's are Not Eligible to Vote");
	        }else{
				System.out.println("You are Eligible to Vote");
		    }
	    }catch(Exception e){
			System.out.println("Error : " +e.getMessage());
		}finally{
			scan.close();
		}
	}
}

     /*   OUTPUT
	 
	Enter Your Age :23
	You are Eligible to Vote	
	Enter Your Age :17
	Error : Under 18's are Not Eligible to Vote
	




