package Servidor;

import java.io.IOException;
import Comandos.Comando;
import Comandos.ComandoObtenerEstadoPartida;
import Comandos.ComandoPartida;
import Partida.EstadoPartida;
import Partida.Partida;
import Respuestas.Respuesta;
import Sala.Sala;

// Se aplica las pre y post condiciones de su superclase

class EstadoEnPartida extends EstadoAtendedor {
	
	public EstadoEnPartida(Atendedor a) {
		super(a);
	}

	@Override
	public EstadoAtendedor ejecutar(Comando<?> comando) {
		Respuesta respuestaAux = null;
		Sala salaActual = this.atendedor.obtenerSala();
		Partida partidaActual = salaActual.obtenerPartida();
		
		try {
			if (!(comando instanceof ComandoPartida)) {
				this.cliente.enviarError();
				return this;
			}
			
			// No hace falta tomar el lock de partidaActual por que el estado de partida es de una sola dirección
			// Es decir, pase lo que pase una partida solo se puede acabar (y no puede reanudar) y el 
			// siguiente estado una vez esta acabe es siempre EstadoSinSala

				EstadoPartida estadoPartida = partidaActual.obtenerEstado();

				respuestaAux = ((ComandoPartida) comando).ejecutar(partidaActual);
				this.cliente.enviarRespuesta(respuestaAux);

				if (comando instanceof ComandoObtenerEstadoPartida) {
					if (estadoPartida.finalizada()) {
						if (salaActual != null && Servidor.salasAbiertas.existeSala(salaActual)) {
							Servidor.salasAbiertas.eliminarSala(salaActual);
						}
						
						this.atendedor.setSala(null);
						partidaActual.interrumpir();
						return new EstadoSinSala(this.atendedor);
					}
			}
			

		} catch (IOException e) {
			e.printStackTrace();
		}

		return this;
	}
}
