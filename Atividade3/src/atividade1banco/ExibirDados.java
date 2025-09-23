package atividade1banco;

public class ExibirDados {
	public class Conta {
	    String numero;
	    String titular;
	    double saldo;

	    public void exibirDados() {
	        System.out.println("Número da conta: " + numero);
	        System.out.println("Titular: " + titular);
	        System.out.printf("Saldo: R$%.2f\n", saldo);
	        System.out.println("-----------------------");
	    }

	}
}
