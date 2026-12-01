package Cliente;

public class Resultado<T> {
	private boolean exito;
	private T dato;
	
	// Pre: No hay precondición
	// Post: crea un objeto resultado con el exito y dato t dados.
	public Resultado(boolean exito, T t) {
		this.exito = exito;
		this.dato = t;
	}
	
	// Pre: No hay precondición
	// Post: devuelve si el resultado de una operación fue exitoso o no.
	boolean huboExito() { return this.exito; }
	
	// Pre: huboExito().
	// Post: devuelve el objeto que envuelve el resultado.
	T obtenerDato() { return this.dato; }
}
