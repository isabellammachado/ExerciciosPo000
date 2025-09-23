package main;

import persistence.ConnectionFactory;
import dao.ContaDao;
import model.Conta;

public class Main {
	public static void main(String[] args) {
		ConnectionFactory.conectar();
		TesteConta();

	}
	public static void TesteConta() {
		ContaDao dao = new ContaDao();
		dao.inserirConta(new Conta(0, "Isabella Machado", 3200.00));
		for (Conta conta : dao.listarConta()) {
			System.out.println(conta.getNumeroConta() + " - " + conta.getTitular() + " - " + conta.getSaldo());
		}
		dao.saqueDeposito(1, 500.00);
		dao.saqueDeposito(1, -200.00);

		Conta c = dao.buscarConta(1);
		if (c != null) {
			System.out.println("Conta encontrada: " + c.getTitular() + " - Saldo: " + c.getSaldo());
		}
		
	}
}
