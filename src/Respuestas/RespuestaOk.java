package Respuestas;

import ProtocoloRed.Protocolo;

public class RespuestaOk implements Respuesta {

	// Pre: No hay precondiciones
	// Post: Devuelve un objeto RespuestaOk
	public RespuestaOk() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_OK };
	}

}
