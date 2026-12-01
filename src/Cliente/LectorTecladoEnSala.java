package Cliente;

import java.io.IOException;

import org.jline.utils.NonBlockingReader;

import Sala.Sala;
import TerminalTool.TerminalHelper;

public class LectorTecladoEnSala extends Thread {
	private ServicioSalaEspera gestorSalaEspera;
	private NonBlockingReader teclado;
	private Sala sala;

	// Pre: gestorPartida != null, sala != null, teclado != null.
	//      teclado no debe estar cerrado. el usuario debe encontrarse en la sala dada.
	// Post: se crea un LectorTecladoEnSala asociado a los datos dados.
	public LectorTecladoEnSala(
			ServicioSalaEspera gestorSalaEspera,
			NonBlockingReader teclado, 
			Sala sala) {
		super();
		this.gestorSalaEspera = gestorSalaEspera;
		this.teclado = teclado;
		this.sala = sala;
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

				if (tecla == 'c') {
					this.gestorSalaEspera.cancelarSala(this.sala);
				} else if (tecla == 'p') {
					this.gestorSalaEspera.prepararse();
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
