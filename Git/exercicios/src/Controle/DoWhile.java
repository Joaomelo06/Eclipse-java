package Controle;

import java.util.Scanner;

public class DoWhile {
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		String texto = "";
		do { 
			System.out.println("fale as palavrinhas magicas...");
			System.out.println(" você quer sair? ");
			texto = entrada.nextLine();
		}while(!texto.equalsIgnoreCase("por favor"));
		
		System.out.println("obrigado ");
		entrada.close();
	}
}
