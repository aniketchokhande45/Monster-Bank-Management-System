package main;
import java.io.*;
import java.util.Scanner;
public class DisplayAccount {
	void search() {
	int SANo;
	System.out.println("Enter Account Number:");
	Scanner sc=new Scanner(System.in);
	SANo=sc.nextInt();
	searchacc(SANo);
	}
	void searchacc(int SANo) {
		
		try {
			BufferedReader br= new BufferedReader(new FileReader("Account.csv"));
			String line;
			boolean found=false;
			
			while((line =br.readLine()) !=null) {
				String[]data = line.split("\\|");
				
				if(Integer.parseInt(data[0]) == SANo) {
					System.out.println("Account Found!");
					System.out.println("Account Number:"+data[0]);
					System.out.println("Name:"+data[1]);
					System.out.println("DOB:"+data[2]);
					System.out.println("Address:"+data[3]);
					System.out.println("Phone No.:"+data[4]);
					System.out.println("Pin:"+data[5]);
					System.out.println("Balance"+data[6]);
					found=true;
					break;
				}
			}
			br.close();
			if(!found) {
				System.out.println("Account not found.");
			}
		}
		catch (IOException e) {
			System.out.println("Error:"+e.getMessage());
		}
	}
	
}

































