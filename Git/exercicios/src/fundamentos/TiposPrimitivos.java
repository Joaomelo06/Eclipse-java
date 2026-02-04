package fundamentos;

public class TiposPrimitivos {

	public static void main(String[] args) {
		//informações do funcionario 
		
		// tipos numericos inteiros 
		
		byte anosDeEmpresa = 23;
		short numeroDeVoos = 542;
		int id = 56789;
		long pontosAcumulados = 3_134_845_223L;
		
		// tipos numericos reais
		float salario = 11_445.44F;
		double vendasAcumuladas = 2_991_797_103.01;
		
		//tipo booleano
		boolean estaDeFerias = false; // true
		
		//tipo caractere/ uma unica letra
		char status ='A'; //ativo
		
		// dias de empresa 
		System.out.println(anosDeEmpresa * 365);
		
		System.out.println(numeroDeVoos / 2); 
		
		// pontos por real 
		System.out.println(pontosAcumulados / vendasAcumuladas);
		
		System.out.println("id numero:" + id + " ganha -> " + salario);
		System.out.println("Ferias? " + estaDeFerias);  
		System.out.println("status: " +  status);
	}
}
