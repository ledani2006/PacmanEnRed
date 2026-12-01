package Persistencia;

import java.util.List;

import Partida.Mapa;
import Partida.Posicion;

public class Persistencia {
	private static final ServicioEsquemaMapa esquema = EsquemaMapaXML.obtenerEsquemaMapa();
	
	// Pre: No hay precondiciones
	// Post: Devuelve un mapa válido para usar.
	public static Mapa obtenerMapa() {
		return new Mapa(
				esquema.numFilas(), esquema.numColumnas(), 
				esquema.obtenerMapaBytes().clone());
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve unas posiciones iniciales de jugadores válidas para el mapa
	//       que devuelve obtenerMapa
	public static List<Posicion> obtenerPosInicialesJugadores() {
		return esquema.posicionesInicialesJugadores();
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve unas posiciones iniciales de fantasmas válidas para el mapa
	//       que devuelve obtenerMapa
	public static List<Posicion> obtenerPosInicialesFantasmas() {
		return esquema.posicionesInicialesFantasmas();
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el número máximo de fantasmas permitidos en el mapa 
	//       obtenido por obtenerMapa
	public static int numFantasmasPermitidos() {
		return esquema.numFantasmasPermitidos();
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el número máximo de jugadores permitidos en el mapa 
	//       obtenido por obtenerMapa
	public static int numJugadoresPermitidos() {
		return esquema.numJugadoresPermitidos();
	}
}
