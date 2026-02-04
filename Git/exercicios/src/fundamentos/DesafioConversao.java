package fundamentos;

import java.util.Scanner;

public class DesafioConversao {
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
	
		
		System.out.println("digite seu salario do mês 1: ");
		String salario1 =   entrada.nextLine();
		
		System.out.println("digite seu salario do mês 2");
		String salario2 = entrada.nextLine();
		
		System.out.println("digite seu salario do mês 3");
		String salario3 = entrada.nextLine();
		
		//aceita o "," e o "."
		salario1 = salario1.replace(",", ".");
        salario2 = salario2.replace(",", ".");
        salario3 = salario3.replace(",", ".");
		
		
		Float con1 = Float.parseFloat(salario1);
		Float con2 = Float.parseFloat(salario2);
		Float con3 = Float.parseFloat(salario3);
		
		double  soma = con1 + con2 + con3;
		double media = soma / 3;
		
		System.out.printf("o valor da soma dos seus salarios é R$ %.2f:\n", soma);
	    System.out.printf("A média dos 3 meses de salario é de R$ %.2f:", media);
		
		entrada.close();
	}

	
}
