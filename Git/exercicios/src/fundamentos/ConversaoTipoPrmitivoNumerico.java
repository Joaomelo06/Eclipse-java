package fundamentos;

public class ConversaoTipoPrmitivoNumerico {
	
	public static void main(String[] args) {
		
		double a = 1;// conversão implicita = não tem perda de informação 
		System.out.println(a);
		
		float b = (float) 1.123456788888; // conversão explicita = pode ter perda de informação
		System.out.println(b);
		
		int c =  3;
		byte d = (byte) c; //explicita (CAST)
		System.out.println(d);
		
		double e = 1.99999;
		int f = (int) e;
		System.out.println(f);
		 
	}
}
