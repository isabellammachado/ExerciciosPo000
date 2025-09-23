package Ativ3;

import javax.swing.JOptionPane;
/*
 * 3) Usando a classe JOptionPane, leia nome, telefone, email e salário do teclado e exiba as
informações digitadas na tela com salário com acréscimo de 10%.
 */
public class DadosPessoas {
	public static void main(String[] args) {
		
		String nome = JOptionPane.showInputDialog( "Digite o nome");
		String telefone = JOptionPane.showInputDialog( "Digite o telefone");
		String email = JOptionPane.showInputDialog( "Digite o Email");
		double salario = Double.parseDouble( (JOptionPane.showInputDialog( "Salário:")));
		
		double salarioNovo = salario*1.10;
			String msg = String.format("Nome: %s\nTelefone: %s\nEmail: %s\nSalário: +10%%: %.2f", 
					nome , telefone, email, salarioNovo);
			
			JOptionPane.showMessageDialog(null, msg);
	}
	
}
