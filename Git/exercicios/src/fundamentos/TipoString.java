package fundamentos;

public class TipoString {
	
	public static void main(String[] args) {
		System.out.println("olá pessoal ".charAt(1));
		
//		String s = "Boa tarde";
//		System.out.println(s.concat("!!!!!!!!!!!"));
//		System.out.println(s + "!!!!");
//		System.out.println(s.startsWith("Boa"));
//		System.out.println(s.toLowerCase().startsWith("boa"));
//		System.out.println(s.toUpperCase().endsWith("TARDE"));
//		System.out.println(s.length());
//		System.out.println(s.toLowerCase().equals("boa tarde"));
//		System.out.println(s.equalsIgnoreCase("boa tarde"));

		var nome = "pedro";
		var sobrenome = "santos";
		var idade = 31;
		var salario = 1890.987;
		// \n -> quebra de linha 
		System.out.println("Nome: " + nome + "\nSobrenome: "+ sobrenome + "\nidade: " + idade + "\nsalario: "+ salario  );
		//%f colocasse .2 ou .x para a quantidade de casas depois da virgula/ponto
		System.out.printf("O senhor %s %s tem %d anos e ganha R$%.2f.", nome, sobrenome, idade, salario );
		
//		String frase = String.format("\nO senhor %s %s tem %d anos e ganha R$%.2f.", nome, sobrenome, idade, salario);
//		System.out.println(frase);
//		String ola = "mais uma frase";
		
	}

}
