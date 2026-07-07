package main;
import java.util.Scanner;
public class CreateAccount extends DisplayAccount{
	int ANo;
	String Name;
	int Dob;
	String Address;
	String PNo;
	int Pin;
	double Balance; 
	
	FreeAccountNo fs=new FreeAccountNo();
	
	Scanner sc=new Scanner(System.in);
	int createaccount() {
		ANo = fs.Edit();
		
		System.out.println("Enter Your Information");
		System.out.println("Name:");
		Name=sc.nextLine();
		
		System.out.println("DOB:");
		Dob=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Address:");
		Address=sc.nextLine();
		
		System.out.println("Phone No.:");
		PNo=sc.nextLine();
		
		System.out.println("The pin is an important to your account please Do not share it.");
		System.out.println("Pin:");
		Pin=sc.nextInt();
		
		Balance=0;
		
		System.out.println("Account Number:"+ANo);
		return ANo;
		}
}
