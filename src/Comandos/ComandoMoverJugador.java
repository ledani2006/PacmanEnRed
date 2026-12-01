package Comandos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import Partida.Movimiento;
import Partida.Partida;
import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaOk;

public class ComandoMoverJugador implements ComandoPartida {
	private Movimiento mov;
	
	// Pre: mov != null
	// Post: Crea un objeto ComandoMoverJugador asociado al movimiento dado
	public ComandoMoverJugador(Movimiento mov) {
		this.mov = mov;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			baos.write(Protocolo.VALOR_MOVER);
			baos.write(this.mov.obtenerDireccion().aBytes());
			
			return baos.toByteArray();
		} catch (IOException e) {
			throw new RuntimeException("Error al serializar ComandoMoverJugador", e);
		}
	}

	// Pre: partida != null
	// Post: Encola el movimiento del comando en la partida.
	//       Devuelve una respuesta informando sobre el éxito de esta operación.
	@Override
	public Respuesta ejecutar(Partida partida) {
		partida.encolarMovimiento(mov);
		return new RespuestaOk();
	}

}
