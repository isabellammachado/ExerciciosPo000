package exercicio1;

/*
2) Crie uma classe com o nome CalculoInss defina uma variável com o nome, salário, inicialize a
variável com algum valor e exiba no console o valor do salário com desconto do INSS.

  Tabela INSS 
 até 1.518,00 descontará 0% 
 entre 1.518,01 até 2.793,88 descontará 9% 
 entre 2.793,89 até 4.190,83 descontará 12% 
 Acima 4.190,84 até 8.157,41 descontará 14%
 */
public class CalculoInss {
	public static void main(String[] args) {
	
	calculo();
	}
	public static void calculo() {
		
		String nome = "Tabela Inss";
		double salario = 3000.00;
		double basedesc = 0.0;

		System.out.println("Calculo de salario com base na " + nome);
		System.out.println();
		
		if(salario <= 1518.00) {
			System.out.println("Nada a descontar, o salário é de R$" + salario );
			return;
		
		} else if (salario <= 2793.88) {
			basedesc = salario * 0.09;
			
		}else if (salario <= 4190.83 ) {
			basedesc = salario * 0.12;
			
		}else if (salario <= 8157.41) {
			basedesc = salario * 0.14;
		}
		double result = salario - basedesc;
		System.out.println("O salário com desconto é R$" + result + "\n");
		System.out.println("O desconto de acordo com a " +  nome + " foi de R$" + basedesc);
		
		}
}
