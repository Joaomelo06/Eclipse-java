package Controle;

import java.util.Scanner;

public class DesafioDiaSemana {
	
	public static void main(String[] args) {
		
//domingo -> 1
//segunda -> 2
//terça -> 3
//quarta -> 4
//quinta -> 5
//sexta -> 6 
//sabado -> 7 
	Scanner entrada = new Scanner(System.in);
	System.out.println("digite o dia da semana: ");
		
	int  DiaDaSemana = entrada.nextInt();
	
	if(DiaDaSemana > 7 || DiaDaSemana < 1 ) {
		System.out.println("Dia Invaido!");
		System.out.println("por favor informe um dia Valido!");
	}else if(DiaDaSemana == 1){
		System.out.println("hoje é domingo");
	}else if(DiaDaSemana == 2){
			System.out.println("hoje é segunda");
	}else if(DiaDaSemana == 3){
		System.out.println("hoje é terça");
	}else if(DiaDaSemana == 4){
		System.out.println("hoje é quarta");	
	}else if(DiaDaSemana == 5){
		System.out.println("hoje é quinta ");	
	}else if(DiaDaSemana == 6){
		System.out.println("hoje é sexta");
	}else {
			System.out.println("Hoje é sabadooooooooooooooooooooo!");
		}
		entrada.close(); 
	}
}
