package Controle;

import java.util.Scanner;

public class DesafioWhile {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		int quantidadedenotas = 0;
		double nota = 0;
		double total = 0;
		
		while(nota != -1) {
			System.out.print("informe a nota (ou -1 p/ sair: ");
			nota = entrada.nextDouble();
			
			if(nota <= 10 && nota >= 0) {
			total += nota;
			quantidadedenotas++;
			}else if(nota != -1) {
				System.out.println("nota invalida seu animal!!!! ;D");
			}
		}
		
		//calcular a media
		
		double media = total / quantidadedenotas;
		System.out.println("média = " + media);
			entrada.close();
	}
}
