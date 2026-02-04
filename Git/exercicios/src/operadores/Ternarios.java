package operadores;

public class Ternarios {
	
	public static void main(String[] args) {
		
		double media = 8.6;
		
		String resultadoRecuperacao = media >= 4.0 ? "em recuperação" : "reprovado";
		String resultadofinal = media >= 7.0 ? "Aprovado" : resultadoRecuperacao;
		 
		
		System.out.println("O aluo está " + resultadofinal);
		
		double nota = 7.3;
		boolean bomComportamento = false;
		boolean passouPorMedia = nota >= 7;
		boolean temDesconto = bomComportamento && passouPorMedia;
		String resultado = temDesconto? "sim" : "não" ;
		
		System.out.printf("tem desconto? %s", resultado) ;
	}
	
}
