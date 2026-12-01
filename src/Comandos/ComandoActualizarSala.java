package Comandos;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaActualizarSala;
import Sala.EstadoSala;
import Sala.Sala;

public class ComandoActualizarSala implements ComandoSala {
	private EstadoSala estado; 
	
	public ComandoActualizarSala() {}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_COMANDO_ACTUALIZAR_SALA };
	}

	// Pre: sala != null
	// Post: Devuelve una respuesta con el estado actual de la sala.
	@Override
	public Respuesta ejecutar(Sala sala) {
		this.estado = sala.obtenerEstado();
		return new RespuestaActualizarSala(this.estado);
	}
	
	// Pre: Se debe haber llamado a ejecutar
	// Post: devuelve el estado de la sala en el momento en que se llamó a ejecutar.
	public EstadoSala obtenerEstado() {
		return this.estado;
	}

}
