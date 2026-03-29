package principal;
import java.util.Scanner;
import principal.BaseDatos;
import java.util.HashMap;

public class Login {

	
	Scanner entrada = new Scanner(System.in);
	
	private String email;
	private String contrasena;
	
	public void inicioSesionCliente() {
		
		System.out.println("ingrese el correo");
		this.email = entrada.next();
		
		System.out.println("Ingrese su contraseña");
		this.contrasena = entrada.nextLine();
		
		
	}
	
	public boolean validacionInicioSesion() {
		
		boolean retorno = false; 
		for(Cliente cliente: BaseDatos.datosClientes) {
			retorno = (cliente.getInformacionAcceso().containsKey(this.contrasena) && cliente.getInformacionAcceso().containsValue(this.email))? true : false; 
		}
		return retorno;
	}
}
