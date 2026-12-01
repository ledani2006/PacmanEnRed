package Persistencia;

import java.util.List;

import Partida.Posicion;

public interface ServicioEsquemaMapa {
	// Pre: No hay preconcidiones
	// Post: Devuelve el número de filas del mapa
	public abstract int numFilas();
	
	// Pre: No hay preconcidiones
	// Post: Devuelve el número de columnas del mapa
	public abstract int numColumnas();
	
	// Pre: No hay preconcidiones
	// Post: Devuelve el número máximo de fantasmas que puede haber
	public abstract int numFantasmasPermitidos();
	
	// Pre: No hay preconcidiones
	// Post: Devuelve el número máximo de jugadores que puede haber
	public abstract int numJugadoresPermitidos();

	// Pre: No hay preconcidiones
	// Post: Devuelve una lista con las posibles posiciones iniciales de los fantasmas
	//       La longitud de dicha lista será de numFantasmasPermitidos()
	public abstract List<Posicion> posicionesInicialesFantasmas();

	// Pre: No hay preconcidiones
	// Post: Devuelve una lista con las posibles posiciones iniciales de los jugadores
	//       La longitud de dicha lista será de numJugadoresPermitidos()
	public abstract List<Posicion> posicionesInicialesJugadores();

	// Pre: No hay preconcidiones
	// Post: Devuelve una representación del mapa siguiendo la especificación del protocolo.
	public abstract byte[] obtenerMapaBytes();
}
