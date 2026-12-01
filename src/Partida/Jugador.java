package Partida;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import Sala.Usuario;

public class Jugador extends ElementoAvanzable implements Direccionable {
	private int vidas;
	private int puntuacion;
	private Posicion posicionInicial;
	private RolJugador rol;
	private Usuario controlador;
	
	private Posicion posicionAux = new Posicion(0, 0);
;
	
	// Pre: fila >= 0, columna >= 0, vidas > 0, rol != null, mapa != null
	//      mapa.existePosicion(fila, columna), !mapa.hayPared(fila, columna),
	//      usuario != null
	// Post: crea un jugador en la posicion indicada, con las vidas, rol y usuario dados.
	public Jugador(Posicion inicial, int vidas, Mapa mapa, 
			RolJugador rol, Usuario controlador) {
		super(inicial, mapa);
		
		if (vidas < 0) throw new IllegalArgumentException("El número de vidas del jugador debe ser positivo");
		if (rol == null) throw new IllegalArgumentException("Rol no puede ser nulo");
		
		this.posicionInicial = inicial.clone();
		this.vidas = vidas;
		this.rol = rol;
		this.controlador = controlador;
		this.puntuacion = 0; 
	}
	
	
	
	
	// Solo para poder representarlo
	public Jugador(Posicion inicial, int vidas, int puntuacion, 
			RolJugador rol, Usuario controlador) {
		super(inicial);
		
		if (vidas < 0) throw new IllegalArgumentException("El número de vidas del jugador debe ser positivo");
		if (rol == null) throw new IllegalArgumentException("Rol no puede ser nulo");
		
		this.posicionInicial = inicial.clone();
		this.vidas = vidas;
		this.direccion = Direccion.ARRIBA;
		this.puntuacion = puntuacion; 
		this.rol = rol;
	}
	
	
	
	
	
	// Pre: usuario != null
	// Post: Se crea un jugador que se puede usar exclusivamente para comparar contra otros
	public Jugador(Usuario controlador) {
		super(new Posicion(0,0));
		this.controlador = controlador;
	}
	
	// Pre: No hay precondición
	// Post: devuelve si el jugador es anfitrión
	public boolean esAnfitrion() {
		return this.rol.esAnfitrion();
	}
	
	
	// Pre: No hay precondiciones
	// Post: devuelve si el jugador está vivo, es decir, si le quedan vidas.
	public boolean vivo() {
		return (this.vidas > 0);
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve el nº de vidas restantes al jugador.
	public int vidas() {
		return this.vidas;
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve la puntuación del jugador
	public int puntuacion() {
		return this.puntuacion;
	}
	
	// Pre: No hay precondiciones
	// Post: incrementa en una unidad la puntuación del jugador
	public void incrementarPuntuacion() {
		this.puntuacion++;
	}
	
	// Pre: No hay precondiciones
	// Post: El jugador "muere", es decir, pierde una vida y regresa a su posición de inicio.
	public void morir() {
		this.posicion.fila = this.posicionInicial.fila;
		this.posicion.columna = this.posicionInicial.columna;
		this.vidas--;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el rol del jugador.
	public RolJugador rolJugador() {
		return this.rol;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			baos.write(this.rol.aBytes());
		    baos.write(this.posicion.fila);
		    baos.write(this.posicion.columna);
		    baos.write(this.vidas);
		    baos.write(this.puntuacion);
		    
		    return baos.toByteArray();
		} catch (IOException e) {
			throw new RuntimeException("Error al serializar Jugador", e);
		}
	}

	// Pre: No hay precondicion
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

	// Pre: nuevaDireccion != null
	// Post: cambia la dirección a la nueva indicada.
	@Override
	public void cambiarDireccion(Direccion nuevaDireccion) {
		this.direccion = nuevaDireccion;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el hash del jugador
	@Override
	public int hashCode() {
		return this.controlador.hashCode();
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve si otro es igual al jugador
	@Override
	public boolean equals(Object otro) {
		if (otro == null) return false;
		if (!(otro instanceof Jugador)) return false;
		
		Jugador jugador = (Jugador) otro;
		return this.controlador.equals(jugador.controlador);
	}
	
	
	// Pre: No hay precondiciones
	// Post: devuelve una representación en texto del jugador.
	@Override
	public String toString() {
		return this.controlador.toString();
	}
}
