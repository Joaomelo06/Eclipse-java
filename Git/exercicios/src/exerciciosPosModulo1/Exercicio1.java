package exerciciosPosModulo1;

import java.util.Scanner;

public class Exercicio1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("diga a temperatura");
		double farenhenit = sc.nextDouble();

		double celsius = (farenhenit - 32) * 5 / 9;

		System.out.printf("a temperatura em %.2f °C%n", celsius);

		sc.close();

	}

}
