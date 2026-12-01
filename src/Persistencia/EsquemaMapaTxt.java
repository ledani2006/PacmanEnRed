package Persistencia;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Partida.Posicion;
import ProtocoloRed.Protocolo;

// No usar

final class EsquemaMapaTxt implements ServicioEsquemaMapa {
	private static final List<Posicion> posicionesInicialesFantasmas = new ArrayList<Posicion>();
	private static final List<Posicion> posicionesInicialesJugadores = new ArrayList<Posicion>();
	private static final int numFantasmasMax = 4;
	private static final int numJugadoresMax = 2;
	private static final int numFilas = 18;
	private static final int numColumnas = 41;
	private static byte[] mapa = null;
	private static final File ficheroConMapa = new File("src/Auxiliar/mapaPacman");
	
	public static void main(String[] args) {
		EsquemaMapaTxt a = new EsquemaMapaTxt();
		
		for (Posicion p : posicionesInicialesJugadores) {
			System.out.println("x="+p.fila + " y="+ p.columna);
		}
		
		for (Posicion p : posicionesInicialesFantasmas) {
			System.out.println("x="+p.fila + " y="+ p.columna);
		}
	}
	
	public EsquemaMapaTxt() {
		if (this.mapa == null) {
			this.mapa = this.parsearMapa();
		}
	}
	
	private byte[] parsearMapa() {
		try (DataInputStream fichero = new DataInputStream(new FileInputStream(ficheroConMapa))){
			mapa = new byte[numFilas * numColumnas];
			char[] mapaCaracteres = new char[numFilas * numColumnas];
			
			int i = 0;
			String linea;
			while ((linea = fichero.readLine()) != null) {
				System.out.println(linea);
				System.arraycopy(linea.toCharArray(), 0, mapaCaracteres, i, numColumnas);
				i = i + numColumnas;
			}
			
			i = 0;
			while (i < numFilas * numColumnas) {
				if (mapaCaracteres[i] == '#') {
					mapa[i] = Protocolo.VALOR_PARED;
				} else if (mapaCaracteres[i] == '.') {
					mapa[i] = Protocolo.VALOR_PUNTO;
				} else {
					mapa[i] = Protocolo.VALOR_VACIO;

					if (mapaCaracteres[i] == 'p') {
						posicionesInicialesJugadores.add(new Posicion(i / numColumnas, i % numColumnas));
					} else if (mapaCaracteres[i] == 'f') {
						posicionesInicialesFantasmas.add(new Posicion(i / numColumnas, i % numColumnas));
					}
				}
				i++;
			}
			
			return mapa;
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public int numFilas() {
		return numFilas;
	}

	@Override
	public int numColumnas() {
		return numColumnas;
	}

	@Override
	public int numFantasmasPermitidos() {
		return numFantasmasMax;
	}

	@Override
	public int numJugadoresPermitidos() {
		return numJugadoresMax;
	}

	@Override
	public List<Posicion> posicionesInicialesFantasmas() {
		return posicionesInicialesFantasmas;
	}

	@Override
	public List<Posicion> posicionesInicialesJugadores() {
		return posicionesInicialesJugadores;
	}

	@Override
	public byte[] obtenerMapaBytes() {
		return null;
	}
}
