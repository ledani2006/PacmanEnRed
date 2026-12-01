package Comandos;

import Respuestas.Respuesta;
import Sala.Sala;

public interface ComandoSala extends Comando<Sala> {
	// Pre: sala != null
	// Post: ejecuta una acción sobre la sala pasada como argumento.
	//       Devuelve una respuesta informado del éxito de esta operación
	@Override
	public abstract Respuesta ejecutar(Sala sala);
}
