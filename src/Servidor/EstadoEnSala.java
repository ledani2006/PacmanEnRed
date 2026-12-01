package Servidor;

import java.io.IOException;
import Comandos.Comando;
import Comandos.ComandoActualizarSala;
import Comandos.ComandoSala;
import Respuestas.Respuesta;
import Sala.EstadoSala;
import Sala.Sala;

//Se aplica las pre y post condiciones de su superclase

class EstadoEnSala extends EstadoAtendedor {
	
	public EstadoEnSala(Atendedor a) {
		super(a);
	}

	@Override
	public EstadoAtendedor ejecutar(Comando<?> comando) {
		Sala salaActual = this.atendedor.obtenerSala();

		if (salaActual == null) {
			return new EstadoSinSala(this.atendedor);
		}

		Respuesta respuestaAux = null;
		EstadoAtendedor siguienteEstado = this; // Por defecto nos quedamos en este estado

		try {
			if (!(comando instanceof ComandoSala)) {
				this.cliente.enviarError();
				return this;
			}

			synchronized (salaActual) {
				respuestaAux = ((ComandoSala) comando).ejecutar(salaActual);
				EstadoSala estado = salaActual.obtenerEstado();

				if (comando instanceof ComandoActualizarSala) {
					if (salaActual.cancelada()) {
						if (Servidor.salasAbiertas.existeSala(salaActual)) {
							Servidor.salasAbiertas.eliminarSala(salaActual);
						}
						this.atendedor.setSala(null);
						siguienteEstado = new EstadoSinSala(this.atendedor);

						// Por seguridad. Si EstadoSinSala está bien hecho este condicional nunca
						// debería ser verdad.
						if (estado.hayInvitado() && Servidor.salasAbiertas.existeSala(salaActual)) {
							Servidor.salasAbiertas.eliminarSala(salaActual);
						}
					}
					
					if (estado.anfitrionPreparado() && estado.invitadoPreparado()) {
						siguienteEstado = new EstadoEnPartida(this.atendedor);
					}
				}
			}
			
			this.cliente.enviarRespuesta(respuestaAux);

		} catch (IOException e) {
			e.printStackTrace();
		}

		return siguienteEstado;
	}
}
