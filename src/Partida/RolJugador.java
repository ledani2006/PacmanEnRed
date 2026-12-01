package Partida;

import Generico.Codificable;

public abstract class RolJugador implements Codificable {
	// Pre: No hay precondición
	// Post: devuelve si el rol es un rol de anfitrión
	public abstract boolean esAnfitrion();
}
