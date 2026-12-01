package Partida;

public interface Direccionable {
	// Pre: nuevaDireccion != null
	// Post: cambia la dirección a la nueva indicada.
	public abstract void cambiarDireccion(Direccion nuevaDireccion);
}
