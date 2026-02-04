package operadores;

public class Relacionais {
	public static void main(String[] args) {
		
		int a = 97;
		int b = 'a';
		
		System.out.println(a == b);
		
		System.out.println(3 > 4 );
		System.out.println( 3 >= 3);
		System.out.println(3 < 1717);
		System.out.println(30 <= 7);
		System.out.println(30 != 72);
		
		double nota = 6.3;
		boolean bomComportamento = true;
		boolean passouPorMedia = nota >= 7;
		boolean temDesconto = bomComportamento && passouPorMedia;
		
		
		System.out.println("tem desconto? " + temDesconto );
		
	}

}
