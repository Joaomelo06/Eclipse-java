package fundamentos;

public class NotacaoPonto {
	public static void main(String[] args) {
		
		
		String s = "bom dia x vai tomando";
		
		s = s.replace("x", "vadia");
		s = s.toUpperCase();
		s = s.concat("!!!");
		
		System.out.println(s);
		
		String x = "leo gosta de da o bumbum".toUpperCase();
		System.out.println(x);
		
		String y = "Bom dia X seu merda"
				.concat("!!!")
				.toUpperCase() 
				.replace("X", "GUI");
		System.out.println(y);
		
		//tipos primitivos não tem o operador "."
		int a = 3;
		System.out.println(a);
	}

}
