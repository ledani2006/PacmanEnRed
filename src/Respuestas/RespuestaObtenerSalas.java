package Respuestas;

import ProtocoloRed.Protocolo;
import Sala.Salas;

public class RespuestaObtenerSalas extends RespuestaConDato<Salas> {
	
	// Pre: salas != null
	// Post: Crea un objeto RespuestaObtenerSalas asociado a la colección de salas dada
	public RespuestaObtenerSalas(Salas salas) {
		super(salas);
	}

	// Pre: No hay precondición
	// Post: Devuelve el código que le corresponde a la respuesta a para identificarse
	//       según el protocolo especificado.
	@Override
	protected byte codigoPropio() {
		return Protocolo.VALOR_SALAS_ABIERTAS;
	}
}
