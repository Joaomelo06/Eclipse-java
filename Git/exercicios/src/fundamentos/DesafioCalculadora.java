package fundamentos;

import java.util.Scanner;


public class DesafioCalculadora {
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("digite o seu primeiro numero");
		 double num1 = entrada.nextDouble(); 
		 
		 System.out.println("digite o segundo nuemro  numero ");
		 double num2 = entrada.nextDouble();
		 
		 System.out.println("escolha o tipo de operação que deseja realizar: 1) adição "
		 		+ " 2) subtração "
		 		+ " 3) multiplicação "
		 		+ " 4) divisão ");
		 
		 String opcao = entrada.next();
		 
		 double adicao = num1 + num2;
		 double subtracao = num1 - num2;
		 double multiplicacao = num1 * num2;
		 double divisao = num1 / num2;
		 double verificacao = num1 % num2;
				 

		 String resultado = opcao.equals("1")? String.valueOf(adicao):
				 			opcao.equals("2")? String.valueOf(subtracao):
				 			opcao.equals("3")? String.valueOf(multiplicacao):
				 			opcao.equals("4")? String.valueOf(divisao):
				 			opcao.equals("5")? String.valueOf(verificacao):"opção invalida";	
		 
		 
		 System.out.print(" resultado da operação é " + resultado);
		
	
		
	entrada.close();
		 
		
		
	}
	
}
