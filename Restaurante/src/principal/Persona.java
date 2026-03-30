package principal;

public class Persona {

	
	private String primerNombre;
	private String segundoNombre; 
	private String primerApellido; 
	private String segundoApellido; 
	private String documento; 
	private int telefono;
	
	public Persona() {
		
	}
	
	public Persona(String primerNombre,String segundoNombre,String primerApellido, String segundoApellido, int telefono) {
		this.setSegundoNombre(segundoNombre);
		this.setSegundoNombre(segundoNombre);
		this.setPrimerApellido(primerApellido);
		this.setSegundoApellido(segundoApellido);
	}

	public String getPrimerNombre() {
		return primerNombre;
	}

	public void setPrimerNombre(String primerNombre) {
		this.primerNombre = primerNombre;
	}

	public String getSegundoNombre() {
		return segundoNombre;
	}

	public void setSegundoNombre(String segundoNombre) {
		this.segundoNombre = segundoNombre;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return segundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		this.segundoApellido = segundoApellido;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	
	
	
	
	
}
