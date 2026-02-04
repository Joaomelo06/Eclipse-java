package ExercicioControle;

import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("escreva um numero: ");
		int numero = entrada.nextInt();
		if (numero %2 == 0) {
			System.out.println("esse numero é par");
			
		 } else {
			 System.out.println("numero primo");
		 }
			 if(numero <= 10 || numero >= 0){
			 System.out.println("numero valido" );
			
		}else {
			System.out.println("numero invalido");
		}
	
		System.out.println(numero);
		
	;
		
		
		
		
		entrada.close();
	}
}
