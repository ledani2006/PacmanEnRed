package Comandos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaError;
import Respuestas.RespuestaOk;
import Sala.EstadoSala;
import Sala.Sala;

public class ComandoCancelarSala implements ComandoSala {	
	Sala sala; 
	// Cuidado que esta no tiene por queé ser la sala en cuestión. 
	// Pero sí tendrá su misma clave.
	
	// Pre: sala != null
	// Post: Crea un ComandoCerrarSala asociado a la sala dado
	public ComandoCancelarSala(Sala sala) {
		this.sala = sala;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()){
			baos.write(Protocolo.VALOR_CANCELAR_SALA);
			baos.write(sala.aBytes());
			
			return baos.toByteArray();
		} catch (IOException e) {
			throw new RuntimeException("Error al serializar ComandoUnirseSala", e);
		}
	}

	// Pre: sala != null
	// Post: Siempre que la partida no haya empezado ya, cancela la sala dada como argumento.
	//       Devuelve una respuesta que informa sobre el éxito de esta operación.
	@Override
	public Respuesta ejecutar(Sala sala) {
		EstadoSala estadoSala = sala.obtenerEstado();
		
		if (!estadoSala.anfitrionPreparado() || !estadoSala.invitadoPreparado()) {
			sala.cancelar();
			return new RespuestaOk();
		}
		
		return new RespuestaError();
	}

}
