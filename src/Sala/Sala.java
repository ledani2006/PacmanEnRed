package Sala;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import Generico.Codificable;
import Partida.Fantasma;
import Partida.Jugador;
import Partida.Mapa;
import Partida.Partida;
import Partida.Posicion;
import Partida.RolJugadorAnfitrion;
import Partida.RolJugadorInvitado;
import Persistencia.Persistencia;

public class Sala implements Codificable {
	private final Usuario anfitrion;
	private Usuario invitado;
	private Partida partida;
	private volatile boolean cancelada;
	private boolean anfitrionPreparado;
	private boolean invitadoPreparado;
	private ReadWriteLock lock;
	
	// Pre: usuario != null
	// Post: Crea una sala cuyo anfitrion es el objeto Usuario dado
	public Sala(Usuario anfitrion) {
		this.anfitrion = anfitrion;
		this.invitado = null;
		this.partida = null;
		this.cancelada = false;
		this.partida = null;
		this.lock = new ReentrantReadWriteLock();
	}
	

	// Pre: No hay precondicion
	// Post: Devuelve el estado de la sala
	public EstadoSala obtenerEstado() {
		this.lock.readLock().lock();
		
		try {
			return new EstadoSala(cancelada, invitado != null, anfitrionPreparado, invitadoPreparado);
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: u != null
	// Post: devuelve si u es uno de los usuarios unidos en la sala.
	public boolean esUsuario(Usuario u) {
		this.lock.readLock().lock();
		
		try {
			if (anfitrion.equals(u)) return true;
			if (invitado != null && invitado.equals(u)) return true;
			return false;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: esUsuario(u)
	// Post: marca al usuario como preparado
	public void marcarPreparado(Usuario usuario) {
		this.lock.writeLock().lock();
		
		try {
			if (anfitrion.equals(usuario)) {
				this.anfitrionPreparado = true;
			}
			
			if (invitado != null && invitado.equals(usuario)) {
				this.invitadoPreparado = true;
			}
			
			if (this.anfitrionPreparado && this.invitadoPreparado) {
				this.partida = this.crearPartida();
				this.partida.empezar();
			}
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: invitado != null, sala.abierta()
	// Post: Une el usuario invitado a la sala y como resultado la sala se cierra.
	public void unirse(Usuario invitado) {
		this.lock.writeLock().lock();
		
		try {
			if (this.invitado != null) throw new IllegalStateException("Ya se ha unido un invitado");
			if (this.cancelada) throw new IllegalStateException("La sala se ha cancelado");
			this.invitado = invitado;
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve si la sala está abierta a que un invitado se una.
	public boolean abierta() {
		this.lock.readLock().lock();
		
		try {
			return (this.invitado == null && !this.cancelada);
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve si la sala está cancelada o no.
	public boolean cancelada() {
		this.lock.readLock().lock();
		
		try {
			return this.cancelada;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Cierra la sala
	public void cancelar() {
		this.lock.writeLock().lock();
		
		try {
			this.cancelada = true;
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: !sala.abierta()
	// Post: devuelve el objeto partida de la sala.
	public Partida obtenerPartida() {
		this.lock.readLock().lock();
		
		try {
			if (this.partida == null) throw new IllegalStateException("No hay suficientes usuarios para empeza la partida");
			return this.partida;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondición
	// Post: devuelve el hash del objeto sala.
	@Override
	public int hashCode() {	
		// No me hace falta sincronizar, pues no se puede modificar nunca el anfitrión.
		return this.anfitrion.hashCode();
	}
	
	// Pre: No hay precondición
	// Post: devuelve si otro es sala y si tiene el mismo anfitrión.
	@Override 
	public boolean equals(Object otro) {
		// No me hace falta sincronizar, pues no se puede modificar nunca el anfitrión.
		if (!(otro instanceof Sala)) return false;
		
		Sala otra = (Sala) otro;
		
		return this.anfitrion.equals(otra.anfitrion);
	}
	
	// Pre: No hay precondiciones
    // Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		this.lock.readLock().lock();
		
		try {
			return this.anfitrion.aBytes();
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve la dirección del anfitrión, usada como parte del identificador de la sala
	public InetAddress obtenerDireccion() {
		// No me hace falta sincronizar, pues no se puede modificar nunca el anfitrión.
		return this.anfitrion.obtenerDireccion();
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve el puerto del anfitrión, usado como parte del identificador de la sala
	public int obtenerPuerto() {
		// No me hace falta sincronizar, pues no se puede modificar nunca el anfitrión.
		return this.anfitrion.obtenerPuerto();
	}
	
	
	
	// Pre: Debe ser la primera vez que se llama sobre este objeto Sala.
	// Post: Crea la partida asociada a la sala.
	private Partida crearPartida() {
		Mapa mapa = Persistencia.obtenerMapa();
		List<Posicion> posicionesJugadores = Persistencia.obtenerPosInicialesJugadores();
		List<Posicion> posicionesFantasmas = Persistencia.obtenerPosInicialesFantasmas();
		
		Jugador jugadorAnfitrion = new Jugador(posicionesJugadores.get(0), 3, mapa, 
				new RolJugadorAnfitrion(), this.anfitrion);
		Jugador jugadorInvitado = new Jugador(posicionesJugadores.get(1), 3, mapa,
				new RolJugadorInvitado(), this.invitado);
		
		List<Fantasma> fantasmas = new ArrayList<Fantasma>();
		
		for (Posicion p : posicionesFantasmas) {
			fantasmas.add(new Fantasma(p,  mapa));
		}
		
		return new Partida(mapa, jugadorAnfitrion, jugadorInvitado, fantasmas);		
	}
}
