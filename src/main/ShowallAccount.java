package main;

import java.io.*;

public class ShowallAccount {

    void showAll() {

        File inputFile = new File("Account.csv");

        try {

            BufferedReader br = new BufferedReader(new FileReader(inputFile));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                found = true;

                String[] data = line.split("\\|");

                System.out.println("----------------------------");
                System.out.println("Account Number : " + data[0]);
                System.out.println("Name           : " + data[1]);
                System.out.println("DOB            : " + data[2]);
                System.out.println("Address        : " + data[3]);
                System.out.println("Phone Number   : " + data[4]);
                System.out.println("PIN            : " + data[5]);
                System.out.println("Balance        : " + data[6]);
            }

            br.close();

            if (!found) {
                System.out.println("No Account Found.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}