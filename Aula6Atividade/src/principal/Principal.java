package principal;

import java.util.ArrayList;
import java.util.List;

import classes.Cidade;
import classes.Endereco;
import classes.Estado;
import classes.Pessoa;
import classes.Telefone;

public class Principal {

	public static void main(String[] args) {
		Estado estado = new Estado("Rio de Janeiro", "RJ");
		Cidade cidade = new Cidade("Petrópolis", estado);

		Endereco e1 = new Endereco("Rua Fonseca Ramos 181", "Centro", "25698-542", cidade);

		Telefone t1 = new Telefone("2234 - 1250");
		Telefone t2 = new Telefone("2237 - 1350");

		List<Telefone> listaTel = new ArrayList<>();

		listaTel.add(t1);
		listaTel.add(t2);

		Pessoa p1 = new Pessoa("Roberta", "152.563.256-58", e1, listaTel);

		System.out.println("Nome: " + p1.getNome());
		System.out.println("Endereço: " + p1.getEndereco().getRua() + " - " + p1.getEndereco().getBairro() + " - "
				+ p1.getEndereco().getCidade().getNomeCidade() + " - "
				+ p1.getEndereco().getCidade().getEstado().getSigla());

		for (Telefone tel : p1.getTelefones()) {
			System.out.println("Telefone: " + tel.getTelefone());
		}

	}
}
