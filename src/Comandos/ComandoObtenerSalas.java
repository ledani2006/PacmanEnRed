package Comandos;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaObtenerSalas;
import Sala.Salas;

public class ComandoObtenerSalas implements ComandoSalas {

	// Pre: No hay precondiciones
	// Post: Crea un objeto ComandoObtenerSalas
	public ComandoObtenerSalas() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_OBTENER_SALAS };
	}

	// Pre: salas != null
	// Post: ejecuta una acción sobre las salas pasadas como argumento
	@Override
	public Respuesta ejecutar(Salas salas) {
		return new RespuestaObtenerSalas(salas);
	}

}
