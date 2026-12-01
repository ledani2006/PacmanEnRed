package Sala;

import java.net.InetAddress;
import java.util.Arrays;
import java.util.Objects;
import Generico.Codificable;

public class Usuario implements Codificable {
	private final InetAddress direccion;
	private final Integer puerto;
	
	// Pre: dir != null, 0 < puerto, puerto < 65535
	// Post: crea un usuario asociado a la direccion y puertos dados
	public Usuario(InetAddress dir, int puerto) {
		this.direccion = dir;
		this.puerto = puerto;
	}
	
	// Pre: No hay precondición
	// Post: devuelve una representación en texto del objeto Usuario.
	@Override
	public String toString() {
		return "[" + "dir=" + this.direccion.toString() + ";puerto=" + this.puerto + "]";
	}
	
	// Pre: No hay precondición
	// Post: devuelve el hash del objeto Usuario.
	@Override
	public int hashCode() {	
		return Objects.hash(this.direccion, this.puerto);
	}
	
	// Pre: No hay precondiciones
	// Post: si otro tiene la misma dirección y puerto, devuelve true,
	//       en otro caso devuelve false
	@Override
	public boolean equals(Object otro) {
		if (otro == null) return false;
		if (!(otro instanceof Usuario)) return false;
		Usuario usuario = (Usuario) otro;
		
		return this.direccion.equals(usuario.direccion) &&
			   this.puerto.equals(usuario.puerto);
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve la dirección del usuario
	public InetAddress obtenerDireccion() {
		return this.direccion;
	}

	// Pre: No hay precondiciones
	// Post: Devuelve el puerto del usuario
	public int obtenerPuerto() {
		return this.puerto;
	}
	
	// Pre: No hay precondiciones
	// Post: Devuelve una representación del objeto en bytes acorde con el protocolo especificado.
	@Override
	public byte[] aBytes() {
		byte[] ipBytes = this.direccion.getAddress(); 
		// 4 bytes (IPv4) o 16 bytes (IPv6) [Aunque teóricamente solo ofrezco soporte a IPv4]
	    
	    byte[] resultado = Arrays.copyOf(ipBytes, ipBytes.length + 2);
	    
	    resultado[resultado.length - 2] = (byte) (puerto >> 8); 
	    resultado[resultado.length - 1] = (byte) (puerto & 0xFF); 
	    
	    return resultado;
	}
}
