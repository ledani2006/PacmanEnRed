package Cliente;

import java.io.IOException;
import java.net.Socket;

import org.jline.utils.NonBlockingReader;

import ProtocoloRed.ConexionProtocolo;
import ProtocoloRed.ServicioConexionProtocolo;
import TerminalTool.TerminalHelper;

class Cliente {
	public static final String DOMINIO = "localhost";
	public static final int PUERTO = 3939;

	// Inicia la aplicación cliente del Pacman en red.
	public static void main(String[] args) {
		try (Socket s = new Socket("localhost", 3939) ){
			ServicioConexionProtocolo conexion = new ConexionProtocolo(s);
			
			ServicioMenuPrincipal smp = new GestorMenuPrincipal(conexion);
			ServicioSalaEspera sse = new GestorSalaEspera(conexion);
			ServicioPartida sp = new GestorPartida(conexion);

			ServicioRenderizador renderizador = new Renderizador();
			
			renderizador.iniciarRenderizador();
			TerminalHelper.iniciarTerminal();
			NonBlockingReader teclado = TerminalHelper.obtenerLector();
			
			AppPacman app = new AppPacman(smp, sse, sp, renderizador, teclado);
			app.iniciar();
			
			renderizador.cerrarRenderizador();
			smp.cerrar();
		} catch (IOException e) {
			e.printStackTrace();
		} 
	}

}
