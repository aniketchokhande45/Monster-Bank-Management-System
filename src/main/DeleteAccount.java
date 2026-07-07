package main;
import java.io.*;

public class DeleteAccount {
	void deleteacc(int acc) {
		File inputFile=new File("Account.csv");
		File tempFile=new File("temp.csv");
		
		boolean found =false;
		try {
			BufferedReader br= new BufferedReader(new FileReader(inputFile));
			BufferedWriter bw= new BufferedWriter(new FileWriter(tempFile));
			String line;
			
			while((line =br.readLine()) !=null) {
				String[]data=line.split("\\|");
				int accountNo = Integer.parseInt(data[0]);
				if (accountNo==acc) {
					found=true;
					continue;
				}
				bw.write(line);
				bw.newLine();
			}
			br.close();
			bw.close();
			
			inputFile.delete();
			tempFile.renameTo(inputFile);
			
			if(found) {
				System.out.println("Account Deleted Succesuffuly.");
			}
			else {
				System.out.println("Account not Found.");
			}
		}
		
		catch (IOException e) {
			e.printStackTrace();
		}
	}
}
