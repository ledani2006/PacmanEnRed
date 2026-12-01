package Servidor;

import Comandos.Comando;
import ProtocoloRed.ServicioConexionProtocolo;

abstract class EstadoAtendedor {
	protected Atendedor atendedor;
	protected ServicioConexionProtocolo cliente;
	
	// Pre: a != null
	// Post: Crea un objeto EstadoAtendedor asociado al atendedor dado.
	public EstadoAtendedor(Atendedor a) {
		this.atendedor = a;
		this.cliente = a.getCliente();
	}
	
	// Pre: comando != null
	// Post: Maneja el comando.
	//       Devuelve el siguiente estado a ejecutar
	//       Cuando no haya otro estado por que se ha cortado la conexion con el cliente, 
	//       devuelve nulo
	public abstract EstadoAtendedor ejecutar(Comando<?> comando);
}
