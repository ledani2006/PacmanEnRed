package Comandos;

import Partida.Partida;
import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaObtenerMapa;

public class ComandoObtenerMapa implements ComandoPartida {

	// Pre: No hay precondiciones
	// Post: Crea un objeto ComandoObtenerMapa
	public ComandoObtenerMapa() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_OBTENER_MAPA };
	}

    // Pre: No hay precondiciones
	// Post: Devuelve una respuesta con el estado actual del mapa de la partida
	@Override
	public Respuesta ejecutar(Partida partida) {
		return new RespuestaObtenerMapa(partida.obtenerMapa());
	}

}
