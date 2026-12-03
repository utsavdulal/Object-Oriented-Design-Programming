package workshop1;

import java.util.Scanner;

public class q9 {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the radius of circle: ");
		int radius = sc.nextInt();
		
		double area = 22.0 / 7 * radius * radius;
		System.out.println("Area of circle : " + area);
		
		sc.close();
		
	}

}
