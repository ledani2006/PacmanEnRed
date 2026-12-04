package Cliente;

import java.io.IOException;

import Comandos.ComandoMoverJugador;
import Comandos.ComandoObtenerMapa;
import Comandos.ComandoObtenerEstadoPartida;
import Partida.Direccion;
import Partida.EstadoPartida;
import Partida.Jugador;
import Partida.Mapa;
import Partida.Movimiento;
import ProtocoloRed.ServicioConexionProtocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaObtenerEstadoPartida;
import Respuestas.RespuestaObtenerMapa;
import Respuestas.RespuestaOk;

//Se aplican las pre y post condiciones de la interfaz que implementa.

public class GestorPartida implements ServicioPartida {
	private static final Resultado<Void> resultadoExito = new Resultado<Void>(true, null);
	private static final Resultado<Void> resultadoError = new Resultado<Void>(false, null);
	private static final Resultado<Mapa> resultadoErrorMapa = new Resultado<Mapa>(false, null);
	private static final Resultado<EstadoPartida> resultadoErrorEstadoPartida = new Resultado<EstadoPartida>(false,
			null);

	private static final ComandoObtenerMapa comandoObtenerMapa = new ComandoObtenerMapa();
	private static final ComandoObtenerEstadoPartida comandoObtenerEstadoPartida = new ComandoObtenerEstadoPartida();

	private final Jugador jugadorLocal;
	private final ServicioConexionProtocolo servidor;

	// Pre: servidor != null. servidor.isAlive()
	// Post: Crea un GestorPartida asociado al servidor dado.
	public GestorPartida(ServicioConexionProtocolo servidor) {
		this.servidor = servidor;
		this.jugadorLocal = new Jugador(servidor.usuarioLocal());
	}

	@Override
	public Resultado<Void> moverJugador(Direccion dir) {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(new ComandoMoverJugador(new Movimiento(this.jugadorLocal, dir)));
				Respuesta respuesta = this.servidor.leerRespuesta();

				if (respuesta instanceof RespuestaOk) {
					return resultadoExito;
				}

			} catch (IOException e) {
			}
		}

		return resultadoError;
	}

	@Override
	public Resultado<Mapa> obtenerMapa() {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(comandoObtenerMapa);
				Respuesta respuesta = this.servidor.leerRespuesta();

				if (respuesta instanceof RespuestaObtenerMapa) {
					RespuestaObtenerMapa r = (RespuestaObtenerMapa) respuesta;
					return new Resultado<Mapa>(true, r.obtenerDato());
				}

			} catch (IOException e) {
			}
		}

		return resultadoErrorMapa;
	}

	@Override
	public Resultado<EstadoPartida> obtenerEstadoPartida() {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(comandoObtenerEstadoPartida);
				Respuesta respuesta = this.servidor.leerRespuesta();

				if (respuesta instanceof RespuestaObtenerEstadoPartida) {
					RespuestaObtenerEstadoPartida r = (RespuestaObtenerEstadoPartida) respuesta;
					return new Resultado<EstadoPartida>(true, r.obtenerDato());
				}

			} catch (IOException e) {
			}
		}

		return resultadoErrorEstadoPartida;
	}
}
