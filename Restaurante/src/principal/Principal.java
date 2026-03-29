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
		
		short i = 1; 
		short opcion;
		while(i == 1) {
			
			
			System.out.println("1: Inicio Sesion ");
			System.out.println("2: Registro");
			opcion = entrada.nextShort();
			
			switch(opcion) {
			
				case 1 : 
					inicioSesion.inicioSesionCliente();;
					if(inicioSesion.validacionInicioSesion()) {
						opcion = 3; 
					}else {
						System.err.println(" el usuario no se encuentra registrado ");
						opcion = 2; 
					};
				case 2: 
						
			}
			
		}
		
	}

}
