package exercicio1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Application {
	public static void main(String[] args) {
		exercicio1();
	}
		public static void exercicio1() {
			/*
			 * 1) Escreva um programa que leia um arquivo texto e retorne a quantidade de
			 * caracteres ele possui.
			 */

			try {
				FileReader file = new FileReader("C:\\Users\\isabe\\OneDrive\\Área de Trabalho\\arquivoTesteAula12.txt");
				
				BufferedReader br = new BufferedReader(file);
				int totalCaracteres = 0;
				
				while(br.ready()) {
					totalCaracteres += br.readLine().length();
				}
				
					System.out.println("Total caracteres: "+ totalCaracteres);

				br.close();
			} catch (IOException e) {
				System.out.println("Erro ao acessar arquivo!");
			}

		}
	}

