package Cliente;

import ProtocoloRed.ServicioConexionProtocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaObtenerSalas;
import Respuestas.RespuestaOk;
import Sala.Sala;
import Sala.Salas;

import java.io.IOException;

import Comandos.ComandoCrearSala;
import Comandos.ComandoUnirseSala;
import Comandos.ComandoObtenerSalas;

// Se aplican las pre y post condiciones de la interfaz que implementa.

public class GestorMenuPrincipal implements ServicioMenuPrincipal {
	private static final Resultado<Void> resultadoExito = new Resultado<Void>(true, null);
	private static final Resultado<Void> resultadoError = new Resultado<Void>(false, null);
	private static final Resultado<Salas> resultadoErrorSalas = new Resultado<Salas>(false, null);
	private final ServicioConexionProtocolo servidor;
	
	// Pre: servidor != null. servidor.isAlive()
	// Post: Crea un GestorMenuPrincipal asociado al servidor dado.
	public GestorMenuPrincipal(ServicioConexionProtocolo servidor) {
		this.servidor = servidor;
	}
	
	@Override
	public Resultado<Void> crearSala() {
		try {
			this.servidor.enviarComando(new ComandoCrearSala());
			Respuesta respuesta = this.servidor.leerRespuesta();
			
			if (respuesta instanceof RespuestaOk) {
				return resultadoExito;
			}
			
		} catch (IOException e) {}
		
		return resultadoError;
	}

	@Override
	public Resultado<Void> unirseASala(Sala sala) {
		try {
			this.servidor.enviarComando(new ComandoUnirseSala(sala, this.servidor.usuarioLocal()));
			Respuesta respuesta = this.servidor.leerRespuesta();
			
			if (respuesta instanceof RespuestaOk) {
				return resultadoExito;
			}
			
		} catch (IOException e) {}
		
		return resultadoError;
	}

	@Override
	public Resultado<Salas> obtenerSalas() {
		try {
			this.servidor.enviarComando(new ComandoObtenerSalas());
			Respuesta respuesta = this.servidor.leerRespuesta();
			
			if (respuesta instanceof RespuestaObtenerSalas) {
				RespuestaObtenerSalas r = (RespuestaObtenerSalas) respuesta;
				return new Resultado<Salas>(true, r.obtenerDato());
			}
			
		} catch (IOException e) {}
		
		return resultadoErrorSalas;
	}

	@Override
	public void cerrar() {
		try {
			this.servidor.cerrarConexion();
		} catch (IOException ignorado) {}
	}

	@Override
	public Sala salaAnfitrion() {
		return new Sala(this.servidor.usuarioLocal());
	}

}
