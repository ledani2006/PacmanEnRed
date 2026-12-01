package Respuestas;

import Generico.Codificable;

public abstract class RespuestaConDato<T extends Codificable> implements Respuesta {
	protected T dato;
	
	// Pre: dato != null
	// Post: Crea un objeto RespuestaConDato asociado al dato dado.
	public RespuestaConDato(T dato) {
		this.dato = dato;
	}
	
	// Pre: No hay precondiciones
	// Post: devuelve el dato asociado a la respuesta.
	public T obtenerDato() {
		return this.dato;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		byte[] buff = this.dato.aBytes();
		byte[] resultado = new byte[buff.length + 1];
		resultado[0] = this.codigoPropio();
		System.arraycopy(buff, 0, resultado, 1, buff.length);
		
		return resultado;
	}
	
	// Aplico el patrón método plantilla
	// Pre: No hay precondición
	// Post: Devuelve el código que le corresponde a la respuesta a para identificarse
	//       según el protocolo especificado.
	protected abstract byte codigoPropio();
}
