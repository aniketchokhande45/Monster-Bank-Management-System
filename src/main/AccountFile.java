package main;
import java.io.FileWriter;
import java.io.IOException;
public class AccountFile {
	
	void writedata(CreateAccount account) {
		
		try{
			FileWriter fw=new FileWriter("Account.csv",true);
			fw.write(account.ANo+"|"+
					account.Name+"|"+
					account.Dob+"|"+
					account.Address+"|"+
					account.PNo+"|"+
					account.Pin+"|"+
					account.Balance+"\n");
			fw.close();
			System.out.println("\nAccount Creation Done.");
		}
		catch (IOException e){
			System.out.println("Error Occures!!");
		}
	}
}
