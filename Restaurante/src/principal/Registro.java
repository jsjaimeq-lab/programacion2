package principal;

import java.util.Scanner;

public class Registro {
	
	Scanner entrada = new Scanner (System.in);
	
	
	private Cliente nuevoCliente = new Cliente();
	
	public void registroUsuario() {
		
		
		System.out.println("Ingres su primer nombre ");
		nuevoCliente.setPrimerNombre(entrada.next());
		
		System.out.println("Ingres su segundo nombre ");
		nuevoCliente.setSegundoNombre(entrada.next());
		
		System.out.println("Ingres su primer apellido ");
		nuevoCliente.setPrimerApellido(entrada.next());
		
		System.out.println("Ingres su segundo apellido ");
		nuevoCliente.setSegundoApellido(entrada.next());
		
		System.out.println("Ingres su doumento de identidad");
		nuevoCliente.setDocumento(entrada.next());
		
		System.out.println("Ingres numero de telefono ");
		nuevoCliente.setTelefono(entrada.nextInt());
		
		System.out.println("ingrese el correo");
		String email = entrada.next();
		
		System.out.println("Ingrese su contraseña");
		String contrasena = entrada.next();
		
		nuevoCliente.informacionAcceso.put(email,contrasena);
		
		BaseDatos.datosClientes.add(nuevoCliente);
		
	}
	
	
	
	
	
}
