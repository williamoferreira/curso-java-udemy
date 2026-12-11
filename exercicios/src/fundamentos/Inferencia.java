package fundamentos;

public class Inferencia {
	
	public static void main(String[] args) {
	
		double a = 4.5;
		
		var b = 4.5;
		
		//quando declarado com VAR, é necessário definir o valor da váriavel para inicialização e inferência
		var c = "Meu texto";
		
		System.out.println("Tipo de classe do objeto C: " + c.getClass().toString());
		
	}
}
