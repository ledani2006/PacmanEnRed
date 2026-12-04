package Cliente;

import java.io.IOException;
import java.util.Collection;

import Partida.ElementoAvanzable;
import Partida.EstadoPartida;
import Partida.Fantasma;
import Partida.Jugador;
import Partida.Mapa;
import Partida.Posicion;
import TerminalTool.TerminalHelper;

// Se aplican las pre y post condiciones de la interfaz que implementa.

public class Renderizador implements ServicioRenderizador {
	private static final char caracterPared = '#';
	private static final char caracterFantasma = 'F';
	private static final char caracterPunto = '.';
	private static final char caracterVacio = ' ';
	private static final char caracterAnfitrion = 'A';
	private static final char caracterInvitado = 'I';
	
	private static final int ROJO = 91;
	private static final int VERDE = 92;
	private static final int CYAN = 96;
	private static final int BLANCO = 97;

	private int numFilasTerminal = -1;
	private int numColsTerminal = -1;

	@Override
	public void iniciarRenderizador() throws IOException {
		try {
			TerminalHelper.iniciarTerminal();
			this.numFilasTerminal = TerminalHelper.altura();
			this.numColsTerminal = TerminalHelper.anchura();
			TerminalHelper.ocultarCursor();
		} catch (IOException e) {
			this.mostrarError("ERROR ::: NO SE PUDO INICIAR EL RENDERIZADOR ::: ERROR ");
			throw e;
		}
	}

	@Override
	public void mostrarMensaje(int fila, int col, String mensaje) {
		if (mensaje == null) {
			return;
		}
		TerminalHelper.mostrar(mensaje, fila, col);
	}

	@Override
	public void mostrarMenu(int fila, int col, String titulo, Collection<String> opciones) {
		int filaActual = fila;

		if (titulo != null) {
			TerminalHelper.mostrar(titulo, filaActual, col);
			filaActual++;
		}

		if (opciones != null) {
			int indice = 1;
			for (String s : opciones) {
				TerminalHelper.mostrar(indice + ". " + s, filaActual, col);
				filaActual++;
				indice++;
			}
		}
	}

	@Override
	public void dibujarMapa(Mapa mapa, int offsetFila, int offsetCol) {
		int numColsMapa = mapa.numeroColumnas();
		int numFilasMapa = mapa.numeroFilas();

		// Escribo el mapa entero en un intento de reducir el parpadeo
		// Probando, ayuda pero no mucho.
		StringBuilder strbd = new StringBuilder();

		Posicion aux = new Posicion(0, 0);
		for (int i = 0; i < numFilasMapa; i++) {
			aux.fila = i;
			for (int j = 0; j < numColsMapa; j++) {
				aux.columna = j;

				if (mapa.hayPared(aux)) {
					strbd.append(caracterPared);
				} else if (mapa.hayPunto(aux)) {
					strbd.append(caracterPunto);
				} else {
					strbd.append(caracterVacio);
				}
			}
			strbd.append('\n');
		}
		
		TerminalHelper.mostrar(strbd.toString(), offsetFila, offsetCol);
	}

	@Override
	public void dibujarPartida(EstadoPartida partida, int offsetFila, int offsetCol) {
		Collection<ElementoAvanzable> elementos = partida.obtenerElementos();
		int color = BLANCO;
		
		for (ElementoAvanzable e : elementos) {
			char caracter;
			if (e instanceof Fantasma) {
				caracter = caracterFantasma;
				color = CYAN;
			} else if (e instanceof Jugador) {
				Jugador j = (Jugador) e;
				if (j.esAnfitrion()) {
					caracter = j.vivo() ? caracterAnfitrion : caracterVacio;
					this.mostrarMensaje(offsetFila, offsetCol, "Anfitrión -- Vidas : " + j.vidas() + " Puntuación : " + j.puntuacion());
					color = ROJO;
				} else {
					caracter = j.vivo() ? caracterInvitado  : caracterVacio;
					this.mostrarMensaje(offsetFila + 1, offsetCol, "Invitado -- Vidas : " + j.vidas() + " Puntuación : " + j.puntuacion());
					color = VERDE;
				}
			} else {
				continue;
			}

			int filaDestino = e.obtenerFila() + offsetFila;
			int colDestino = e.obtenerColumna() + offsetCol;
			TerminalHelper.mostrar(caracter, filaDestino + 2, colDestino, color);
		}
	}

	@Override
	public void cerrarRenderizador() {
		TerminalHelper.cerrarTerminal();
	}

	@Override
	public void limpiarPantalla() {
		TerminalTool.TerminalHelper.limpiarPantalla();
	}

	private void mostrarError(String error) {
		if (this.numFilasTerminal > 0 && this.numColsTerminal > 0) {
			TerminalHelper.mostrar(error, this.numFilasTerminal - 1, 0);
		} else {
			System.err.println(error);
		}
	}
}
