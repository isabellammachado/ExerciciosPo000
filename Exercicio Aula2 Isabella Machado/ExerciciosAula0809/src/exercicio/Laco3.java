package exercicio;

public class Laco3 {

	public static void main(String[] args) {
		Tabuada();
		//testedowhile();
		//SoWhile();
	}
	public static void Tabuada() {
		/*
		 *  3) Faça uma tabela de multiplicação para o número 2 multiplicando do 1 até 10.
		 */
		int num = 2;
		int resultado = 0;

		System.out.println("A tabuada deste número até 10 é: ");

		for (int i = 1; i <= 10; i++) {

			resultado = num * i;
			System.out.println(num + " x " + i + " = " + resultado);
	}
}
	public static void testedowhile() {
		int num = 2;
		int resultado = 0;
		int i = 1;
		
		System.out.println("A tabuada deste número até 10 é: ");

		do {
			System.out.println(num + " x " + i + " = " + resultado);
			i++;
			resultado = num * i;
			
		}while ( i<=10);
			
		}
	public static void SoWhile() {
		int num = 2;
		int resultado = 0;
		int i = 1;
		System.out.println("A tabuada deste número até 10 é: ");
		 while (i <= 10) {
		        resultado = num * i;
		        System.out.println(num + " x " + i + " = " + resultado);
		        i++;

			
			
	}
}
}