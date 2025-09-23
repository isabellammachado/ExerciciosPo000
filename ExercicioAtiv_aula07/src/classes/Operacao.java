package classes;

public class Operacao implements Livraria {
    private String tipo;
    private double valorOperacao;
    private Livro livro;

   
    public Operacao(String tipo, Livro livro) {
        this.tipo = tipo;
        this.livro = livro;
    }

   
    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValorOperacao() {
        return valorOperacao;
    }
    @Override
    public String toString() {
        return "Operação [Tipo: " + tipo + ", Valor Operação: R$ " + valorOperacao + ", Livro: " + livro.toString() + "]";
    }
    
	@Override
	public void emprestarLivro(Livro livro) {
		// TODO Auto-generated method stub
		 this.valorOperacao = (livro.getValor() * 0.02) + taxaEmprestimo; 
	}


	@Override
	public void venderLivro(Livro livro) {
		// TODO Auto-generated method stub
		this.valorOperacao = livro.getValor() * 1.09;
	}
}
