package exercicio1Error;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * 1) Faça um programa que tenha dois vetores de tamanhos diferentes do tipo int e
inicie eles com os valores (1,2,3,4,5) e (3,0,2). Depois disso crie um for para percorrer os
dois vetores fazendo a divisão do primeiro número do primeiro vetor com o primeiro
número do segundo vetor e assim por diante. Observe o erro que ocorre e faça o
tratamento das possíveis exceções que possa ocorrer para que o programa não seja
interrompido.
 */

public class Exercicio1 {
	public static void main(String[] args) {
		//Vetor();
		numeroInteiro();
	}
	public static void Vetor()  {
		int vetor1[] = { 1, 2, 3, 4, 5 };
		int vetor2[] = { 3, 0, 2 };

		/*
		 * for(int i =0; i<vetor1.length; i++) { 
		 * System.out.println(vetor1[i]/vetor2[i])
		 * ;
		 */
		for (int i = 0; i < vetor1.length; i++) {
			int result = 0;
	        try {
	             result = vetor1[i] / vetor2[i];	            
	            
	        } catch (ArithmeticException e) {
	            System.err.println("Vetor indice " + i + " - !Erro! Divisão por zero!");
	            //e.printStackTrace();
	            
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.err.println("Erro: índice fora de faixa");
	            //e.printStackTrace();
	        }finally {
	        	System.out.println("Indice do Vetor "+  i + " - Resultado: " + result);
	        }

		}	
}
	/*
	 * 2) Faça um programa que leia um número inteiro. Caso o usuário digite outro tipo de
			número ou caractere ocorra o tratamento da exceção e apresente a mensagem ”Falha
			ao ler o número”, e em caso de sucesso, apresente o número digitado.
	 */
	public static void numeroInteiro() {
		int numero;
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite um número inteiro: ");
		try {
			numero = scanner.nextInt();
			System.out.println("Você digitou: " + numero);
		} catch (InputMismatchException e) {
			System.out.println("Falha ao ler número.");
		} finally {
			scanner.close();
		}
		
	}
}
