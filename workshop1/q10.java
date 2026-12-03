package workshop1;

import java.util.Scanner;

public class q10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter quality: ");
		int quality = sc.nextInt();
		
		System.out.println("Enter price per item: ");
		double price = sc.nextDouble();
		
		double totalcost = quality * price;
		
		System.out.println("Total cost: " + totalcost);
		
		sc.close();
	}

}
