package Comandos;

import Sala.Salas;
import Respuestas.Respuesta;

public interface ComandoSalas extends Comando<Salas> {
	// Pre: salas != null
	// Post: ejecuta una acción sobre las salas pasadas como argumento
	//       Devuelve una respuesta informado del éxito de esta operación
	@Override
	public abstract Respuesta ejecutar(Salas salas);
}
