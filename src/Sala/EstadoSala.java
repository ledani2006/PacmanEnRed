package Sala;

import Generico.Codificable;
import ProtocoloRed.Protocolo;

public class EstadoSala implements Codificable {
	private final boolean cancelada;
	private final boolean hayInvitado;
	private final boolean anfitrionPreparado;
	private final boolean invitadoPreparado;
	
	// Pre: hayInvitado || !invitadoPreparado
	// Post: Crea un objeto EstadoSala con los argumentos dados.
	public EstadoSala(boolean cancelada, boolean hayInvitado, 
			boolean anfitrionPreparado, boolean invitadoPreparado) {
		super();
		this.cancelada = cancelada;
		this.hayInvitado = hayInvitado;
		this.anfitrionPreparado = anfitrionPreparado;
		this.invitadoPreparado = invitadoPreparado;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve si en el momento en el que se consultó el estado, la sala estaba cancelada o no.
	public boolean cancelada() {
		return cancelada;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve si en el momento en el que se consultó el estado, el invitado estaba presente o no.
	public boolean hayInvitado() {
		return hayInvitado;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve si en el momento en el que se consultó el estado, el anfitrión estaba preparado o no.
	public boolean anfitrionPreparado() {
		return anfitrionPreparado;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve si en el momento en el que se consultó el estado, el invitado estaba preparado o no.
	public boolean invitadoPreparado() {
		return invitadoPreparado;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		byte[] resultado = new byte[3];
		
		if (this.cancelada) {
			resultado[0] = Protocolo.VALOR_SALA_CANCELADA;
		} else {
			resultado[0] = Protocolo.VALOR_SALA_ACTIVA;
		}
		
		if (this.anfitrionPreparado) {
			resultado[1] = Protocolo.VALOR_JUGADOR_PREPARADO;
		} else {
			resultado[1] = Protocolo.VALOR_JUGADOR_PRESENTE;
		}
		
		if (this.hayInvitado) {
			if (this.invitadoPreparado) {
				resultado[2] = Protocolo.VALOR_JUGADOR_PREPARADO;
			} else {
				resultado[2] = Protocolo.VALOR_JUGADOR_PRESENTE;
			}
		} else {
			resultado[2] = Protocolo.VALOR_JUGADOR_NO_PRESENTE;
		}
		
		return resultado;
	}
	
}
