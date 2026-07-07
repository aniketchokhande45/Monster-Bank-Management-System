package main;

import java.io.*;

public class Checkbalance {

    void checkBalance(int acc) {

        File inputFile = new File("Account.csv");

        boolean found = false;

        try {

            BufferedReader br = new BufferedReader(new FileReader(inputFile));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                int accountNo = Integer.parseInt(data[0]);

                if (accountNo == acc) {

                    found = true;

                    System.out.println("Account Number : " + data[0]);
                    System.out.println("Account Holder : " + data[1]);
                    System.out.println("Current Balance: ₹" + data[6]);

                    break;
                }
            }

            br.close();

            if (!found) {
                System.out.println("Account Not Found.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}