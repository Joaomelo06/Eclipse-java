 package operadores;
//
//public class DesafiosLogicos {
//	
//	public static void main(String[] args) {
//		
//		// trabahalho na terça (v ou F)
//		// trabalho na quinta (v ou F)
//		 
//		boolean TrabTerça = true;
//		boolean TrabQuinta = false; 
//		
//		System.out.println(" \ntrabalhou na terça? " + TrabTerça + "\ne tu trabalhou na quinta também vaganbundo? " + TrabQuinta );
//		System.out.println("vai ter o bolado hoje? " + (TrabTerça && TrabQuinta));
//		System.out.println("vai comprar a porra do sorvete do mlk do caralho? "+ (TrabTerça || TrabQuinta ));
//		System.out.println("vai comprar a televisão, comer cu de curioso e estupra crianças? " + (TrabTerça ^ TrabQuinta));
//		System.out.println("vai ser saudave pra comer muita BCT? " + (!TrabTerça || TrabQuinta));
//		
import java.util.Scanner;

public class DesafiosLogicos {
	
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Você trabalhou na terça-feira? (true/false): ");
        boolean trabalhouTerca = scanner.nextBoolean();

        System.out.print("Você trabalhou na quinta-feira? (true/false): ");
        boolean trabalhouQuinta = scanner.nextBoolean();

        if (trabalhouTerca && trabalhouQuinta) {
            System.out.println("Parabéns! Você vai comprar uma televisão!");
        } else if (trabalhouTerca || trabalhouQuinta) {
            System.out.println("Beleza! Você vai comprar um sorvete!");
        } else {
            System.out.println("Sem recompensa dessa vez. 😅");
        }

        scanner.close();
    }


		
	}
	

