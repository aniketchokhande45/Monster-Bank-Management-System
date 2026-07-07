package main;

import java.io.*;

public class Transfer{

    void transfer(int fromAcc, int toAcc, double amount) {

        File inputFile = new File("Account.csv");
        File tempFile = new File("temp.csv");

        boolean senderFound = false;
        boolean receiverFound = false;

        try {

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                int accountNo = Integer.parseInt(data[0]);
                double balance = Double.parseDouble(data[6]);

              
                if (accountNo == fromAcc) {

                    senderFound = true;

                    if (balance >= amount) {

                        balance = balance - amount;
                        data[6] = String.valueOf(balance);

                    } else {
                        System.out.println("Insufficient Balance.");
                    }

                }

                else if (accountNo == toAcc) {

                    receiverFound = true;

                    balance = balance + amount;
                    data[6] = String.valueOf(balance);
                }

                bw.write(String.join("|", data));
                bw.newLine();
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (!senderFound)
                System.out.println("Sender Account Not Found.");

            else if (!receiverFound)
                System.out.println("Receiver Account Not Found.");

            else
                System.out.println("Money Transferred Successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}