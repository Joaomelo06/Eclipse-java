package fundamentos;


public class Wrappers {
	
	public static void main(String[] args) {
		
		  
		//byte
		Byte b = 100;
		Short s = 1000;
		
		//Integer i = Integer.parseInt(entrada.next()); // int
		Integer i = 10000;
		Long l = 100000L;
		
		System.out.println(b.byteValue());
		System.out.println(s.toString());
		System.out.println(i * 3);
		System.out.println(l / 3);
		
		float f = 123.10F;
		System.out.println(f);
		
		
		double d = 1234.5678;
		System.out.println(d);
		
		Boolean bo = Boolean.parseBoolean("true");
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase());
		
		Character c = '#'; // char
		System.out.println(c + "...");
		
		
		
		
		
	
		
	}

}
