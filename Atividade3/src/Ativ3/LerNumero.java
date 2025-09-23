package Ativ3;

import javax.swing.JOptionPane;

//4) Crie um programa que leia um número inteiro e imprima o seu antecessor e seu sucessor.

public class LerNumero {
	public static void main(String[] args) {
		
		int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
		
		int antecessor = numero - 1;
		int sucessor = numero + 1;

		String mensagem = String.format("O antecessor desse número é: %d\nO sucessor desse número é: %d",
				antecessor, sucessor);

		JOptionPane.showMessageDialog(null, mensagem);
	}

}
