package PlanoDeSaude;

public class Validar {
	
	private Validar() {}
		
	public static void clientes (Cliente cliente) {
		
		if (cliente == null || cliente.nome == null) {
			throw new ValidarNome("");
		}
		
		if (cliente.nome.trim().isEmpty()) {
			throw new ValidarNome("");	
		}
		
		if (cliente.idade >= 101  || cliente.idade <= 0) {
			throw new ValidarIdade("");
		}
		else {
			System.out.println("Carregando....");
			
		}
}

}