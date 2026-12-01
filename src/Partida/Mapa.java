package Partida;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import Generico.Codificable;
import ProtocoloRed.Protocolo;

public class Mapa implements Codificable {
	private final int numFilas;
	private final int numColumnas;
	private byte[] mapa;
	private int contadorPuntos;
	private ReadWriteLock lock;

	// Pre: numFilas > 0, numColumnas > 0, mapa != null, numFilas * numColumnas ==
	// mapa.length, mapa debe estar regido por el protocolo especificado
	// Post-condición: Crea un objeto mapa de dimensiones dadas con los elementos
	// dados.
	public Mapa(int numFilas, int numColumnas, byte[] mapa) {
		this.mapa = mapa;
		this.numFilas = numFilas;
		this.numColumnas = numColumnas;

		this.lock = new ReentrantReadWriteLock();
		
		for (int i = 0; i < mapa.length; i++) {
			if (this.mapa[i] == Protocolo.VALOR_PUNTO) {
				contadorPuntos++;
			}
		}
	}

	// Pre: existePosicion(pos)
	// Post: Devuelve si en la posición dada hay una pared o no.
	public boolean hayPared(Posicion pos) {
		this.lock.readLock().lock(); // Añadido por seguridad de visibilidad en el JMM
		try {
			return this.mapa[pos.fila * this.numColumnas + pos.columna] == Protocolo.VALOR_PARED;
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: existePosicion(pos)
	// Post: Devuelve si en la posición dada hay un punto o no.
	public boolean hayPunto(Posicion pos) {
		this.lock.readLock().lock();

		try {
			return this.mapa[pos.fila * this.numColumnas + pos.columna] == Protocolo.VALOR_PUNTO;
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: existePosicion(pos)
	// Post: Devuelve si en la posición dada hay vacío o no.
	public boolean hayVacio(Posicion pos) {
		this.lock.readLock().lock();

		try {
			return this.mapa[pos.fila * this.numColumnas + pos.columna] == Protocolo.VALOR_VACIO;
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: hayPunto(pos)
	// Post: elimina el punto de la posicion dada
	public void eliminarPunto(Posicion pos) {
		this.lock.writeLock().lock();

		try {
			this.mapa[pos.fila * this.numColumnas + pos.columna] = Protocolo.VALOR_VACIO;
			this.contadorPuntos--;
		} finally {
			this.lock.writeLock().unlock();
		}
	}

	// Pre: existePosicion(pos)
	// Post: Devuele si hay una bifurcación en la posición dada
	public boolean hayBifurcacion(Posicion pos) {
		this.lock.readLock().lock();

		try {
			int numAdyacentesVacios = 0;
			int fila = pos.fila;
			int columna = pos.columna;

			if (existePosicion(fila + 1, columna) && hayVacio(fila + 1, columna))
				numAdyacentesVacios++;
			if (existePosicion(fila - 1, columna) && hayVacio(fila - 1, columna))
				numAdyacentesVacios++;
			if (existePosicion(fila, columna + 1) && hayVacio(fila, columna + 1))
				numAdyacentesVacios++;
			if (existePosicion(fila, columna - 1) && hayVacio(fila, columna - 1))
				numAdyacentesVacios++;

			return numAdyacentesVacios > 2;
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: no hay precondiciones
	// Post: devuelve si la posición es una posición existente en el mapa.
	public boolean existePosicion(Posicion pos) {
		// Las dimensiones NUNCA cambian por lo que no hace falta sincronizar
		return (0 <= pos.fila) && (pos.fila < this.numFilas) && 
				(0 <= pos.columna) && (pos.columna < this.numColumnas);
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve si quedan puntos en el mapa.
	public boolean quedanPuntos() {
		this.lock.readLock().lock();

		try {
			return this.contadorPuntos > 0;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el número de filas del mapa.
	public int numeroFilas() {
		this.lock.readLock().lock();

		try {
			return this.numFilas;
		} finally {
			this.lock.readLock().unlock();
		}
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve el número de columnas del mapa.
	public int numeroColumnas() {
		this.lock.readLock().lock();

		try {
			return this.numColumnas;
		} finally {
			this.lock.readLock().unlock();
		}
	}

	// Pre: no hay precondiciones
	// Post: devuelve si la posicón indicada por la fila y la columna es una
	// posición existente en el mapa.
	private boolean existePosicion(int fila, int columna) {
		return (0 <= fila) && (fila < this.numFilas) && (0 <= columna) && (columna < this.numColumnas);
	}

	private boolean hayVacio(int fila, int columna) {
		return this.mapa[fila * this.numColumnas + columna] == Protocolo.VALOR_VACIO;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		this.lock.readLock().lock();

		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()){
			baos.write(this.numFilas);
			baos.write(this.numColumnas);
			baos.write(mapa);
			
			return baos.toByteArray();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			this.lock.readLock().unlock();
		}
		return null;
	}
}
