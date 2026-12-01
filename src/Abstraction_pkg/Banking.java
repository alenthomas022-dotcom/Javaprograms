package Abstraction_pkg;

import java.util.Scanner;

interface Bank
{
   abstract public void Account_details();
   abstract public void Balance();
   abstract public void Deposit();
   abstract public void Withdraw();
}

class SBI implements Bank {

    Scanner sc = new Scanner(System.in);

    String name;
    int accno;
    String bankname = "SBI";

    double balance = 5000;
    double minbalance = 500;

    public void Account_details() {

        System.out.print("Enter Name: ");
        name = sc.next();

        System.out.print("Enter Account Number: ");
        accno = sc.nextInt();

        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accno);
        System.out.println("Bank Name: " + bankname);
    }

    public void Balance() {

        System.out.println("Available Balance: Rs." + balance);
    }

    public void Deposit() {

        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        balance = balance + amount;

        System.out.println("Deposited: Rs." + amount);
        System.out.println("Available Balance: Rs." + balance);
    }

    public void Withdraw() {

        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if(balance - amount >= minbalance) {

            balance = balance - amount;

            System.out.println("Withdrawn: Rs." + amount);
            System.out.println("Available Balance: Rs." + balance);
        }
        else {
            System.out.println("Insufficient balance");
            System.out.println("Available Balance: Rs." + balance);
        }
    }
}

public class Banking {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        SBI obj = new SBI();

	        String choice;

	        System.out.println("Welcome to SBI");

	        do {

	            System.out.println();
	            System.out.println("Choose an option");
	            System.out.println("1. Account details");
	            System.out.println("2. Balance");
	            System.out.println("3. Deposit");
	            System.out.println("4. Withdraw");

	            int option = sc.nextInt();

	            switch(option) {

	                case 1:
	                    obj.Account_details();
	                    break;

	                case 2:
	                    obj.Balance();
	                    break;

	                case 3:
	                    obj.Deposit();
	                    break;

	                case 4:
	                    obj.Withdraw();
	                    break;

	                default:
	                    System.out.println("Invalid option");
	            }

	            System.out.print("Do you want to do another operation? (yes/no): ");
	            choice = sc.next();

	        } while(choice.equalsIgnoreCase("yes"));

	        System.out.println("Thank you..");
	    }

	}

