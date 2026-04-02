package Main;

import java.util.Scanner;

import Dominio.SmartHome;

public class PruebaSmartHome {
	private static final int SALIR = 8;
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		double temperaturaInicial;

//		Solicitar temperatura inicial al usuario y Validar que la temperatura esté en el rango permitido

		do {
			temperaturaInicial = ingresarDouble("Ingrese la temperatura inicial (entre 15° y 30°): ");

			if (temperaturaInicial < 15.0 && temperaturaInicial > 30.0) {
				mostrarPorPantalla("La temperatura está fuera de rango. Debe estar entre 15° y 30°");
			}
		} while (temperaturaInicial < 15.0 || temperaturaInicial > 30.0);

//		CREAR INSTANCIA
		SmartHome casaInteligente = new SmartHome(temperaturaInicial);

//		MENU
		int opcionMenu = 0;
		do {
			mostrarMenu();
			opcionMenu = ingresarEntero("Ingrese una opcion del menu");
			switch (opcionMenu) {

			case 1:
//				Ver el estado de la casa (luces, temperatura, alarma).
				mostrarPorPantalla(
						"Estado de la casa: " + "\nLuces: " + casaInteligente.getEstadoLuces() + "\nTemperatura: "
								+ casaInteligente.getTemperatura() + "\nAlarma: " + casaInteligente.isAlarmaActivada());
				break;
			case 2:
//				Encender las luces: debe verificar el estado de las luces y notificar su situación. 
//				Si las luces están apagadas entonces debe imprimir por pantalla 
//				“Las luces han sido encendidas”, caso contrario, 
//				si las luces ya están encendidas, debe mostrar un mensaje de error. 

				if (!casaInteligente.isLucesEncendidas()) {
					casaInteligente.encenderLuces();
					mostrarPorPantalla("Las luces an sido encendidas.");
				} else {
					mostrarPorPantalla("Las luces ya estan encendidas.");
				}

				break;
			case 3:
//				Apagar las luces. 
//				Debe verificar el estado de las luces y notificar su situación.
//				Si las luces están encendidas entonces debe imprimir por pantalla “Las 
//				luces han sido apagadas”, caso contrario, 
//				si las luces ya están encendidas, debe mostrar un mensaje de error. 

				if (casaInteligente.isLucesEncendidas()) {
					casaInteligente.apagarLuces();
					mostrarPorPantalla("Las luces han sido apagadas.");
				} else {
					mostrarPorPantalla("Las luces ya estan apagadas.");
				}

				break;
			case 4:
//					Subir la temperatura en incrementos: 
//					▪ Solicitar un valor al usuario para subir la temperatura. 
//					▪ Si el ajuste es válido, mostrar un mensaje confirmando la operación. 
//					▪ Si el ajuste supera los 30°C, emitir un mensaje de error. 

				double incremento = ingresarDouble("Ingresar cuanto dese incrementar la temperatura: ");
				casaInteligente.subirTemperatura(incremento);

				break;
			case 5:
//					Bajar la temperatura en incrementos. 
//					▪ Solicitar un valor al usuario para bajar la temperatura. 
//					▪ Si el ajuste es válido, mostrar un mensaje confirmando la operación. 
//					▪ Si el ajuste baja de 15°C, emitir un mensaje de error.

				double decremento = ingresarDouble("Ingresar cuanto desea decrementar la temperatura: ");
				casaInteligente.bajarTemperatura(decremento);

				break;
			case 6:
//					Activar la alarma de seguridad. 
//					▪ Si la alarma esta desactivada, debe activarla y mostrar su situación. 
//					▪ Si la alarma ya está activada, debe emitir un mensaje de error. 

				if (!casaInteligente.isAlarmaActivada()) {
					casaInteligente.activarAlarma();
					mostrarPorPantalla("La alarma ha sido activada.");
				} else {
					mostrarPorPantalla("La alarma ya esta activada.");
				}

				break;
			case 7:
//					Desactivar la alarma de seguridad. 
//					▪ Solicitar al usuario el código de seguridad. 
//					▪ Si el código es correcto, desactivar la alarma y mostrar un mensaje de confirmación. 
//					▪ Si el código es incorrecto, dar tres intentos antes de bloquear la opción.

				String codigo = ingresarString("Ingrese el codigo de seguridad: ");
				casaInteligente.desactivarAlarma(codigo);

				break;
			case SALIR:
				mostrarPorPantalla("Programa finalizado. Hasta luego!");
				break;

			default:
				mostrarPorPantalla("Opcion invalida, intente de nuevo.");
				break;
			}

		} while (opcionMenu != 8);

	}

	private static void mostrarPorPantalla(String mensaje) {
		System.out.println(mensaje);
	}

	private static int ingresarEntero(String mensaje) {
		mostrarPorPantalla(mensaje);
		return scanner.nextInt();
	}

	private static double ingresarDouble(String mensaje) {
		mostrarPorPantalla(mensaje);
		return scanner.nextDouble();
	}

	private static String ingresarString(String mensaje) {
		mostrarPorPantalla(mensaje);
		return scanner.next();
	}

	private static void mostrarMenu() {
		mostrarPorPantalla("1. Ver estado de la casa (luces, temperatura, alarma)." + "\n2. Encender las luces."
				+ "\n3. Apagar las luces." + "\n4. Subir la temperatura en incrementos."
				+ "\n5. Bajar la temperatura en incrementos." + "\n6. Activar la alarma de seguridad."
				+ "\n7. Desactivar la alarma de seguridad." + "\n8. Salir.");
	}
}
