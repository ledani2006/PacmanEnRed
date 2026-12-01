package Partida;

public abstract class ElementoAvanzable extends Elemento {
	protected Direccion direccion;
	protected Mapa mapa;
	
	// Pre: inicial.fila >= 0, inicial.columna >= 0, mapa != null,
	//      mapa.existePosicion(inicial), !mapa.hayPared(inicial)
	// Post: Crea el elemento avanzable en la posición dada.
	public ElementoAvanzable(Posicion inicial, Mapa mapa) {
		super(inicial);
		
		if (!mapa.existePosicion(inicial)) {
			throw new IllegalArgumentException("No existe la posicion dada en el mapa");
		}
		
		if (mapa.hayPared(inicial)) {
			throw new IllegalArgumentException("Hay una pared en la posición dada, no se puede poner ahí el elemento avanzable");
		}
		
		this.direccion = Direccion.direccionAleatoria();
		this.mapa = mapa;
	}
	
	// Pre: inicial != null. solo se debe usar con el propósito expreso 
	//      de tener un objeto que transporte únicamente la posición del 
	//      elemento avanzable
	// Post: Crea un objeto ElementoAvanzable en la posición inicial dada.
	protected ElementoAvanzable (Posicion inicial) {super(inicial);}
	
	// Pre: No hay precondicion
	// Post: Con la dirección actual, determina si puede avanzar a la próxima posición.
	public abstract boolean puedeAvanzar();
	
	// Pre: puedeAvanzar()
	// Post: Avanza una posición según su dirección actual.
	public abstract void avanzar();
}
