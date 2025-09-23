package lerdados;

import java.util.Scanner;

/*
 *  1) Fazer a leitura de um texto, um número inteiro e outro real ao final exibir o resultado
 no console. 
 */
public class Exercicio1 {
	public static void main(String[] args) {
		//Leitura();
		//Formatacao();
		Fatorial();
	}
		public static void Leitura() {
		
			
		Scanner leia = new Scanner(System.in);
		System.out.print("Digite um texto: ");
		String texto =leia.nextLine();
		
		
		System.out.print("Digite um número inteiro:");
		int inteiro = leia.nextInt();
		

		System.out.print("Digite um número real:");
		double real = leia.nextDouble();
	
		System.out.println("\nTexto = "+texto + "\nNúmero inteiro = " + inteiro + "\nNúmero real = "+ real);
		leia.close();
	}
		
	public static void Formatacao() { // PRINTF

		/*
		 * 1) Faça um programa para ler os dados de 4 pessoas contendo nome, peso e
		 * altura. Calcule e escreva: O nome da pessoa com maior peso O nome da pessoa
		 * com maior altura A média de peso A média de altura
		 * 
		 */
		Scanner input = new Scanner(System.in);

		System.out.print("Digite o nome da primeira pessoa: ");
		String nome1 = input.nextLine();
		System.out.print("Digite o peso: ");
		double peso1 = input.nextDouble();
		System.out.print("Digite a altura: ");
		double altura1 = input.nextDouble();
		input.nextLine();

		System.out.print("\nDigite o nome da segunda pessoa: ");
		String nome2 = input.nextLine();
		System.out.print("Digite o peso: ");
		double peso2 = input.nextDouble();
		System.out.print("Digite a altura: ");
		double altura2 = input.nextDouble();
		input.nextLine();

		System.out.print("\nDigite o nome da terceira pessoa: ");
		String nome3 = input.nextLine();
		System.out.print("Digite o peso: ");
		double peso3 = input.nextDouble();
		System.out.print("Digite a altura: ");
		double altura3 = input.nextDouble();
		input.nextLine();

		System.out.print("\nDigite o nome da quarta pessoa: ");
		String nome4 = input.nextLine();
		System.out.print("Digite o peso: ");
		double peso4 = input.nextDouble();
		System.out.print("Digite a altura: ");
		double altura4 = input.nextDouble();
		input.close();

		String nomedoMaiorPeso = nome1;
		double maiorPeso = peso1;

		if (peso2 > maiorPeso) {
			maiorPeso = peso2;
			nomedoMaiorPeso = nome2;
		}
		if (peso3 > maiorPeso) {
			maiorPeso = peso3;
			nomedoMaiorPeso = nome3;
		}
		if (peso4 > maiorPeso) {
			maiorPeso = peso4;
			nomedoMaiorPeso = nome4;
		}
		System.out.printf("\nPessoa com maior peso: %s\n", nomedoMaiorPeso);

		String nomedoMaiorAltura = nome1;
		double maiorAltura = altura1;

		if (altura2 > maiorAltura) {
			maiorAltura = altura2;
			nomedoMaiorAltura = nome2;
		}
		if (altura3 > maiorAltura) {
			maiorAltura = altura3;
			nomedoMaiorAltura = nome3;
		}
		if (altura4 > maiorAltura) {
			maiorAltura = altura4;
			nomedoMaiorAltura = nome4;
		}
		System.out.printf("\nPessoa com maior altura é: %s\n", nomedoMaiorAltura);

		double mediaPeso = (peso1 + peso2 + peso3 + peso4) / 4;
		System.out.printf("\nA média de peso das 4 pessoas é %.2f ", mediaPeso);

		double mediaAltura = (altura1 + altura2 + altura3 + altura4) / 4;
		System.out.printf("\nA média de altura dessas pessoas é: %.2f", mediaAltura);
		
		}
	
	public static void Fatorial() {  //2) Liste os fatoriais de 1 a 10. 
		int fat = 1;

		for (int i = 1; i <= 10; i++) { // i! = i × (i – 1) × (i – 2) × ... × 2 × 1,
			fat *= i; 
			System.out.println("O Fatorial de " + i + " é: " + fat);
		}
	}
	
	}
	
