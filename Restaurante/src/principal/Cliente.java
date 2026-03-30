package principal;
import java.util.HashMap;

public class Cliente extends Persona{
	
	public HashMap<String,String> informacionAcceso = new HashMap<>();
	
	public Cliente() {
		super();
	}
	
	public Cliente(String primerNombre,String segundoNombre,String primerApellido, String segundoApellido, int telefono,HashMap<String,String> informacionAcceso) {
		super(primerNombre,segundoNombre,primerApellido,segundoApellido,telefono);
		this.setInformacionAcceso(informacionAcceso);
	}

	public HashMap<String, String> getInformacionAcceso() {
		return informacionAcceso;
	}

	public void setInformacionAcceso(HashMap<String, String> informacionAcceso) {
		this.informacionAcceso = informacionAcceso;
	}
	

	
	
	
	
}		
