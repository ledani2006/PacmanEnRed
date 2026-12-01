package Respuestas;

import ProtocoloRed.Protocolo;

public class RespuestaError implements Respuesta {

	// Pre: No hay precondiciones
	// Post: Crea un objeto RespuestaError
	public RespuestaError() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_ERROR };
	}

}
