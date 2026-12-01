package Cliente;

import java.util.Scanner;
import org.jline.utils.NonBlockingReader;
import Sala.EstadoSala;
import TerminalTool.TerminalHelper;

class EstadoAppSalaEspera extends EstadoApp {
	private final ServicioSalaEspera gestorSalaEspera;

	private NonBlockingReader teclado;
	private LectorTecladoEnSala lector;
	private EstadoSala ultimoEstadoSala;

	// Pre: ningún argumento puede ser nulo
	// Post: Se crea un estado app EstadoAppSalaEspera asociado a los argumentos dados.
	protected EstadoAppSalaEspera(AppPacman app, ServicioRenderizador renderizador, ServicioSalaEspera sse,
			NonBlockingReader teclado) {
		super(app, renderizador);
		this.gestorSalaEspera = sse;
		this.teclado = teclado;

		this.lector = null;
		this.ultimoEstadoSala = null;
	}
	
	// Pre: No hay predondición.
	// Post: ejecuta una iteración del estado actual de la aplicación y devuelve el siguiente estado a ejecutar.	
	@Override
	public EstadoApp ejecutar() {
		if (lector == null) {
			this.lector = new LectorTecladoEnSala(
					this.gestorSalaEspera, 
					this.teclado,
					this.app.obtenerSala());
			this.lector.start();
		}

		Resultado<EstadoSala> resultado = this.gestorSalaEspera.obtenerEstadoSala();

		if (resultado.huboExito()) {
			EstadoSala estadoSala = resultado.obtenerDato();

			if (estadoSala.cancelada()) {
				this.pararLector();
				this.ultimoEstadoSala = null;
				this.app.setSala(null);
				this.mostrarMensajeCancelado();
				return this.app.obtenerEstadoSinSala();
			}

			if (estadoSala.anfitrionPreparado() && estadoSala.invitadoPreparado()) {
				this.pararLector();
				this.ultimoEstadoSala = null;
				return this.app.obtenerEstadoEnPartida();
			}

			this.ultimoEstadoSala = estadoSala;
		}

		this.renderizador.limpiarPantalla();

		if (this.ultimoEstadoSala == null) {
			this.renderizador.mostrarMensaje(0, 0, "Todavía no se ha podido obtener el estado de la sala");
		} else {
			String estadoAnfitrion = "PRESENTE";
			String estadoInvitado = "NO PRESENTE";

			if (this.ultimoEstadoSala.anfitrionPreparado()) {
				estadoAnfitrion = "PREPARADO";
			}

			if (this.ultimoEstadoSala.invitadoPreparado()) {
				estadoInvitado = "PREPARADO";
			} else if (this.ultimoEstadoSala.hayInvitado()) {
				estadoInvitado = "PRESENTE";
			}

			if (this.app.usuarioEsAnfitrion()) {
				estadoAnfitrion = estadoAnfitrion + " (YO)";
			} else {
				estadoInvitado = estadoInvitado + " (YO)";
			}

			this.renderizador.mostrarMensaje(0, 0, "Anfitrión  :  " + estadoAnfitrion);
			this.renderizador.mostrarMensaje(2, 0, "Invitado  :  " + estadoInvitado);
		}

		// Mostrar controles.

		this.renderizador.mostrarMensaje(4, 0, "Cancelar partida : Presiona 'c'");
		this.renderizador.mostrarMensaje(6, 0, "Marcar preparado : Presiona 'p'");

		// Acoplado a TerminalHelper, que quería evitar, pero que mas da.
		try {
			TerminalHelper.esperar(100);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return this;
	}

	// Pre: Se debe haber parado el lector
	// Post: Muestra una pantalla intermedia que informa al usuario de la cancelación de la sala.
    private void mostrarMensajeCancelado() {
		// No cierro este Scanner por que no quiero cerrar el stream de entrada por defecto.
		Scanner tecladoSincrono = new Scanner(System.in);
		this.renderizador.limpiarPantalla();
		this.renderizador.mostrarMensaje(0, 0, "Se ha cancelado la sala.");
		this.renderizador.mostrarMensaje(1, 0, "Introduzca cualquier tecla continuar...");
		tecladoSincrono.nextLine();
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
}
