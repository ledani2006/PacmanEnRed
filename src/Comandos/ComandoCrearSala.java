package Comandos;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaError;
import Respuestas.RespuestaOk;
import Sala.Sala;
import Sala.Salas;

public class ComandoCrearSala implements ComandoSalas {
	private Sala sala;
	
	public ComandoCrearSala() {}
	
	// Pre: sala != null
	// Post: Crea un ComandoCrearSala asociado a la sala dada
	public ComandoCrearSala(Sala sala) {
		this.sala = sala;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_CREAR_SALA };
	}

	// Pre: salas != null
	// Post: Siempre que haya capacidad y no exista ya la sala, agrega la sala
	//       del comando a la colección de salas.
	//       Devuelve una respuesta informando sobre el éxito de esta operación.
	@Override
	public Respuesta ejecutar(Salas salas) {
		synchronized(salas) {
			if (this.sala != null && 
				!salas.lleno() &&
				!salas.existeSala(sala)) {
				salas.agregarSala(this.sala);
				return new RespuestaOk();
			}
		}

		return new RespuestaError();
	}
	
	// Pre: No hay precondición
	// Post: devuelve la sala a crear en la colección de salas
	public Sala obtenerSala() {
		return this.sala;
	}
}
