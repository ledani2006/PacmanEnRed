package Partida;

import ProtocoloRed.Protocolo;

public class RolJugadorInvitado extends RolJugador {

	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo
	// especificado.
	@Override
	public byte[] aBytes() {
		return new byte[] { Protocolo.VALOR_INVITADO };
	}

	// Pre: No hay precondición
	// Post: Devuelve si este es un rol de anfitrión.
	@Override
	public boolean esAnfitrion() {
		return false;
	}
}
