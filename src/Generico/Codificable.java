package Generico;

public interface Codificable {
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	public abstract byte[] aBytes();
}
