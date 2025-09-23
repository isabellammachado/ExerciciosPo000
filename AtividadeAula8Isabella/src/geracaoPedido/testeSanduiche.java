package geracaoPedido;
import java.time.LocalDate;

import enumsExercicio2PEDIDO.Bebida;
import enumsExercicio2PEDIDO.Pedido;
import enumsExercicio2PEDIDO.Sanduiche;

public class testeSanduiche {

	public static void main(String[] args) {

		Pedido.imprimirCardapio();
		
		Pedido pedido = new Pedido(LocalDate.now(), Sanduiche.HAMBURGER, Bebida.COCACOLA);
		
		System.out.println("\n--- Total do Pedido");
		System.out.println("Data do pedido: " + pedido.getDataPedido());
		System.out.println("Sanduíche: " + pedido.getSanduiche().getTipo() + " - R$"
				+ pedido.getSanduiche().getValor());
		System.out.println(
				"Bebida: " + pedido.getBebida().getTipo() + " - R$" + pedido.getBebida().getPreco());

		System.out.println("Total do pedido: R$" + pedido.calcularTotal());

	}
}
