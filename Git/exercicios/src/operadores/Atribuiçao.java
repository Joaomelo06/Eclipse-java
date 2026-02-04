package operadores;

public class Atribuiçao {
	
	public static void main(String[] args) {
		 
		int a = 3;
		int b = a; 
		int c = a + b;
		 
	System.out.println(c);
	 c += b;
	 c -= a;
	 c *= b;
	 c /= a;
	 
	 c %= 2; // se o final for 0 ele é par se for 1 é impa
	 System.out.println(c);
		
	}
}
