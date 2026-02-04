package fundamentos;

public class temperatura {

	public static void main(String[] args) {
//		(°F -32) * 5/9 = °C
// 		(°C * 1.8) + 32 = °F
		double farein = 86;
		 double conversão = 5/9.0;
		 final double ajuste = 32;
		
		 double temperatura = (farein - ajuste ) * conversão; 
		
		System.out.println(" o resultado é " + temperatura );
		
		double celsius = 24 * 1.8;
		conversão = 32;
		
		temperatura = celsius + conversão ;
		System.out.println(temperatura);
				
		
	}
}
