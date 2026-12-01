package Comandos;

import Generico.Codificable;
import Respuestas.Respuesta;

public interface Comando<T> extends Codificable {
	// Pre: t != null 
	// Post: Ejecuta una acción sobre el objeto t dado como argumento y devuelve una
	//       respuesta que informa sobre su éxito y/o proporciona información consultada.
	public abstract Respuesta ejecutar(T t);
}
