package Respuestas;

import Partida.EstadoPartida;
import ProtocoloRed.Protocolo;

public class RespuestaObtenerEstadoPartida extends RespuestaConDato<EstadoPartida> {	
	
	// Pre: estado != null
	// Post: Crea un objeto RespuestaObtenerEstadoPartida asociado al estado de la partida dado.
	public RespuestaObtenerEstadoPartida(EstadoPartida estado) {
		super(estado);
	}
	
	// Pre: No hay precondición
	// Post: Devuelve el código que le corresponde a la respuesta a para identificarse
	//       según el protocolo especificado.
	@Override
	protected byte codigoPropio() {
		return Protocolo.VALOR_ESTADO_PARTIDA;
	}
}
