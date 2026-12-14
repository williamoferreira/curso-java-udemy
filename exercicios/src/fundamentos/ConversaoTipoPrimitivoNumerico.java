package fundamentos;

public class ConversaoTipoPrimitivoNumerico {
	public static void main(String[] args) {
		
		double a = 1.123456788888; //implícita
		System.out.println(a);
		
		float b = (float) 1.123456788888; //Explícita (cast). gera perda de dados por truncagem
		System.out.println(b);
		
		int c = 5;
		byte d = (byte) c;
		System.out.println(d);
		
		double e = 1.9999999;
		int f = (int) e;
		System.out.println(f);
	}
}
