package enumsExercicio2PEDIDO;

public enum Bebida {
	COCACOLA("Refrigerante", 9.00),
	PEPSI("Refrigerante", 8.00),
	FANTA("Refrigerante", 6.00),
	SPRITE("Refrigerante", 7.00),
	SUCO("Suco de laranja", 7.00),
	AGUA("Agua", 9.00);

	private double preco;
	private String tipo;

	Bebida(String tipo, double preco) {
		this.setTipo(tipo);
		this.setPreco(preco);
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
}
