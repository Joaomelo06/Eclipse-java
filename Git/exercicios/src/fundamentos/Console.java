package fundamentos;

import java.util.Scanner;

public class Console {
	
	public static void main(String[] args) {
		//print não tem a quebra de linha para o proximo comando
		System.out.print("bom");
		System.out.print(" dia\n");
		//println possui qubra de linha para o proximo comando
		System.out.println("bom");
		System.out.println("dia");
		//define String formatada com simbolos
		System.out.printf("megasena: %d %d %d %d %d %d",
				1, 2, 3, 4, 5, 6 );
		System.out.printf("\nsalario: R$%.2f\n", 3457.988);
		System.out.println("Nome: " + "João ");//dificil so quando é muita coisa 
		System.out.printf("Nome: %s%n", "João");//mesma merda
		
		
		Scanner entrada = new Scanner(System.in);
		
//		System.out.print("digite o seu nome: ");
//		String nome = entrada.nextLine();
//		
//		System.out.print("digite o seu Sobrenome: ");
//		String Sobrenome = entrada.nextLine();
//		
//		System.out.print("digite a sua idade: "); 
//		  int idade = entrada.nextInt();
//		
//		
////		System.out.println("\nSeu Nome de otario é : "+ nome +" " +Sobrenome);  
////		 System.out.println("sua idade em medicas de PENIS é: " + idade + "cm");
//		  
//		  System.out.printf("%s %s tem exatamente %d anos ", 
//				  nome, Sobrenome, idade);
		  entrada.close();
		  System.out.print("digite seu salario: "); 
		  Float salario = entrada.nextFloat();
		  
		  System.out.printf("seu salario é de R$%.2f ",  salario );
		  
		  
			}
	
}
