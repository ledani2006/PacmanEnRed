package Respuestas;

import Partida.Mapa;
import ProtocoloRed.Protocolo;

public class RespuestaObtenerMapa extends RespuestaConDato<Mapa>{
	
	// Pre: mapa != null
	// Post: Crea un objeto RespuestaObtenerMapa asociado al mapa dado
	public RespuestaObtenerMapa(Mapa mapa) {
		super(mapa);
	}

	// Pre: No hay precondición
	// Post: Devuelve el código que le corresponde a la respuesta a para identificarse
	//       según el protocolo especificado.
	@Override
	protected byte codigoPropio() {
		return Protocolo.VALOR_MAPA;
	}
}
