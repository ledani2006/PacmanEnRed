package Cliente;

import java.util.Scanner;

import org.jline.utils.NonBlockingReader;

import Partida.EstadoPartida;
import Partida.Mapa;
import TerminalTool.TerminalHelper;

class EstadoAppEnPartida extends EstadoApp {
	private final ServicioPartida gestorPartida;
	private final NonBlockingReader teclado;

	private LectorEnPartida lector;
	private EstadoPartida ultimoEstadoPartida;
	private Mapa ultimoEstadoMapa;

	// Pre: app != null, renderizador != null, se != null, teclado != null
	// Post: crea un estado EstadoAppEnPartida asociado a los argumentos dados.
	protected EstadoAppEnPartida(AppPacman app, ServicioRenderizador renderizador, ServicioPartida se,
			NonBlockingReader teclado) {
		super(app, renderizador);
		this.gestorPartida = se;
		this.teclado = teclado;
		this.lector = null;
		this.ultimoEstadoPartida = null;
		this.ultimoEstadoMapa = null;
	}
	
	// Pre: No hay predondición.
	// Post: ejecuta una iteración del estado actual de la aplicación y devuelve el siguiente estado a ejecutar.	
	@Override
	public EstadoApp ejecutar() {
		if (this.lector == null) {
			this.lector = new LectorEnPartida(this.gestorPartida, this.teclado);
			this.lector.start();
		}

		this.renderizador.limpiarPantalla();
		Resultado<EstadoPartida> resultadoPartida = this.gestorPartida.obtenerEstadoPartida();
		Resultado<Mapa> resultadoMapa = this.gestorPartida.obtenerMapa();

		if (resultadoPartida.huboExito()) {
			EstadoPartida estadoPartida = resultadoPartida.obtenerDato();
			this.ultimoEstadoPartida = estadoPartida;
						
			if (estadoPartida.finalizada()) {
				this.pararLector();
				this.app.setSala(null);
				this.ultimoEstadoPartida = null;
				this.ultimoEstadoMapa = null;
				this.mostrarFinPartida();
				return this.app.obtenerEstadoSinSala();
			}
		}
		
		if (resultadoMapa.huboExito()) {
			this.ultimoEstadoMapa = resultadoMapa.obtenerDato();
		}

		if (this.ultimoEstadoPartida == null) {
			this.renderizador.mostrarMensaje(0, 0, "Todavía no se ha podido obtener el estado de la partida");
		} 
		
		if (this.ultimoEstadoMapa == null) {
			this.renderizador.mostrarMensaje(1, 0, "Todavía no se ha podido obtener el estado del mapa");
		}
		
		if (this.ultimoEstadoMapa != null && this.ultimoEstadoMapa != null) {
			this.renderizador.dibujarMapa(ultimoEstadoMapa, 2, 0);
			this.renderizador.dibujarPartida(ultimoEstadoPartida, 0, 0);
			
			int alturaMapa = this.ultimoEstadoMapa.numeroFilas();
			
			// Dibujo los controles
			this.renderizador.mostrarMensaje(alturaMapa + 2, 0, "Controles =>   <- a  |    ^ w     |    v s    |   -> d  ");
			this.renderizador.mostrarMensaje(alturaMapa + 3, 0, "Controles => izq = a | arriba = w | abajo = s | dcha = d");
		}
		
		try {
			TerminalHelper.esperar(100);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return this;
	}

	// Pre: Se debe haber iniciado al lector anteriormente.
	// Post: Para la ejecución del hilo que procesa el input de teclado.
	private void pararLector() {
		try {
			this.lector.interrupt();
			this.lector.join();
			this.lector = null;
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	// Pre: Se debe haber parado el lector
	// Post: Muestra una pantalla intermedia que informa al usuario del fin de la partida.
	private void mostrarFinPartida() {
		// No cierro este Scanner por que no quiero cerrar el stream de entrada por
		// defecto.
		Scanner tecladoSincrono = new Scanner(System.in);
		this.renderizador.limpiarPantalla();
		this.renderizador.mostrarMensaje(0, 0, "Ha terminado la partida.");
		this.renderizador.mostrarMensaje(1, 0, "Introduzca cualquier tecla continuar...");
		tecladoSincrono.nextLine();
	}
}
