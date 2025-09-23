package exercicio;

public class ExercicioLaco {

	public static void main(String[] args) {
		
		/*
		 *  1) Faça um programa que percorra números entre 0 e 30 e exiba a quantidade de números
 		pares e impares.
		*/
		int par = 0, impar=0;
		
		for (int i = 0 ; i<=30 ; i++) {
			
			if(i% 2 == 0) {
				par++;
				
			}else {
				impar ++;
				
			}
		}
		System.out.println("Existem " + par + " números pares.");
		System.out.println("Existem " + impar + " números impares.");
	}
}
