package Comandos;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaError;
import Respuestas.RespuestaOk;
import Sala.Sala;
import Sala.Usuario;

public class ComandoPreparado implements ComandoSala {
	private Usuario usuario;

	// Pre: usuario != null
	// Post: Crea un objeto ComandoPreparado asociado al usuario dado
	public ComandoPreparado(Usuario usuario) {
		this.usuario = usuario;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_PREPARADO };
	}

	// Pre: sala != null
	// Post: En caso de que la sala no esté cancelada, y usuario sea un usuario de la sala, 
	//       entonces marca el usuario como preparado para jugar.
	//       Devuelve una respuesta informado del éxito de esta operación
	@Override
	public Respuesta ejecutar(Sala sala) {
		synchronized (sala) {
			if (!sala.cancelada() && 
				sala.esUsuario(usuario)) {
				sala.marcarPreparado(usuario);
				return new RespuestaOk();
			}
		}

		return new RespuestaError();
	}

}
