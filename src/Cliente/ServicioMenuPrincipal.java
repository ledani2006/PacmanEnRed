package Cliente;

import Sala.Sala;
import Sala.Salas;

public interface ServicioMenuPrincipal {
	// Pre: El usuario no se puede encontrar ya en una sala
	//      No se debe haber cerrado el ServicioMenuPrincipal.
	// Post: Crea una sala en la que es el usuario es el anfitrión
	//       Devuelve un objeto resultado que indica si se ha podido realizar.
	public abstract Resultado<Void> crearSala();
	
	// Pre: El usuario no se puede encontrar ya en una sala. sala != null
	//      No se debe haber cerrado el ServicioMenuPrincipal.
	// Post: El usuario se une a la sala indicada.
	//       Devuelve un objeto resultado que indica si se ha podido realizar.
	public abstract Resultado<Void> unirseASala(Sala sala);
	
	// Pre: No se debe haber cerrado el ServicioMenuPrincipal.
	// Post: Devuelve un objeto resultado que indica si se ha podido realizar, 
	//       en cuyo caso contiene una colección de las salas abiertas a la que unirse.
	public abstract Resultado<Salas> obtenerSalas();
	
	// Pre: No se debe haber cerrado el ServicioMenuPrincipal.
	// Post: Crea un objeto sala en el que el usuario que lo llama es el anfitrión.
	public abstract Sala salaAnfitrion();
	
	// Pre: No hay precondición.
	// Post: se cierra el ServicioMenuPrincipal.
	public abstract void cerrar();
}
