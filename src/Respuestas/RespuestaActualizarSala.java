package Respuestas;

import ProtocoloRed.Protocolo;
import Sala.EstadoSala;

public class RespuestaActualizarSala extends RespuestaConDato<EstadoSala> {

	// Pre: estado != null
	// Post: Crea un objeto RespuestaActualizarSala asociado al estado de sala dado
	public RespuestaActualizarSala(EstadoSala estado) {
		super(estado);
	}

	// Pre: No hay precondición
	// Post: Devuelve el código que le corresponde a la respuesta a para identificarse
	//       según el protocolo especificado.
	@Override
	protected byte codigoPropio() {
		return Protocolo.VALOR_RESPUESTA_ACTUALIZAR_SALA;
	}

}
