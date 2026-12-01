package Cliente;

import java.io.IOException;

import org.jline.utils.NonBlockingReader;

import Partida.Direccion;
import TerminalTool.TerminalHelper;

public class LectorEnPartida extends Thread {
	
	private ServicioPartida gestorPartida;
	private NonBlockingReader teclado;

	// Pre: gestorPartida != null, teclado != null.
	//      teclado no debe estar cerrado
	// Post: se crea un LectorEnPartida asociado a los datos dados.
	public LectorEnPartida(
			ServicioPartida gestorPartida,
			NonBlockingReader teclado) {
		super();
		this.gestorPartida = gestorPartida;
		this.teclado = teclado;
	}

	// Lee el input de teclado y realiza las acciones adecuadas
	// según la tecla que lee en cada momento.
	@Override
	public void run() {
		try {
			TerminalHelper.iniciarModoCrudo();
			char tecla = 0;
			while (!this.isInterrupted()) {
				tecla = (char) this.teclado.read();

				if (tecla == 'a') {
					this.gestorPartida.moverJugador(Direccion.IZQUIERDA);
				} else if (tecla == 'd') {
					this.gestorPartida.moverJugador(Direccion.DERECHA);
				} else if (tecla == 's') {
					this.gestorPartida.moverJugador(Direccion.ABAJO);
				} else if (tecla == 'w') {
					this.gestorPartida.moverJugador(Direccion.ARRIBA);
				}
				
				if (tecla != 0) tecla = 0;

				try {
					TerminalHelper.esperar(30);
				} catch (InterruptedException e) {
					this.interrupt();
					break;
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			TerminalHelper.restaurarEstado();
		}
	}
}
