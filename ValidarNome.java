package PlanoDeSaude;

@SuppressWarnings("serial")
public class ValidarNome extends RuntimeException{
	
	private String nomeValido;

	public ValidarNome(String nomeValido) {
		this.nomeValido = nomeValido;
	}
	

	public String getMessage() {
		return String.format("Digite um nome valido! " + nomeValido );
	}

}
