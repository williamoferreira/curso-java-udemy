package fundamentos;

public class TiposPrimitivos {

	public static void main(String[] args) {
		
		//Inteiros
		byte	varByte = 127;					// 1 byte
		short	varShort = 32767;				// 2 bytes
		int		varInt = 2147483647;			// 4 bytes
		long	varLong = 9223372036854_775_806L;	// 8 bytes -- Adicionar o L para deixar claro a conversão para long, senão será tratado como int
		
		//Flutuantes
		float 	varFloat = 4.5F;		//Adicionar o F para deixar claro a conversão para Float
		double 	varDouble = 5.4;		// Double é o dobro do tamanho do float
		
		//Binaário
		boolean varBoolean = true;
		
		//Texto
		char	varChar = 'a';
		
		
	}
}
