package fundamentos.operadores;

public class Logicos {

	public static void main(String[] args) {
		
		boolean condicao1 = true;
		boolean condicao2 = 3 > 7;
		
		System.out.println(condicao1 && condicao2); //and
		System.out.println(condicao1 || condicao2); //or
		System.out.println(condicao1 ^ condicao2); //ou excluivo XOR
		System.out.println(!condicao1); //negacao lógica
		System.out.println(!condicao2); //negacao lógica
		System.out.println(!!condicao1); //dupla negacao lógica
		
		System.out.println(condicao1 && !condicao2); //and
		
		System.out.println("\nexecutando tabela verdade E");
		System.out.println(true && true); 
		System.out.println(true && false); 
		System.out.println(false && true); //dead code pois o segundo operador não será avaliado em virtude de otimizações do compilador
		System.out.println(false && false);//dead code pois o segundo operador não será avaliado em virtude de otimizações do compilador
		
		System.out.println("\nexecutando tabela verdade OU");
		System.out.println(true || true); 
		System.out.println(true || false); 
		System.out.println(false || true); 
		System.out.println(false || false);
		
		System.out.println("\nexecutando tabela verdade OU exclusivo (XOR)");
		System.out.println(true ^ true); 
		System.out.println(true ^ false); 
		System.out.println(false ^ true); 
		System.out.println(false ^ false);
		
		System.out.println("\nexecutando tabela verdade NOT");
		System.out.println(!true); 
		System.out.println(!false); 
		
	}
	
}
