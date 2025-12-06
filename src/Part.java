import java.util.Locale;
import java.util.Scanner;

public class Part {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int cod1, unit1, cod2, unit2;
		double price1, price2;
		
		
		cod1 = sc.nextInt();
		unit1 = sc.nextInt();
		price1 = sc.nextDouble();
		
		cod2 = sc.nextInt();
		unit2 = sc.nextInt();
		price2 = sc.nextDouble();
		
		
		
		
		double result = (unit1 * price1) + (unit2 * price2);
		
		System.out.printf("AMOUNT TO PAY %.2f%n", result);
		
		
		sc.close();

	}

}
