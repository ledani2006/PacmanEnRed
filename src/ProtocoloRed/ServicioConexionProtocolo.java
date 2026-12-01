package ProtocoloRed;

import java.io.IOException;

import Comandos.Comando;
import Respuestas.Respuesta;
import Sala.Usuario;

// Debería haber separado esto en 2
// Uno solo para cliente (enviar comandos y leer respuestas)
// Otro solo para servidor (leer comandos y enviar respuestas)

public interface ServicioConexionProtocolo {
	// Pre: comando != null. La conexión debe estar abierta.
	// Post: envía un comando a un destino remoto.
	//       Si hay algún problema inevitable en la comunicación de red lanza una excepción.
	public abstract void enviarComando(Comando<?> comando) throws IOException;
	
	// Pre: respuesta != null. La conexión debe estar abierta.
	// Post: envía una respuesta a un destino remoto.
	//       Si hay algún problema inevitable en la comunicación de red lanza una excepción.
	public abstract void enviarRespuesta(Respuesta respuesta) throws IOException;
	
	// Pre: No hay precondición.
	// Post: Devuelve un comando que lee de una fuente de información.
	//       Si hay algún problema inevitable en la comunicación de red lanza una excepción.
	//       Si la conexión está cerrada entonces devuelve null.
	// Es bloqueante
	public abstract Comando<?> leerComando() throws IOException;
	
	// Pre: No hay precondición.
	// Post: Devuelve una respuesta que lee de una fuente de información.
	//       Si hay algún problema inevitable en la comunicación de red lanza una excepción.
	//       Si la conexión está cerrada entonces devuelve null.
	// Es bloqueante
	public abstract Respuesta leerRespuesta() throws IOException;
	
	
	// Pre: La conexión debe estar abierta
	// Post: Envía una respuesta OK al destino
	public abstract void enviarOk() throws IOException;
	
	// Pre: La conexión debe estar abierta
	// Post: Envía una respuesta de error al destino
	public abstract void enviarError() throws IOException;
	
	// Pre: No hay precondición.
	// Post: Cierra la conexión.
	public abstract void cerrarConexion() throws IOException;
	
	// Pre: No hay precondición.
	// Post: devuelve un usuario con la IP y puerto del host remoto 
	//       con el que se estableció la conexión.
	public abstract Usuario usuarioRemoto();
	
	// Pre: No hay precondición.
	// Post: devuelve un usuario con la IP y puerto con la que estableció la conexión.
	public abstract Usuario usuarioLocal();
}
