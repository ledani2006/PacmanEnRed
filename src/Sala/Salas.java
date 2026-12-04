package Sala;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Collections;
import java.util.ArrayList;
import Generico.Codificable;

// Todos los métodos son Thread-Safe

public class Salas implements Codificable, Iterable<Sala>{
	private final int capacidadMaxima;
	private HashMap<Sala, Sala> salas;
	private ReadWriteLock lock;
	
	// Pre: n > 0
	// Post: Crea una colección de salas con una capacidad inicial de n.
	public Salas(int capacidadMaxima) {
		if (capacidadMaxima < 0) throw new IllegalArgumentException("Te crees muy gracioso");
		
		this.salas = new HashMap<Sala, Sala>(capacidadMaxima);
		this.lock = new ReentrantReadWriteLock();
		this.capacidadMaxima = capacidadMaxima;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una lista con todas las salas de la colección de salas.
	public List<Sala> aLista() {
		this.lock.readLock().lock();
		
		try {
			return Collections.unmodifiableList(new ArrayList<>(this.salas.values()));
		} finally {
			this.lock.readLock().unlock(); 
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el número de salas en la colección
	public int longitud() {
		this.lock.readLock().lock();
		
		try {
			return this.salas.size();
		} finally {
			this.lock.readLock().unlock(); 
		}
	}	
	
	// Pre: sala != null, !lleno()
	// Post: Agrega la sala dada a la colección de salas.
	//       Si esta ya se encuentra entre las salas, no ocurre nada.
	public void agregarSala(Sala sala) {
		this.lock.writeLock().lock();
		try {
			this.salas.put(sala, sala);
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: sala != null, existeSala(sala)
	// Post: Elimina la sala dada de la colección de salas.
	//       Si no se encuentra entre las salas, no ocurre nada.
	public void eliminarSala(Sala sala) {
		this.lock.writeLock().lock();
		try {
			this.salas.remove(sala);
		} finally {
			this.lock.writeLock().unlock(); 
		}
	}
	
	// Pre: sala != null
	// Post: Devuelve si la sala dada está ya en la colección.
	public boolean existeSala(Sala sala) {
		this.lock.readLock().lock();
		
		try {
			return this.salas.containsKey(sala);
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: sala != null, existeSala(sala)
	// Post: devuelve si la sala está abierta
	public boolean salaAbierta(Sala sala) {
		this.lock.readLock().lock();
		
		try {
			return this.salas.get(sala).abierta();
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: sala != null, salaAbierta(sala), usuario != null
	// Post: el usuario se une a la sala
	public Sala unirseSala(Sala sala, Usuario invitado) {
		this.lock.writeLock().lock();
		
		try {
			this.salas.get(sala).unirse(invitado);
			return this.salas.get(sala);
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: sala != null, existeSala(sala)
	// Post: se devuelve la sala
	public Sala obtenerSala(Sala sala) {
		this.lock.readLock().lock();
		
		try {
			return this.salas.get(sala);
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: sala != null, existeSala(sala)
	// Post: se cancela la sala dada 
	public void cancelarSala(Sala sala) {
		this.lock.writeLock().lock();
		
		try {
			this.salas.get(sala).cancelar();
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		this.lock.readLock().lock();
		
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			baos.write(this.salas.size());
			
			for (Sala sala : this.salas.values()) {
				byte[] aux = sala.aBytes();
				baos.write(aux);
			}

			return baos.toByteArray();

		} catch (IOException e) {
			throw new RuntimeException("Error al serializar las salas", e);
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondicion
	// Post: Devuelve si está llena la colección de salas
	public boolean lleno() {
		this.lock.readLock().lock();
		
		try {
			return (this.salas.size() >= this.capacidadMaxima);
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: No hay precondiciones
	// Post: Devuelve un iterador que permite recorrer las salas.
	@Override
	public Iterator<Sala> iterator() {
		return this.salas.values().iterator();
	}
}
