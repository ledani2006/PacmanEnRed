package Partida;

import ProtocoloRed.Protocolo;

public class Fantasma extends ElementoAvanzable {
	private Posicion posicionAux = new Posicion(0, 0);
	
	// Pre: fila >= 0, columna >= 0, vidas > 0, rol != null, mapa != null
	//      mapa.existePosicion(fila, columna), !mapa.hayPared(fila, columna)
	// Post: crea un fantasma en la posición dada
	public Fantasma(Posicion inicial, Mapa mapa) {
		super(inicial, mapa);		
	}

	
	
	// No sirve para poder operar con el.
	public Fantasma(Posicion posicion) { super(posicion); }
	
	

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { 
				Protocolo.VALOR_FANTASMA,
				(byte) this.posicion.fila, (byte) this.posicion.columna
		};
	}

	// Pre: mapa != null, el fantasma ocupa una posicion válida del mapa
	// Post: Con la dirección actual, determina si puede avanzar a la próxima posición.
	@Override
	public boolean puedeAvanzar() {
		this.posicionAux.fila = this.posicion.fila + this.direccion.desplazamientoVertical();
		this.posicionAux.columna = this.posicion.columna + this.direccion.desplazamientoLateral();
		
		return mapa.existePosicion(this.posicionAux) &&
			  !mapa.hayPared(this.posicionAux);
	}
	
	// Pre: puedeAvanzar()
	// Post: Avanza una posición según su dirección actual.
	@Override
	public void avanzar() {
		this.posicion.fila = this.posicion.fila + this.direccion.desplazamientoVertical();
		this.posicion.columna = this.posicion.columna + this.direccion.desplazamientoLateral();
	}

	// Pre : No hay precondiciones.
	// Post: decide la dirección siguiente que usará para avanzar.
	public void actualizarDireccion() {
	    this.posicionAux.fila = this.posicion.fila + this.direccion.desplazamientoVertical();
		this.posicionAux.columna = this.posicion.columna + this.direccion.desplazamientoLateral();
	    
	    if (!mapa.existePosicion(this.posicionAux) ||
	    	 mapa.hayBifurcacion(this.posicionAux) || 
	    	 mapa.hayPared(this.posicionAux)) {
	        this.direccion = siguienteDireccion(mapa);
	    }
	}
	
	// Pre: mapa != null
	// Post: devuelve una dirección a la que se puede avanzar.
	private Direccion siguienteDireccion(Mapa mapa) {
		Direccion nueva = null;
	    
	    // Buscamos de forma aleatoria una dirección que NO tenga pared
	    do {
	        nueva = Direccion.direccionAleatoria();
	        this.posicionAux.fila = this.posicion.fila + nueva.desplazamientoVertical();
			this.posicionAux.columna = this.posicion.columna + nueva.desplazamientoLateral();
	    } while (!mapa.existePosicion(this.posicionAux) || 
	    		  mapa.hayPared(this.posicionAux));
	    
	    return nueva;
	}
}
