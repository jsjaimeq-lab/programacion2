package principal;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		/* realizar un programa que le pregnte al usuario que desea comprar en u  
		 * restaurante a traves de un menu  y si se encuentra registrado en la base 
		 * datos se le da un descuento */
		
		Scanner entrada = new Scanner(System.in);
		
		Login inicioSesion = new Login();
		Registro registroClienteNuevo = new Registro();
		
		short opcion = 1;
		while(opcion > 0) {
			
			
			
			switch(opcion) {
				case 1:
					System.out.println("----Pagina principal----");
					System.out.println("2: Inicio Sesion ");
					System.out.println("3: Registro");
					opcion = entrada.nextShort();
					break;
					
				case 2 : 
					inicioSesion.inicioSesionCliente();
					if(inicioSesion.validacionInicioSesion()) {
						opcion = 4;
						continue;
					}else {
						System.err.println(" el usuario no se encuentra registrado ");
						opcion = 1;
					};
					break;
					
				case 3: 
					registroClienteNuevo.registroUsuario();
					opcion = 4;
					
				case 4: 
					System.out.println("Menu para salir es 0"); 
					opcion = entrada.nextShort();
					break;
					
				default : System.out.println("error en el programa");
			}
			
		}
		System.out.println(" se termino el programa ");
		entrada.close();
	}

}
