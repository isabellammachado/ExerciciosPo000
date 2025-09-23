package classesAtleta;

public class testaAtleta {
	public static void main(String[] args) {
		//String nome, double peso, String modalidade, Pais pais
		Pais brasil= new Pais("Brasil");
		
		Atleta atleta1 = new Atleta ("Anderson Silva ", 89.90, brasil);
		Atleta atleta2 = new Atleta ("Jon Jone ", 55.90, brasil);
		Atleta atleta3 = new Atleta ("Vitor Belfort ", 94.90, brasil);
	
	System.out.println("O atleta "  + atleta1.getNome() + " - " + atleta1.verificaSituacao() + " na modalidade: " +atleta1.getModalidade());
	System.out.println("O atleta "  + atleta2.getNome() + " - " + atleta2.verificaSituacao());
	System.out.println("O atleta "  + atleta3.getNome() + " - " + atleta3.verificaSituacao() + " na modalidade: " +atleta3.getModalidade());
    System.out.println("Total de participantes: " + Atleta.getTotalParticipantes());
		
	}
}
