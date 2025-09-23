package enumsExercicio2PEDIDO;

public enum Sanduiche {
	BAGUETE("Baguete", 15.0),
	HAMBURGER("Hamburger", 20.0),
	SANDUICHE_VEGANO("Sanduíche Vegano", 18.0),
	MISTO_QUENTE("Misto Quente", 12.0),
	CACHORRO_QUENTE("Cachorro-Quente", 10.0);

	Sanduiche(String tipo, double valor) {
		this.setTipo(tipo);
        this.setValor(valor);
    }
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getValor() {
		return valor;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}
	private String tipo;
	private double valor;
	
	
}


