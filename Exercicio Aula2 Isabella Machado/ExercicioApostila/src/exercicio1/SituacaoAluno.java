package exercicio1;

/**
*Criar uma classe com o nome SituacaoAluno. Faça um programa com duas variáveis nota1
*e nota2 com valor inicial definido. Calcule a média e caso o valor maior ou igual a 7 deverá ser
*exibida a mensagem “Aprovado”. Caso a média for menor que 7 “Reprovado” e se a media
*for igual 10 “Aprovado Parabéns”
*
*/
public class SituacaoAluno {

public static void main(String[] args) {
		
		calculomedia();
	}
	public static void calculomedia() {
		double nota1 = 10.0; 
		double nota2 = 2.0;
		double media = (nota1 + nota2) /2.0;
		
		/*
		} if (media ==10.0) {
			System.out.println("Aprovado, parabéns!");
		}else if(media >= 7.0) {
			System.out.println("Aprovado.");
		}else {
			System.out.println("Reprovado");
		*/	
		
		String condicao = (media ==10) ? "Aprovado, parabéns!" : (media >=7) ? "Aprovado" :"Reprovado";
		System.out.println(condicao);
}
}
