package Cliente;

import Partida.Direccion;
import Partida.EstadoPartida;
import Partida.Mapa;

public interface ServicioPartida {
	// Pre: El jugador debe encontrarse en una partida
	// Post: devuelve un objeto que indica si ha habido exito o no
	public abstract Resultado<Void> moverJugador(Direccion dir);
	
	// Pre: El jugador debe encontrarse en una partida.
	// Post: devuelve un objeto que indica si ha habido exito o no,
	//       en cuyo caso contiene el mapa de la partida.
	public abstract Resultado<Mapa> obtenerMapa();
	
	// Pre: El jugador debe encontrarse en una partida.
	// Post: devuelve un objeto que indica si ha habido exito o no,
	//       en cuyo caso contiene el estado de la partida.	
	public abstract Resultado<EstadoPartida> obtenerEstadoPartida();
}
