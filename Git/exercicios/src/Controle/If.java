package Controle;

import java.util.Scanner;

public class If {
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("informe a media: ");
		double media = entrada.nextDouble();
		
		if(media <= 10 && media >= 7.0) {
		  	System.out.println("aprovado!");
		  	System.out.println("parabbens");
		}
		if(media < 7 && media >= 5) {
			System.out.println("você esta de recuperação");
		}
		
		if(media < 5 && media >= 0) {
			System.out.println("ta fudido parceiro, so ano que vem");
		}
		else {
			System.out.println("nota invalida");
		}
		
		
		entrada.close();
	}
}
