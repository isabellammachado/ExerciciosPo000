package classesAtleta;

public class Atleta implements Olimpiadas {
	private String nome;
	private double peso;
	private String modalidade;
	private Pais pais;
	private static int totalParticipantes = 0;

	public Atleta(String nome, double peso,  Pais pais) {
		super();
		this.nome = nome;
		this.peso = peso;
		this.pais = pais;			
	}
	@Override
	public String verificaSituacao() {
		//String verifica = ((peso > 90.0) ? this.modalidade = " Peso pesado" : (peso >90.0 && peso > 60 )? this.modalidade = "Peso médio" : "Não participara");
		if(peso > 90.1) {
			this.modalidade = " peso pesado";
			totalParticipantes++;
			return "Participará";
			
		}else if (peso >60.0 && peso < 90.0) {
			this.modalidade = " peso médio";
			totalParticipantes++;
			return "Participará";
			
		}else {
			return "Não participará";
			}
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public String getModalidade() {
		return modalidade;
	}

	public void setModalidade(String modalidade) {
		this.modalidade = modalidade;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}
	public static int getTotalParticipantes() {
		return totalParticipantes;
	}
	
}
