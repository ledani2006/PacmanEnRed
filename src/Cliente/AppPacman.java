package Cliente;

import org.jline.utils.NonBlockingReader;

import Sala.Sala;

class AppPacman {
	private final ServicioMenuPrincipal smp;
	private final ServicioSalaEspera sse;
	private final ServicioPartida sp;
	private final ServicioRenderizador renderizador;
	private NonBlockingReader teclado;
	
	private final EstadoAppSinSala estadoSinSala;
	private final EstadoAppSalaEspera estadoEnSala;
	private final EstadoAppEnPartida estadoEnPartida;
	
	private Sala salaActual;
	private boolean anfitrion;
	
	// Pre: Ningún argumento puede ser nulo
	// Post: Crea un objeto AppPacman
	public AppPacman(
			ServicioMenuPrincipal smp, 
			ServicioSalaEspera sse, 
			ServicioPartida sp,
			ServicioRenderizador renderizador, 
			NonBlockingReader teclado) {
		super();
		this.smp = smp;
		this.sse = sse;
		this.sp = sp;
		this.renderizador = renderizador;
		this.teclado = teclado;
		
		this.estadoSinSala = new EstadoAppSinSala(this, renderizador, smp);
		this.estadoEnSala = new EstadoAppSalaEspera(this, renderizador, sse, teclado);
		this.estadoEnPartida = new EstadoAppEnPartida(this, renderizador, sp, teclado);
	}

	// Pre: No hay precondición
	// Post: Inicia la aplicación cliente del pacman
	public void iniciar() {
		EstadoApp actual = this.estadoSinSala;
		
		while (actual != null) {
			actual = actual.ejecutar();
		}
	}
	
	// Pre: El usuario debe encontrarse en una sala o partida.
	// Post: devuelve si el usuario que ha creado la app es anfitrión de la sala actual.
	boolean usuarioEsAnfitrion() {
		return this.anfitrion;
	}
	
	// Pre: El usuario debe encontrarse en una sala o partida.
	// Post: Permite establecer si el usuario que ha creado la app es anfitrión o no de la sala actual.
	void setUsuarioEsAnfitrion(boolean b) {
		this.anfitrion = b;
	}
	
	// Pre: el usuario debe encontrarse en una sala o partida.
	// Post: devuelve la sala actual en la que se encuentra el usuario.
	Sala obtenerSala() {
		return this.salaActual;
	}
	
	// Pre: el usuario debe encontrarse en una sala o partida.
	// Post: establece la sala actual del usuario.
	void setSala(Sala sala) {
		this.salaActual = sala;
	}
	
	// Pre: No hay precondición
	// Post: devuelve el estado sin sala de la app
	EstadoAppSinSala obtenerEstadoSinSala() {
		return estadoSinSala;
	}

	// Pre: No hay precondición
	// Post: devuelve el estado en sala de la app
	EstadoAppSalaEspera obtenerEstadoEnSala() {
		return estadoEnSala;
	}

	// Pre: No hay precondición
	// Post: devuelve el estado en partida de la app
	EstadoAppEnPartida obtenerEstadoEnPartida() {
		return estadoEnPartida;
	}
}
