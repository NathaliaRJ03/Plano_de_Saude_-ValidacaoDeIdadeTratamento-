package PlanoDeSaude;

public class SimularPlanoDeSaude {
	
	public static void main(String[] args) {
		
		
		System.out.println("=== PLANO DE SAUDE ===");
		
		try {
			Cliente cliente = new Cliente ("Ana", 9);
			Validar.clientes(cliente);
		} catch (ValidarIdade | ValidarNome e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
