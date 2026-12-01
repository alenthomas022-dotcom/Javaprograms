package practice;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;

        while(n > 0) {

            int r = n % 10;
            sum = sum + r * r * r;
            n = n / 10;
        }

        if(sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");

	}

}
