package Servidor;

import java.io.IOException;
import Comandos.Comando;
import Comandos.ComandoSalas;
import Comandos.ComandoCrearSala;
import Comandos.ComandoUnirseSala;
import Respuestas.Respuesta;
import Sala.Sala;

//Se aplica las pre y post condiciones de su superclase

class EstadoSinSala extends EstadoAtendedor {

	public EstadoSinSala(Atendedor atendedor) {
		super(atendedor);
	}

	@Override
	public EstadoAtendedor ejecutar(Comando<?> comando) {
		ComandoSalas comandoSalasAux = null;
		Respuesta respuestaAux = null;
		EstadoAtendedor siguiente = this;
		Sala salaAux = null;

		try {
			if (!(comando instanceof ComandoSalas)) {
				this.cliente.enviarError();
				return this;
			}

			comandoSalasAux = (ComandoSalas) comando;
			
			synchronized (Servidor.salasAbiertas) {			
				
				respuestaAux = comandoSalasAux.ejecutar(Servidor.salasAbiertas);
				
				if (comandoSalasAux instanceof ComandoCrearSala) {
					ComandoCrearSala c = (ComandoCrearSala) comandoSalasAux;
					salaAux = c.obtenerSala();
					if (salaAux != null && Servidor.salasAbiertas.existeSala(salaAux)) {
						this.atendedor.setSala(Servidor.salasAbiertas.obtenerSala(salaAux));
						siguiente = new EstadoEnSala(this.atendedor);
					}
				} else if (comandoSalasAux instanceof ComandoUnirseSala) {
					ComandoUnirseSala c = (ComandoUnirseSala) comandoSalasAux;
					salaAux = c.obtenerSala();
					if (salaAux != null && Servidor.salasAbiertas.existeSala(salaAux)) {
						this.atendedor.setSala(Servidor.salasAbiertas.obtenerSala(salaAux));
						Servidor.salasAbiertas.eliminarSala(salaAux);
						siguiente = new EstadoEnSala(this.atendedor);
					}
				}
			}
			
			this.cliente.enviarRespuesta(respuestaAux);

		} catch (IOException e) {
			e.printStackTrace();
		}

		return siguiente;
	}
}
