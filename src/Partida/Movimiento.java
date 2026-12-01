package Partida;

public class Movimiento {
	private final Jugador claveJugador;
	private final Direccion nuevaDireccion;
	
	// Pre: j != null, d != null
	// Post: Crea un movimiento asociado al jugador j y a la dirección d
	public Movimiento(Jugador j, Direccion d) {
		this.claveJugador = j;
		this.nuevaDireccion = d;
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve el jugador asociado al movimiento
	public Jugador obtenerJugador() {
		return this.claveJugador;
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve la dirección asociada al movimiento
	public Direccion obtenerDireccion() {
		return this.nuevaDireccion;
	}
}
