package atividade1banco;
/*
 * 1) Criar uma classe com o método main para execução. Construir duas conta e atribuir
valores para teste.
 */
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

    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.numero = "009";
        c1.titular = "Isabella";
        c1.saldo = 14000.00;

        Conta c2 = new Conta();
        c2.numero = "023";
        c2.titular = "João Souza";
        c2.saldo = 9590.50;

        c1.exibirDados();
        c2.exibirDados();
    }
}
