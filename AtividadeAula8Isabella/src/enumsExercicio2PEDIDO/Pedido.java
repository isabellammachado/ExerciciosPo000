package enumsExercicio2PEDIDO;

import java.time.LocalDate;

public class Pedido {
	private LocalDate dataPedido;
	private Sanduiche sanduiche;
	private Bebida bebida;

	public Pedido(LocalDate dataPedido, Sanduiche sanduiche, Bebida bebida) {
		this.dataPedido = dataPedido;
		this.sanduiche = sanduiche;
		this.bebida = bebida;
	}

	public LocalDate getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDate dataPedido) {
		this.dataPedido = dataPedido;
	}

	public Sanduiche getSanduiche() {
		return sanduiche;
	}

	public void setSanduiche(Sanduiche sanduiche) {
		this.sanduiche = sanduiche;
	}

	public Bebida getBebida() {
		return bebida;
	}

	public void setBebida(Bebida bebida) {
		this.bebida = bebida;
	}

	public static void imprimirCardapio() {
		System.out.println("---- Cardápio ----");
		System.out.println("Sanduíches:");
		
		for (Sanduiche s : Sanduiche.values()) {
			System.out.println(s.name() + " - " + s.getTipo() + " - R$" + s.getValor());
		}

		System.out.println("\nBebidas:");
		for (Bebida b : Bebida.values()) {
			System.out.println(b.name() + " - " + b.getTipo() + " - R$" + b.getPreco());
		}
		System.out.println("------------------");
	}

	public double calcularTotal() {
		return sanduiche.getValor() + bebida.getPreco();
	}

}
