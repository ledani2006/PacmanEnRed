package Comandos;

import Partida.Partida;
import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaObtenerEstadoPartida;

public class ComandoObtenerEstadoPartida implements ComandoPartida {
	
	// Pre: No hay precondiciones
	// Post: Crea un objeto ComandoObtenerEstadoPartida
	public ComandoObtenerEstadoPartida() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_OBTENER_ESTADO_PARTIDA };
	}

	// Pre: partida != null
	// Post: Devuelve una respuesta que contiene el estado actual de la partida
	@Override
	public Respuesta ejecutar(Partida partida) {
		return new RespuestaObtenerEstadoPartida(partida.obtenerEstado());
	}

}
