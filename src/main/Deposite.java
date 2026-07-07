package main;

import java.io.*;

public class Deposite {

    void deposit(int acc, double amount) {

        File inputFile = new File("Account.csv");
        File tempFile = new File("temp.csv");

        boolean found = false;

        try {
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                int accountNo = Integer.parseInt(data[0]);

                if (accountNo == acc) {

                    found = true;

                    double balance = Double.parseDouble(data[6]);

                    balance = balance + amount;

                    data[6] = String.valueOf(balance);

                    String updatedLine = String.join("|", data);

                    bw.write(updatedLine);
                    bw.newLine();

                } else {

                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) {
                System.out.println("Amount Deposited Successfully.");
            } else {
                System.out.println("Account Not Found.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}