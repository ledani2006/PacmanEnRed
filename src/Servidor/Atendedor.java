package Servidor;

import java.io.IOException;

import Comandos.Comando;
import Partida.Partida;
import ProtocoloRed.ServicioConexionProtocolo;
import Sala.Sala;

//  Modificador de visibilidad package
class Atendedor implements Runnable {
	private ServicioConexionProtocolo cliente;
	private Sala sala;
	private EstadoAtendedor estado;
	
	// Pre: cliente != null, cliente.isAlive()
	// Post: Crea un atendedor que responde a los comandos
	//       del cliente conectado al socket 
	public Atendedor(ServicioConexionProtocolo cliente) {
		this.cliente = cliente;
		this.estado = new EstadoSinSala(this);
	}

	// Ejecuta sus estados y al terminar se asegura de 
	// cerrar todos los recursos.
	@Override
	public void run() {
		this.sala = null;
		this.estado = new EstadoSinSala(this);
		Comando<?> comandoAux = null;
		EstadoAtendedor siguiente = null;
		
		try {			
			comandoAux = this.cliente.leerComando();
			
			while (comandoAux != null) {
				siguiente = this.estado.ejecutar(comandoAux);
				this.estado = siguiente;
				comandoAux = this.cliente.leerComando();
			}
			
			this.cliente.cerrarConexion();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (sala != null) {
				sala.cancelar();
								
				if (Servidor.salasAbiertas.existeSala(sala)) {
					Servidor.salasAbiertas.eliminarSala(sala);
				}
				
				Partida partida = sala.obtenerPartida();

				if (partida != null && partida.activa()) {
					partida.interrumpir();
				}
			}
		}
	}

	// Pre: No hay precondiciones
	// Post: Devuelve el socket conectado al cliente
	ServicioConexionProtocolo getCliente() {
		return cliente;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve la sala en la que se encuentra el usuario del atendedor.
	//       Si no está en ninguna esta será null.
	public Sala obtenerSala() {
		return sala;
	}

	// Pre: No hay precondiciones
	// Post: cambia la sala del usuario que atiende el atendedor a la dada
	public void setSala(Sala sala) {
		this.sala = sala;
	}
}
