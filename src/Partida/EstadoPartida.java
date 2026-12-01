package Partida;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import Cliente.Log;
import Generico.Codificable;
import ProtocoloRed.Protocolo;

public class EstadoPartida implements Codificable {
	private final Collection<ElementoAvanzable> elementosAvanzables;
	private boolean finalizada;
	private final ReadWriteLock lock;
	
	// Pre: c != null
	// Post: Crea un objeto EstadoPartida con los datos dados como argumento
	public EstadoPartida(
			boolean finalizada,
			Collection <ElementoAvanzable> c) {
		this.finalizada = finalizada;
		this.elementosAvanzables = c;
		this.lock = new ReentrantReadWriteLock();
	}
	
	// Pre: No hay precondición
	// Post: finaliza la partida
	public void finalizar() {
		this.lock.writeLock().lock();
		
		try {
			this.finalizada = true;
		} finally {
			this.lock.writeLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve los elementos avanzables del estado
	public Collection <ElementoAvanzable> obtenerElementos() {
		return this.elementosAvanzables;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve si la partida está finalizada o no
	public boolean finalizada() {
		this.lock.readLock().lock();
		
		try { 
			return this.finalizada;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Coge el lock de escritura sobre el estado de partida
	//       Es bloqueante
	public void abrirEscritura() {
		this.lock.writeLock().lock();
	}
	
	// Pre: Debe poseer el lock de escritura del estado de partida
	// Post: Libera el lock de escritura del estado de partida
	public void cerrarEscritura() {
		this.lock.writeLock().unlock();
	}
	
	// Pre: No hay precondiciones
	// Post: Coge el lock de lectura sobre el estado de partida
	//       Es bloqueante
	public void abrirLectura() {
		this.lock.readLock().lock();
	}
	
	// Pre: Debe poseer el lock de lectura del estado de partida
	// Post: Libera el lock de lectura del estado de partida
	public void cerrarLectura() {
		this.lock.readLock().unlock();
	}

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		this.lock.readLock().lock();
		
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {			
			baos.write(this.finalizada ? Protocolo.VALOR_PARTIDA_FINALIZADA : Protocolo.VALOR_PARTIDA_ACTIVA);
			baos.write(this.elementosAvanzables.size());
			
			for (ElementoAvanzable ea : this.elementosAvanzables) {
				baos.write(ea.aBytes());
			}
			
			return baos.toByteArray();
		} catch (IOException e) {
			throw new RuntimeException("Error en la serializacion de EstadoPartida");
		} finally {
			this.lock.readLock().unlock();
		}
	}
}
