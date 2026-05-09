package com.banking.main;
import com.banking.dao.AccountDAO;
import java.util.Scanner;

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();
        
        while(true) {
            System.out.println("\n--- ONLINE BANKING SYSTEM ---");
            System.out.println("1. Open Account\n2. Deposit\n3. Withdraw\n4. Check Balance\n5. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            
            try {
                switch(choice) {
                    case 1:
                        System.out.print("Full Name: "); sc.nextLine(); String name = sc.nextLine();
                        System.out.print("Email: "); String email = sc.next();
                        System.out.print("Phone: "); String phone = sc.next();
                        System.out.print("Acc Number (Long): "); long acc = sc.nextLong();
                        System.out.print("Initial Deposit: "); double bal = sc.nextDouble();
                        dao.createAccount(acc, name, email, phone, "SAVINGS", bal);
                        System.out.println("Account Created Successfully!");
                        break;
                    case 2:
                        System.out.print("Acc Number: "); long a2 = sc.nextLong();
                        System.out.print("Amount to Deposit: "); double d = sc.nextDouble();
                        dao.updateBalance(a2, d, "DEPOSIT");
                        System.out.println("Deposit Successful!");
                        break;
                    case 3:
                        System.out.print("Acc Number: "); long a3 = sc.nextLong();
                        System.out.print("Amount to Withdraw: "); double w = sc.nextDouble();
                        if(dao.getBalance(a3) < w) throw new Exception("Insufficient Balance!");
                        dao.updateBalance(a3, -w, "WITHDRAWAL");
                        System.out.println("Withdrawal Successful!");
                        break;
                    case 4:
                        System.out.print("Acc Number: "); long a4 = sc.nextLong();
                        System.out.println("Available Balance: " + dao.getBalance(a4));
                        break;
                    case 5:
                        System.out.println("Exiting... Thank you!");
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
