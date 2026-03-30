package principal;
import java.util.Scanner;

public class Login {

	
	Scanner entrada = new Scanner(System.in);
	
	private String email;
	private String contrasena;
	
	public Login() {
	}
	
	public Login(String email,String contrasena) {
		this.setEmail(email);
		this.setContrasena(contrasena);
	}
	
	public void inicioSesionCliente() {
		
		System.out.println(" Inicio de sesion ");
		
		System.out.println("ingrese el correo");
		this.email = entrada.next();
		
		System.out.println("Ingrese su contraseña");
		this.contrasena = entrada.next();
		
		
	}
	
	public boolean validacionInicioSesion() {
		
		boolean retorno = false; 
		for(Cliente cliente: BaseDatos.datosClientes) {
			retorno = (cliente.getInformacionAcceso().containsKey(this.email) && cliente.getInformacionAcceso().containsValue(this.contrasena))? true : false; 
		}
		return retorno;
	}
	

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}
	
}










