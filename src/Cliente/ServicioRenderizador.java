package Cliente;

import java.io.IOException;
import java.util.Collection;

import Partida.EstadoPartida;
import Partida.Mapa;

public interface ServicioRenderizador {
	// Pre: No hay precondición
	// Post: Inicia el renderizador 
	public abstract void iniciarRenderizador() throws IOException;
	
	// Pre: se debe haber iniciado el renderizador. mapa != null, offsetFila >= 0, offsetCol >= 0
	// Post: dibuja el mapa en pantalla con los offsets indicados.
	public abstract void dibujarMapa(Mapa mapa, int offsetFila, int offsetCol);
	
	// Pre: se debe haber iniciado el renderizador. partida != null, offsetFila >= 0, offsetCol >= 0
	// Post: dibuja el estado partida en pantalla con los offsets indicados.
	public abstract void dibujarPartida(EstadoPartida partida, int offsetFila, int offsetCol);
	
	// Pre: se debe haber iniciado el renderizador.
	//      fila >= 0, col >= 0, titulo != null, opciones != null
	// Post: muestra un pantalla un menú con el título dado y las opciones dadas enumeradas en la posición dada.
	public abstract void mostrarMenu(int fila, int col, String titulo, Collection<String> opciones);
	
	// Pre: se debe haber iniciado el renderizador.
	//      fila >= 0, col >= 0, mensaje != null
	// Post: muestra un pantalla un mensaje en la posición dada.
	public abstract void mostrarMensaje(int fila, int col, String mensaje);
	
	// Pre: se debe haber iniciado el renderizador.
	// Post: deja en blanco la pantalla.
	public abstract void limpiarPantalla();
	
	// Pre: se debe haber iniciado el renderizador.
	// Post: cierra el renderizador, este pasa a dejar de estar iniciado.
	public abstract void cerrarRenderizador();
}
