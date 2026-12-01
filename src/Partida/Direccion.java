package Partida;

import java.util.Random;

import Generico.Codificable;
import ProtocoloRed.Protocolo;

public enum Direccion implements Codificable {
	ARRIBA(Protocolo.VALOR_ARRIBA),
	ABAJO(Protocolo.VALOR_ABAJO),
	IZQUIERDA(Protocolo.VALOR_IZQUIERDA),
	DERECHA(Protocolo.VALOR_DERECHA);
	
	private static Random rng = new Random();
	private static Direccion[] todasDirecciones = new Direccion[] {
			Direccion.ARRIBA, Direccion.ABAJO,
			Direccion.IZQUIERDA, Direccion.DERECHA
	};
	private final byte valorProtocolo;
	
	private Direccion(int valorProtocolo) {
		this.valorProtocolo = (byte) valorProtocolo;
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve el desplazamiento vertical asociado a la dirección.
	public int desplazamientoVertical() {
		if (this == ARRIBA) return -1;
		if (this == ABAJO) return 1;
		return 0;
	}
	
	// Pre: No hay precondiciones
    // Post: devuelve el desplazamiento lateral asociado a la dirección.	
	public int desplazamientoLateral() {
		if (this == IZQUIERDA) return -1;
		if (this == DERECHA) return 1;
		return 0;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[]{ this.valorProtocolo };
	}
	
	// Pre: No hay precondiciones.
	// Post: devuelve una dirección aleatoria.
	public static Direccion direccionAleatoria() {
		return Direccion.todasDirecciones[Direccion.rng.nextInt(Direccion.todasDirecciones.length)];
	}
	
	// Pre: num debe figurar como una de las representaciones de una dirección
	//      según el protocolo especificado.
	// Post: devuelve el objeto Direccion correspondiente a num según el protocolo.
	public static Direccion obtenerDireccion(int num) {
		if (num == ARRIBA.valorProtocolo) return ARRIBA;
		if (num == ABAJO.valorProtocolo) return ABAJO;
		if (num == IZQUIERDA.valorProtocolo) return IZQUIERDA;
		if (num == DERECHA.valorProtocolo) return DERECHA;
		throw new IllegalArgumentException("El valor dado no representa a ninguna dirección.");
	}
}
