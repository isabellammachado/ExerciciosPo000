package exercicio1FinalVendedor;

public class PrincipalFuncionario {
	public static void main(String[] args) {
		FuncionarioPublico f1 = new FuncionarioPublico("João Silva", 4500.00, 2006);
        FuncionarioPublico f2 = new FuncionarioPublico("Maria Souza", 5200.50, 2018);
        FuncionarioPublico f3 = new FuncionarioPublico("Carlos Lima", 6100.75, 2020);

        
        System.out.println(f1.toString());
        System.out.println(f2.toString());
        System.out.println(f3.toString());
        
    }
	}

