package ProtocoloRed;

/* Define las constantes con los códigos que representan 
 * cada comando/respuesta/objeto según el protocolo
 * de red establecido.
 */

public class Protocolo {
	// Comandos sala
	public static final byte VALOR_CREAR_SALA = (byte) 1;
	public static final byte VALOR_OBTENER_SALAS = (byte) 2;
	public static final byte VALOR_UNIRSE_A_SALA = (byte) 3;
	public static final byte VALOR_CANCELAR_SALA = (byte) 4;
	public static final byte VALOR_COMANDO_ACTUALIZAR_SALA = (byte) 15;
	
	// Comandos partida
	public static final byte VALOR_PREPARADO = (byte) 5;
	public static final byte VALOR_MOVER = (byte) 6;
	public static final byte VALOR_OBTENER_MAPA = (byte) 7;
	public static final byte VALOR_OBTENER_ESTADO_PARTIDA = (byte) 8;

	// Respuestas
	public static final byte VALOR_OK = (byte) 10;
	public static final byte VALOR_ERROR = (byte) 11;
	public static final byte VALOR_MAPA = (byte) 12;
	public static final byte VALOR_ESTADO_PARTIDA = (byte) 13;
	public static final byte VALOR_SALAS_ABIERTAS = (byte) 14;
	public static final byte VALOR_RESPUESTA_ACTUALIZAR_SALA = (byte) 16;
	
	// Direcciones
	public static final byte VALOR_ARRIBA = (byte) 30;
	public static final byte VALOR_ABAJO = (byte) 31;
	public static final byte VALOR_IZQUIERDA = (byte) 32;
	public static final byte VALOR_DERECHA = (byte) 33;

	// Elementos
	public static final byte VALOR_PARED = (byte) 40;
	public static final byte VALOR_VACIO = (byte) 41;
	public static final byte VALOR_PUNTO = (byte) 42;
	
	public static final byte VALOR_ANFITRION = (byte) 50;
	public static final byte VALOR_INVITADO = (byte) 51;
	public static final byte VALOR_FANTASMA = (byte) 52;
	
	// Estado sala
	public static final byte VALOR_SALA_CANCELADA = (byte) 70;
	public static final byte VALOR_SALA_ACTIVA = (byte) 71;
	public static final byte VALOR_JUGADOR_NO_PRESENTE = (byte) 72;
	public static final byte VALOR_JUGADOR_PRESENTE = (byte) 73;
	public static final byte VALOR_JUGADOR_PREPARADO = (byte) 74;
	
	// Estado partida
	public static final byte VALOR_PARTIDA_ACTIVA = (byte) 54;
	public static final byte VALOR_PARTIDA_FINALIZADA = (byte) 55;
}
