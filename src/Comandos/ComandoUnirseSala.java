package Comandos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import ProtocoloRed.Protocolo;
import Respuestas.Respuesta;
import Respuestas.RespuestaError;
import Respuestas.RespuestaOk;
import Sala.Sala;
import Sala.Salas;
import Sala.Usuario;

public class ComandoUnirseSala implements ComandoSalas {
	private Sala sala; 
	// CUIDADO QUE ESTE OBJETO NO TIENE POR QUE ESTAR EN SALAS.
	// LO QUE SÍ QUE PUEDE HABER ES UNA SALA CON LA MISMA CLAVE.
	
	private Usuario invitado;
	
	// Pre: sala != null, invitado != null
	// Post: Crea un ComandoUnirseSala asociado a la sala e invitado dados.
	public ComandoUnirseSala(Sala sala, Usuario invitado) {
		this.sala = sala;
		this.invitado = invitado;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		// No se envia la ip y puerto del invitado ya que se puede obtener del socket
		// y así evitar el ip spoofing
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			baos.write(Protocolo.VALOR_UNIRSE_A_SALA);
			baos.write(this.sala.aBytes());
			return baos.toByteArray();
		} catch (IOException e) {
			throw new RuntimeException("Error al serializar ComandoUnirseSala", e);
		}
	}
	
	// Pre: salas != null
	// Post: ejecuta una acción sobre las salas pasadas como argumento
	@Override
	public Respuesta ejecutar(Salas salasDisponibles) {
		synchronized (salasDisponibles) {
			if (salasDisponibles.existeSala(sala) && 
				salasDisponibles.salaAbierta(sala)) {
				salasDisponibles.unirseSala(sala, invitado);
				return new RespuestaOk();
			}
		}		

		return new RespuestaError();
	}
	
	// Pre: No hay precondición
	// Post: devuelve un objeto sala con la misma clave a la sala que se quiso unir.
	public Sala obtenerSala() {
		return this.sala;
	}
}
