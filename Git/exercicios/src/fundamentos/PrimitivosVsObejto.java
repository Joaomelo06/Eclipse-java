package fundamentos;

public class PrimitivosVsObejto {
	
	public static void main(String[] args) {
		
		String s = new String("texto");
		s.toUpperCase();
		
		//wrappers são objetos dos tipos primitivos ou seja: int, double, float e muitos outros 
		int a = 123;
		double b = 1234;
		var c = 12345;
		System.out.println(a + b + c );
	
	}

}
