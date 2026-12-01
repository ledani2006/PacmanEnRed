package Partida;

public class Posicion implements Cloneable {
	public int fila;
	public int columna;
	
	// Pre: fila >= 0, columna >= 0
	// Post: Crea un objeto Posicion con la fila y columna dados como argumentos
	public Posicion(int fila, int columna) {
		this.fila = fila;
		this.columna = columna;
	}
	
	// Pre: No hay precondición
	// Post: Devuelve si otro es un objeto Posicion igual
	@Override
	public boolean equals(Object otro) {
		if (otro == null) return false;
		if (!(otro instanceof Posicion)) return false;
		
		Posicion pos = (Posicion) otro;
		return this.fila == pos.fila && this.columna == pos.columna;
	}
	
	// Pre: No hay precondición
	// Post: Devuelve un objeto Posicion igual
	@Override
	public Posicion clone() {
		return new Posicion(this.fila, this.columna);
	}
}
