package main;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.println("\n--------------Welcome To Monster Bank--------------");

        System.out.println("\nChoose what you want to do from the following menu.");
        System.out.println("-------Menu-------");

        System.out.println("1) Create Account.");
        System.out.println("2) Display Account.");
        System.out.println("3) Deposit Money.");
        System.out.println("4) Withdraw Money.");
        System.out.println("5) Transfer Money.");
        System.out.println("6) Check Balance.");
        System.out.println("7) Search Account.");
        System.out.println("8) Update Account.");
        System.out.println("9) Delete Account.");
        System.out.println("10) Show All Account.");
        System.out.println("11) Exit.");

        while (true) {

        	 System.out.println("============================================================================");

            System.out.println("Enter your Choice: ");
            int choice = sc.nextInt();


            switch (choice) {

            case 1:
                CreateAccount C1 = new CreateAccount();
                int accountNo = C1.createaccount();

                AccountFile A1 = new AccountFile();
                A1.writedata(C1);

                DisplayAccount Ds = new DisplayAccount();
                Ds.searchacc(accountNo);
                break;


            case 2:
                DisplayAccount Dp = new DisplayAccount();
                Dp.search();
                break;


            case 3:
                Deposite DP = new Deposite();

                System.out.print("Enter Account No.: ");
                int acc = sc.nextInt();

                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();

                DP.deposit(acc, amount);
                break;


            case 4:
                Withdraw W = new Withdraw();

                System.out.print("Enter Account No.: ");
                int accw = sc.nextInt();

                System.out.print("Enter Amount: ");
                double amountw = sc.nextDouble();

                W.withdraw(accw, amountw);
                break;


            case 5:
                Transfer T = new Transfer();

                System.out.print("Enter Account No. From: ");
                int fromAcc = sc.nextInt();

                System.out.print("Enter Account No. To: ");
                int toAcc = sc.nextInt();

                System.out.print("Enter Amount: ");
                double amountt = sc.nextDouble();

                T.transfer(fromAcc, toAcc, amountt);
                break;


            case 6:
                Checkbalance C = new Checkbalance();

                System.out.print("Enter Account No.: ");
                int CAcc = sc.nextInt();

                C.checkBalance(CAcc);
                break;


            case 7:
                DisplayAccount SAcc = new DisplayAccount();

                System.out.print("Enter Account No.: ");
                int SAccNo = sc.nextInt();

                SAcc.searchacc(SAccNo);
                break;


            case 8:
                Update U = new Update();

                System.out.print("Enter Account No.: ");
                int UAcc = sc.nextInt();

                U.updateAcc(UAcc);
                break;


            case 9:
                DeleteAccount D = new DeleteAccount();

                System.out.print("Enter Account No.: ");
                int accd = sc.nextInt();

                D.deleteacc(accd);
                break;


            case 10:
                ShowallAccount S = new ShowallAccount();
                S.showAll();
                break;


            case 11:
                System.out.println("Thank you for using Monster Bank.");
                System.out.println("Exit Successfully.");
                sc.close();
                System.exit(0);
                break;


            default:
                System.out.println("Invalid Choice. Please try again.");
            }
        }
    }
}