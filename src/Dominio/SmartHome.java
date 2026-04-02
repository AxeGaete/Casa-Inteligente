package Dominio;

public class SmartHome {

	// ATRIBUTOS PRIVADOS
	private boolean estadoLuces;
	private double temperatura;
	private boolean alarmaActivada;
	private int intentosCodigo;
//	CONSTANTES
	private static final double TEMPERATURA_MINIMA = 15.0;
	private static final double TEMPERATURA_MAXIMA = 30.0;
	private static final int INTENTOS_MAXIMOS = 3;
	private static final String CODIGO_SEGURIDAD = "1234";

//	CONSTRUCTOR
	public SmartHome(double temperaturaInicial) {
		if (temperaturaInicial <= TEMPERATURA_MAXIMA && temperaturaInicial >= TEMPERATURA_MINIMA) {
			this.temperatura = temperaturaInicial;
		} else {
			this.temperatura = 22.0;
		}
		this.estadoLuces = false; // LAS LUCES COMIENZAN APAGADAS
		this.alarmaActivada = true; // LA ALARMA COMIENZA ACTIVADA
		this.intentosCodigo = 0; // SIN INTENTOS FALLIDOS
	}

//	METODOS
	public void subirTemperatura(double incremento) {
//		Incrementa la temperatura en la cantidad indicada (por ejemplo, si la temperatura está en 20 y 
//		el incremento es de una unidad, la temperatura actual será de 21), 
//		Si sobrepasa del valor máximo permitido debe emitir un mensaje de 
//		error indicando la situación. 
//		En caso de realizar la operación con éxito emitir un mensaje de confirmación 
//		y muestra el nuevo valor de la temperatura.
		double nuevaTemperatura = temperatura + incremento;
		if (nuevaTemperatura <= TEMPERATURA_MAXIMA) {
			temperatura = nuevaTemperatura;
			System.out.println("Temperatura aumentada exitosamente. Nueva temperatura: " + temperatura + "°C.");
		} else {
			System.out.println("Error. Sobrepasa el valor maximo de temperatura de " + TEMPERATURA_MAXIMA + "°C.");
		}
	}

	public void bajarTemperatura(double decremento) {
//		decrementa la temperatura en la cantidad indicada (por ejemplo, si la temperatura está en 20 y 
//		el decremento es de una unidad, la temperatura actual será de 19), 
//		Si sobrepasa del valor mínimo permitido debe emitir un mensaje de 
//		error indicando la situación. 
//		En caso de realizar la operación con éxito emitir un mensaje de confirmación y muestra el nuevo valor de 
//		la temperatura. 
		double nuevaTemperatura = temperatura - decremento;
		if (nuevaTemperatura >= TEMPERATURA_MINIMA) {
			temperatura = nuevaTemperatura;
			System.out.println("Temperatura disminuida exitosamente. Nueva temperatura: " + temperatura + "°C.");
		} else {
			System.out.println("Error. No llega al minimo de temperatura de " + TEMPERATURA_MINIMA + "°C.");
		}
	}

	public void desactivarAlarma(String codigo) {
//		 Desactiva la alarma si el código es correcto. 
//		 Si se ingresa un código incorrecto tres veces, se bloquea la 
//		 alarma. 
//		 Además, se debe especificar la situación del atributo de 
//		 intentos restantes. 

		if (!alarmaActivada) {
			System.out.println("La alarma ya está desctivada");
			return;
		}

		if (intentosCodigo >= INTENTOS_MAXIMOS) {
			System.out.println("Alarma bloqueada por demasiados intentos incorrectos.");
			return;
		}

		if (codigo.equals(CODIGO_SEGURIDAD)) { 							// Compara el código que ingresó el usuario con el código correcto ("1234")
			alarmaActivada = false; 									// Si el código es correcto, se desactiva la alarma.
			intentosCodigo = 0; 										// Se reinicia el contador de intentos fallidos, ya que se ingresó el código correcto.
			System.out.println("Alarma desactivada correctamente");

		} else {
			int intentosRestantes = INTENTOS_MAXIMOS - intentosCodigo; 	// Calcula cuántos intentos le quedan al usuario.

			if (intentosRestantes > 0) {
				System.out.println("Codigo incorrecto. Intentos restantes: " + intentosRestantes);
			} else {
				System.out.println("Codigo incorrecto. Alarma bloqueada.");
			}

		}
	}

	public boolean getEstadoLuces() {
		return estadoLuces;
	}

	public void setEstadoLuces(boolean estadoLuces) {
		this.estadoLuces = estadoLuces;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public boolean isAlarmaActivada() {
		return alarmaActivada;
	}

	public void setAlarmaActivada(boolean alarmaActivada) {
		this.alarmaActivada = alarmaActivada;
	}

	public boolean isLucesEncendidas() {
		return estadoLuces;
	}

	public void encenderLuces() {
		estadoLuces = true;
	}

	public void apagarLuces() {
		estadoLuces = false;
		
	}

	public void activarAlarma() {
		alarmaActivada = true;
		
	}

	

}
