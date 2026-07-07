package main;

import java.io.*;
import java.util.Scanner;

public class Update {

    void updateAcc(int acc) {

        File inputFile = new File("Account.csv");
        File tempFile = new File("temp.csv");

        boolean found = false;

        Scanner sc = new Scanner(System.in);

        try {

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                int accountNo = Integer.parseInt(data[0]);

                if (accountNo == acc) {

                    found = true;

                    System.out.println("Enter New Name:");
                    data[1] = sc.nextLine();

                    System.out.println("Enter New Address:");
                    data[3] = sc.nextLine();

                    System.out.println("Enter New Phone Number:");
                    data[4] = sc.nextLine();

                    String updatedLine = String.join("|", data);

                    bw.write(updatedLine);
                    bw.newLine();

                } 
                else {

                    bw.write(line);
                    bw.newLine();

                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);


            if(found)
                System.out.println("Account Updated Successfully.");
            else
                System.out.println("Account Not Found.");

        } 
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}