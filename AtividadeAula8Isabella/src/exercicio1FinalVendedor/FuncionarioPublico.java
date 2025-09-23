package exercicio1FinalVendedor;

public class FuncionarioPublico {

	private String nome;
	private double salario;
	private final int anoConcurso;
	public FuncionarioPublico(String nome, double salario, int anoConcurso) {
		super();
		this.nome = nome;
		this.salario = salario;
		this.anoConcurso = 2020;
		
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public int getAnoConcurso() {
		return anoConcurso;
	}
	@Override
	public String toString() {
		return "Funcionário Publico - Nome: " + nome + " - Salario: " + salario + " - Ano do concurso: " + anoConcurso +"\n";
	}
	
	
	
	
}

