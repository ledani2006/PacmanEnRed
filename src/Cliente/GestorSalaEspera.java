package Cliente;

import ProtocoloRed.ServicioConexionProtocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaActualizarSala;
import Respuestas.RespuestaOk;
import Sala.EstadoSala;
import Sala.Sala;

import java.io.IOException;

import Comandos.ComandoCancelarSala;
import Comandos.ComandoPreparado;
import Comandos.ComandoActualizarSala;

//Se aplican las pre y post condiciones de la interfaz que implementa.

public class GestorSalaEspera implements ServicioSalaEspera {
	private static final Resultado<Void> resultadoExito = new Resultado<Void>(true, null);
	private static final Resultado<Void> resultadoError = new Resultado<Void>(false, null);
	private static final Resultado<EstadoSala> resultadoErrorEstadoSala = new Resultado<EstadoSala>(false, null);
	private final ServicioConexionProtocolo servidor;

	// Pre: servidor != null. servidor.isAlive()
	// Post: Crea un GestorSalaEspera asociado al servidor dado.
	public GestorSalaEspera(ServicioConexionProtocolo servidor) {
		this.servidor = servidor;
	}

	@Override
	public Resultado<Void> cancelarSala(Sala sala) {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(new ComandoCancelarSala(sala));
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
	public Resultado<Void> prepararse() {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(new ComandoPreparado(this.servidor.usuarioLocal()));
				Respuesta respuesta = this.servidor.leerRespuesta();

				if (respuesta instanceof RespuestaOk) {
					return resultadoExito;
				}

			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		return resultadoError;
	}

	@Override
	public Resultado<EstadoSala> obtenerEstadoSala() {
		synchronized (this.servidor) {
			try {
				this.servidor.enviarComando(new ComandoActualizarSala());
				Respuesta respuesta = this.servidor.leerRespuesta();

				if (respuesta instanceof RespuestaActualizarSala) {
					RespuestaActualizarSala r = (RespuestaActualizarSala) respuesta;
					return new Resultado<EstadoSala>(true, r.obtenerDato());
				}

			} catch (IOException e) {
			}
		}

		return resultadoErrorEstadoSala;
	}
}
