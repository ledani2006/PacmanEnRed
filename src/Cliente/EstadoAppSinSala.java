package Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
import Sala.Sala;
import Sala.Salas;

class EstadoAppSinSala extends EstadoApp {
	private static final String tituloMenuPrincipal = "Escoga una opción de las siguientes : ";
	private static final List<String> opciones = Collections.unmodifiableList(Arrays.asList(
		    "Crear una sala.",
			"Unirte a una sala.",
			"Cerrar la aplicación."
	));
    private final ServicioMenuPrincipal gestorMenuPrincipal;
	
    private Scanner teclado;
	
    // Pre: ningún argumento puede ser nulo
	// Post: Se crea un estado app EstadoAppSinSala asociado a los argumentos dados.
	public EstadoAppSinSala(
			AppPacman app,
			ServicioRenderizador renderizador,
			ServicioMenuPrincipal smp) {
		super(app, renderizador);
		this.gestorMenuPrincipal = smp;
		this.teclado = new Scanner(System.in);
	}

	// Pre: No hay predondición.
	// Post: ejecuta una iteración del estado actual de la aplicación y devuelve el siguiente estado a ejecutar.	
	@Override
	public EstadoApp ejecutar() {
		String leido;
		Integer opcionEscogida;
		
		this.renderizador.limpiarPantalla();
		this.renderizador.mostrarMensaje(0, 0, "Bienvenido a Pacman en Red");	
		this.renderizador.mostrarMenu(1, 1, tituloMenuPrincipal, opciones);
		
		leido = teclado.nextLine();
		opcionEscogida = this.parsearEntero(leido);
		
		if (opcionEscogida == null || opcionEscogida <= 0 || opcionEscogida > 3) {
			this.mostrarError("Escoja una opción válida.");
			return this;
		}
		
		if (opcionEscogida == 1) {
			Resultado<Void> resultado = this.gestorMenuPrincipal.crearSala();
			
			if (resultado.huboExito()) {
				this.app.setSala(this.gestorMenuPrincipal.salaAnfitrion());
				this.app.setUsuarioEsAnfitrion(true);
				return this.app.obtenerEstadoEnSala();
			}
			
			this.mostrarError("No se pudo crear la sala.");
			
			return this;
		}
		
		if (opcionEscogida == 2) {
			Resultado<Salas> resultadoConsulta = this.gestorMenuPrincipal.obtenerSalas();
			List<Sala> listaSalas;
			
			if (resultadoConsulta.huboExito()) {
				listaSalas = resultadoConsulta.obtenerDato().aLista();
				
				if (listaSalas.isEmpty()) {
					this.mostrarError("No hay salas disponibles en este momento, intentelo de nuevo más tarde o crea una.");
					return this;
				} 
				
				this.renderizador.limpiarPantalla();
				this.renderizador.mostrarMenu(0, 0, "Escoja una sala de entre las disponibles : ", parsearSalas(listaSalas));
			} else {
				this.mostrarError("No se pudieron consultar las salas disponibles.");
				return this;
			}
			
	
			Integer indiceSala = parsearEntero(this.teclado.nextLine());
			
			if (indiceSala == null || indiceSala <= 0 || indiceSala > listaSalas.size()) {
				this.mostrarError("Escoja exclusivamente entre las salas disponibles. ");
				return this;
			}
			
			Sala salaEscogida = listaSalas.get(indiceSala - 1);
			Resultado<Void> resultadoUnion = this.gestorMenuPrincipal.unirseASala(salaEscogida);
			
			if (resultadoUnion.huboExito()) {
				this.app.setSala(salaEscogida);
				this.app.setUsuarioEsAnfitrion(false);
				return this.app.obtenerEstadoEnSala();
			}
			
			this.mostrarError("No se pudo unir a la sala.");
			
			return this;
		}	
		
		return null;
	}

	// Pre: No hay precondiciones
	// Post: si se puede parsear s a un entero, lo hace y lo devuelve, sino devuelve nulo.
	private Integer parsearEntero(String s) {
		if (s == null) return null;
		
		try {
			return Integer.parseInt(s.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}
	
	// Pre: salas != null
	// Post: devuelve una lista con descripciones de la salas dadas como argumento.
	private List<String> parsearSalas(List<Sala> salas) {
		List<String> listaSalas = new ArrayList<>();
		String descSala;
		
		for (Sala sala : salas) {
			descSala = "[dir=" + sala.obtenerDireccion() +"] ; [puerto=" + sala.obtenerPuerto() + "]";
			listaSalas.add(descSala);
		}
		
		return listaSalas;
	}
	
	// Pre: mensaje != null
	// Post: muestra un error en la pantalla para informar al usuario.
	private void mostrarError(String mensaje) {
		this.renderizador.limpiarPantalla();
		this.renderizador.mostrarMensaje(0, 0, mensaje);
		this.renderizador.mostrarMensaje(1, 0, "Introduzca cualquier tecla para continuar ...");
		this.teclado.nextLine();
	}
}
