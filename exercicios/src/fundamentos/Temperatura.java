package fundamentos;

public class Temperatura {
	public static void main(String[] args) {
		
		double farenheint = 0;
		final double AJUSTE = 32;
		final double FATOR = 1.8;
		double celcius = (farenheint - AJUSTE) / FATOR;
		
		System.out.println(farenheint + "º F em celcius: " + celcius + "ªc");
	}
}
