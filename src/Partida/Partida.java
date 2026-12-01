package Partida;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import Cliente.Log;

public class Partida extends Thread {
	Queue<Movimiento> movimientosPendientes;
	private Map<Jugador, Jugador> jugadores;
	private Mapa mapa;
	private Collection<Fantasma> fantasmas;
	private EstadoPartida estado;
	private boolean empezada;

	// Pre: Ningún argumento puede ser nulo
	//      Las posiciones de los jugadores y fantasmas deben ser posiciones en el mapa
	//      no ocupadas por una pared, y no deben solapar.
	// Post: Crea una partida con los argumentos dados.
	public Partida(Mapa mapa, Jugador anfitrion, Jugador invitado, Collection<Fantasma> fantasmas) {
		this.mapa = mapa;

		this.movimientosPendientes = new ConcurrentLinkedQueue<>();
		this.fantasmas = fantasmas;

		this.jugadores = new HashMap<>(2);

		this.jugadores.put(anfitrion, anfitrion);
		this.jugadores.put(invitado, invitado);

		Collection<ElementoAvanzable> elementosAvanzables = new ArrayList<>();

		for (Fantasma f : fantasmas) {
			elementosAvanzables.add(f);
		}

		elementosAvanzables.add(anfitrion);
		elementosAvanzables.add(invitado);

		this.estado = new EstadoPartida(false, elementosAvanzables);
	}

	// Pre: No hay precondiciones
	// Post: Interrumpe la partida, así parandola en el momento.
	public void interrumpir() {
		this.estado.abrirEscritura();
		
		try {
			this.interrupt();
		} finally {
			this.estado.cerrarEscritura();
		}
	}

	// Pre: La partida no debe estar empezada.
	// Post: Empieza la partida.
	public void empezar() {
		if (!this.empezada)
			this.start();
		this.empezada = true;
	}

	// Pre: No hay precondiciones
	// Post: devuelve si la partida está activa o no
	public boolean activa() {
		this.estado.abrirLectura();

		try {
			return this.empezada && !this.isInterrupted() && this.hayAlgunJugadorVivo() && this.mapa.quedanPuntos();
		} finally {
			this.estado.cerrarLectura();
		}
	}

	// Pre: movimiento != null
	// Post: Agrega un movimiento a la cola de movimientos pendientes de la partida.
	public void encolarMovimiento(Movimiento movimiento) {
		// Uso concurrentLinkedQueue por lo que es thread-safe
		this.movimientosPendientes.add(movimiento);
	}

	// Pre: No hay precondiciones
	// Post: Devuelve el estado actual de la partida.
	public EstadoPartida obtenerEstado() {
		return this.estado;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve el mapa actual
	public Mapa obtenerMapa() {
		return this.mapa;
	}

	// Este hilo contiene el bucle principal de la partida.
	@Override
	public void run() {
		Movimiento movAux;

		try {
			Thread.sleep(500);
			while (!this.isInterrupted() && this.hayAlgunJugadorVivo() && this.mapa.quedanPuntos()) {
				while ((movAux = this.movimientosPendientes.poll()) != null) {
					this.realizarMovimiento(movAux);
				}

				calcularColisionesJugadorPunto();
				calcularColisionesJugadorFantasma();
				this.avanzarJugadores();
				calcularColisionesJugadorFantasma();
				this.avanzarFantasmas();
				Thread.sleep(300); // ~3 actualizaciones por segundo
			}

			this.estado.finalizar();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			// se ignora. si se llega aquí es por que se ha cancelado la partida
		}
	}

	private void calcularColisionesJugadorPunto() {
		this.estado.abrirEscritura();

		try {
			for (Jugador j : this.jugadores.values()) {
				if (j.vivo()) {
					if (this.mapa.hayPunto(j.obtenerPosicion())) {
						this.mapa.eliminarPunto(j.obtenerPosicion());
						j.incrementarPuntuacion();
					}
				}
			}
		} finally {
			this.estado.cerrarEscritura();
		}
	}

	private void calcularColisionesJugadorFantasma() {
		this.estado.abrirEscritura();

		try {
			for (Jugador j : this.jugadores.values()) {
				if (j.vivo()) {
					for (Fantasma f : this.fantasmas) {
						if (j.obtenerFila() == f.obtenerFila() && j.obtenerColumna() == f.obtenerColumna()) {
							j.morir();
						}
					}
				}
			}
		} finally {
			this.estado.cerrarEscritura();
		}
	}

	private void avanzarFantasmas() {
		this.estado.abrirEscritura();

		try {
			for (Fantasma f : this.fantasmas) {
				f.actualizarDireccion();
				f.avanzar();
			}
		} finally {
			this.estado.cerrarEscritura();
		}
	}

	private void avanzarJugadores() {
		this.estado.abrirEscritura();

		try {
			for (Jugador j : this.jugadores.values()) {
				if (j.puedeAvanzar())
					j.avanzar();
			}
		} finally {
			this.estado.cerrarEscritura();
		}
	}

	private boolean hayAlgunJugadorVivo() {
		this.estado.abrirLectura();

		try {
			for (Jugador j : this.jugadores.values()) {
				if (j.vivo())
					return true;
			}
			return false;
		} finally {
			this.estado.cerrarLectura();
		}
	}

	private void realizarMovimiento(Movimiento mov) {
		this.estado.abrirEscritura();

		try {
			Jugador j = this.jugadores.get(mov.obtenerJugador());
			if (j.vivo()) {
				j.cambiarDireccion(mov.obtenerDireccion());
			}
		} finally {
			this.estado.cerrarEscritura();
		}
	}
}
