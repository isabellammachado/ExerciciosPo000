package aula4;

public class ClasseComOMain {		
	
public static final String CABECALHO = "EXERCICIO 1";
		
	public static void main(String[] args) {
			
	Funcionario f1 = new Funcionario("Isabella", 2500.00);
	
	/*
	 System.out.println("Nome: " + f1.getNome());
     System.out.println("\nSalário R$ " + f1.getSalario());
			
     System.out.println("\nINSS R$ " + f1.calcularInss());
     System.out.println("\nVale Transporte R$ " + f1.calcularValeTransporte());	
     
     System.out.println("\nSalário líquido: R$"+ f1.salarioLiquido());
	*/	
     
     Painel.tela(f1.imprimirDados());
	}
}
