package Comandos;

import Partida.Partida;
import Respuestas.Respuesta;

public interface ComandoPartida extends Comando<Partida> {
	// Pre: partida != null
	// Post: Realiza una acción sobre la partida dada como argumento.
	//       Devuele una respuesta que informa sobre su éxito.
	@Override
	public abstract Respuesta ejecutar(Partida partida);
}
