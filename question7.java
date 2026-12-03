package Workshop;

import java.util.Scanner;

public class question7 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter time period: ");
        double time = input.nextDouble();

        double interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest: " + interest);

        input.close();
    }
	
}
