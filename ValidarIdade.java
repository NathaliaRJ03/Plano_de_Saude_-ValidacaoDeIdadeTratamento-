package PlanoDeSaude;

@SuppressWarnings("serial")
public class ValidarIdade extends RuntimeException{
	
	private String idadeValida;
	
	public ValidarIdade(String idadeValida) {
		this.idadeValida = idadeValida;
		
	}
	
	public String getMessage() {
		return String.format("Digite uma idade valida! " + idadeValida );
	}

	

}
