package exercicio;

import java.util.Scanner;

/*
 * 1) Criar uma variável time.  Agregar times de dois estados em um switch.

 */
public class ExercicioSwitch {
	
	public static void main(String[] args) {
		Times();
	}
	
	public static void Times () {
		
	Scanner input = new Scanner (System.in);
	
	System.out.print("Digite o time: ");
	String estado = input.nextLine();
	input.close();
	String time ="";
	
	switch (estado) {
	case "RJ":
		time ="Flamengo, Fluminense, Vasco, Botafogo";
		break;
	case "SP":
		time = "Palmeiras, São Paulo, Corinthians, Red Bull Bragantino, Santos, Mirassol";
		break;
		default:
			System.out.println("Estado inválido, escolha entre RJ ou SP.");	
	}
	System.out.println("O " + time + " pertence ao estado do " + estado); 	
}
}
