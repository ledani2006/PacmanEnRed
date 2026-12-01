package Cliente;

import Sala.EstadoSala;
import Sala.Sala;

public interface ServicioSalaEspera {
	// Pre: sala != null. El usuario debe encontrarse en una sala
	// Post: Se cancela la sala en la que se encuentra el usuario.
	//       Devuelve un objeto que indica si ha habido exito o no.
	public abstract Resultado<Void> cancelarSala(Sala sala);
	
	// Pre: El usuario debe encontrarse en una sala.
	// Post: Devuelve un objeto que indica si ha habido exito o no.
	public abstract Resultado<Void> prepararse();
	
	// Pre: El usuario debe encontrarse en una sala.
	// Post: Devuelve un objeto que indica si ha habido exito o no, 
	//       en cuyo caso contiene el estado de la sala.
	public abstract Resultado<EstadoSala> obtenerEstadoSala();
}
