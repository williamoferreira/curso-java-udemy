package fundamentos;

import java.util.Scanner;

public class DesafioCalculadora {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Informe o numero:" );
		double num1 = entrada.nextDouble();
		
		System.out.print("Informe o numero:" );
		double num2 = entrada.nextDouble();
		
		System.out.print("Informe a operação");
		String op = entrada.next();
		
		double resutado = "+".equals(op) ? num1 + num2 : 0 ;		
		resutado = "-".equals(op) ? num1 - num2 : resutado;
		resutado = "*".equals(op) ? num1 * num2 : resutado;
		resutado = "/".equals(op) ? num1 / num2 : resutado;
		resutado = "%".equals(op) ? num1 % num2 : resutado;
		
		System.out.printf("%.2f %s %.2f = %.2f", num1, op, num2, resutado);
		entrada.close();
	}
}
