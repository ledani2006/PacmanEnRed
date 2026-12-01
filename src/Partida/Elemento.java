package Partida;

import Generico.Codificable;

public abstract class Elemento implements Codificable {
	protected Posicion posicion;
	
	// Pre: fila >= 0, columna >= 0
	// Post: Crea un Elemento en la fila y columna dadas.
	public Elemento(Posicion posicion) {
		if (posicion.fila < 0 ) {
			throw new IllegalArgumentException("La fila debe ser igual o mayor a 0");
		}
		
		if (posicion.columna < 0) {
			throw new IllegalArgumentException("La columna debe ser igual o mayor a 0");
		}
		
		this.posicion = posicion.clone();
	}
	
	protected Elemento() {}
	
	// Pre: No hay precondición.
	// Post: devuelve la fila en la que se encuentra el elemento.
	public int obtenerFila() {
		return this.posicion.fila;
	}

	// Pre: No hay precondición.
	// Post: devuelve la columna en la que se encuentra el elemento.
	public int obtenerColumna() {
		return this.posicion.columna;
	}
	
	// Pre: No hay precondición
	// Post: Devuelve la posición del elemento
	public Posicion obtenerPosicion() {
		return this.posicion;
	}
}
