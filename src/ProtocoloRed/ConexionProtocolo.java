package ProtocoloRed;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;

import Cliente.Log;
import Comandos.*;
import Partida.Direccion;
import Partida.ElementoAvanzable;
import Partida.EstadoPartida;
import Partida.Fantasma;
import Partida.Jugador;
import Partida.Mapa;
import Partida.Movimiento;
import Partida.Posicion;
import Partida.RolJugador;
import Partida.RolJugadorAnfitrion;
import Partida.RolJugadorInvitado;
import Respuestas.*;
import Sala.EstadoSala;
import Sala.Sala;
import Sala.Salas;
import Sala.Usuario;

// Se aplican las pre y post-condiciones de la interfaz que implementa.

public class ConexionProtocolo implements ServicioConexionProtocolo {
	// Como no tienen argumentos evito crear una nueva respuesta cada vez que quiero mandarla.
	private static final RespuestaOk OK = new RespuestaOk();
	private static final RespuestaError ERROR = new RespuestaError();
	
	private final Usuario usuarioLocal;
	private final Usuario usuarioRemoto;
	private final Jugador jugadorRemoto;
	private Socket hostRemoto;
	private InputStream lectura;
	private OutputStream escritura;
	
	public ConexionProtocolo(Socket s) throws IOException {
		this.hostRemoto = s;
		this.lectura = s.getInputStream();
		this.escritura = s.getOutputStream();

		this.usuarioLocal = new Usuario(InetAddress.getLocalHost(), s.getLocalPort());
		this.usuarioRemoto = new Usuario(s.getInetAddress(), s.getPort());
		this.jugadorRemoto = new Jugador(this.usuarioRemoto);
	}

	@Override
	public void enviarComando(Comando<?> comando) throws IOException {
		this.escritura.write(comando.aBytes());
	}

	@Override
	public void enviarRespuesta(Respuesta respuesta) throws IOException {
		this.escritura.write(respuesta.aBytes());
	}

	// Bloqueante.
	// Si se cierra la comunicación mientras espera a leer devuelve null.
	@Override
	public Comando<?> leerComando() throws IOException {
		int codigoComando = this.lectura.read();
		
		if (codigoComando == -1) {
			this.hostRemoto.close();
			return null;
		}

		switch (codigoComando) {
		case Protocolo.VALOR_CREAR_SALA: return leerComandoCrearSala();
		case Protocolo.VALOR_OBTENER_SALAS: return new ComandoObtenerSalas();
		case Protocolo.VALOR_UNIRSE_A_SALA: return leerComandoUnirseSala();
		case Protocolo.VALOR_CANCELAR_SALA: return leerComandoCancelarSala();
		case Protocolo.VALOR_PREPARADO: return new ComandoPreparado(this.usuarioRemoto);
		case Protocolo.VALOR_MOVER: return leerComandoMover();
		case Protocolo.VALOR_OBTENER_MAPA: return new ComandoObtenerMapa();
		case Protocolo.VALOR_OBTENER_ESTADO_PARTIDA: return new ComandoObtenerEstadoPartida();
		case Protocolo.VALOR_COMANDO_ACTUALIZAR_SALA: return new ComandoActualizarSala();
		}

		throw new IOException("El byte leído no corresponde a ningún comando del protocolo");
	}

	// Bloqueante.
	// Si se cierra la comunicación mientras espera a leer devuelve null.
	@Override
	public Respuesta leerRespuesta() throws IOException {
		int codigoRespuesta = this.lectura.read();
		
		if (codigoRespuesta == -1) {
			this.hostRemoto.close();
			return null;
		}
		
		switch (codigoRespuesta) {
		case Protocolo.VALOR_OK: return OK;
		case Protocolo.VALOR_ERROR: return ERROR;
		case Protocolo.VALOR_MAPA: return leerRespuestaObtenerMapa();
		case Protocolo.VALOR_ESTADO_PARTIDA: return leerRespuestaObtenerEstado();
		case Protocolo.VALOR_SALAS_ABIERTAS: return leerRespuestaObtenerSalas();
		case Protocolo.VALOR_RESPUESTA_ACTUALIZAR_SALA: return leerRespuestaActualizarSala();
		}
		
		throw new IOException("El byte leído no corresponde a ninguna respuesta del protocolo");
	}

	private Comando<?> leerComandoCrearSala() {
		return new ComandoCrearSala(new Sala(this.usuarioRemoto));
	}

	private Comando<?> leerComandoUnirseSala() throws IOException {
		InetAddress direccion = this.leerDireccion();
		int puerto = this.leerPuerto();

		return new ComandoUnirseSala(
				new Sala(new Usuario(direccion, puerto)),
				this.usuarioRemoto);
	}

	private Comando<?> leerComandoCancelarSala() throws IOException {
		InetAddress direccion = this.leerDireccion();
		int puerto = this.leerPuerto();

		return new ComandoCancelarSala(new Sala(new Usuario(direccion, puerto)));
	}

	private Comando<?> leerComandoMover() throws IOException {
		Direccion direccion = Direccion.obtenerDireccion(this.lectura.read());
		Movimiento mov = new Movimiento(this.jugadorRemoto, direccion);

		return new ComandoMoverJugador(mov);
	}
	
	private Respuesta leerRespuestaObtenerMapa() throws IOException {
		int numFilas = this.lectura.read();
		int numColumnas = this.lectura.read();
		byte[] mapa = this.lectura.readNBytes(numFilas * numColumnas);
		
		return new RespuestaObtenerMapa(new Mapa(numFilas, numColumnas, mapa));
	}
	
	private Respuesta leerRespuestaObtenerEstado() throws IOException {
		boolean finalizada = (this.lectura.read() != Protocolo.VALOR_PARTIDA_ACTIVA);
		int numElementos = this.lectura.read();
		int codigo = 0;
		int fila = 0;
		int columna = 0;
		int vidas = 0;
		int puntuacion = 0;
		RolJugador rol = null;
		
		Collection<ElementoAvanzable> col = new ArrayList<>(numElementos);
		
		for (int i = 0; i < numElementos; i++) {
			codigo = this.lectura.read();
			fila = this.lectura.read();
			columna = this.lectura.read();
			
			if (codigo == Protocolo.VALOR_FANTASMA) {
				col.add(new Fantasma(new Posicion(fila, columna)));
				continue;
			} 
			
			if (codigo == Protocolo.VALOR_ANFITRION) {
				rol = new RolJugadorAnfitrion();
			} else if (codigo == Protocolo.VALOR_INVITADO) {
				rol = new RolJugadorInvitado();
			}
			
			
			vidas = this.lectura.read();
			puntuacion = this.lectura.read();
			
			if (rol == null) Log.loguear("Por algún motivo rol es nulo : \n"  +
					"Codigo : " + codigo + " \nFila : " + fila + " \nColumna : " + columna +
					"\nVidas : " + vidas + "\nPuntuacion : " + puntuacion);
			
			col.add(new Jugador(new Posicion(fila, columna), 
					vidas, puntuacion, rol, this.usuarioRemoto));
		}
		
		return new RespuestaObtenerEstadoPartida(new EstadoPartida(finalizada, col));
	}
	
	
	private Respuesta leerRespuestaObtenerSalas() throws IOException {
		int numSalas = this.lectura.read();
		Salas salas = new Salas(numSalas);
		
		for (int i = 0; i < numSalas; i++) {
			salas.agregarSala(new Sala(new Usuario(this.leerDireccion(), this.leerPuerto())));
		}
		
		return new RespuestaObtenerSalas(salas);
	}
	
	private Respuesta leerRespuestaActualizarSala() throws IOException {
		int estadoSala = this.lectura.read();
		int anfitrion = this.lectura.read();
		int invitado = this.lectura.read();
		
		boolean cancelada = false;
		boolean hayInvitado = false;
		boolean anfitrionPreparado = false;
		boolean invitadoPreparado = false;
		
		if (estadoSala == Protocolo.VALOR_SALA_CANCELADA) {
			cancelada = true;
		}
		
		if (anfitrion == Protocolo.VALOR_JUGADOR_PREPARADO) {
			anfitrionPreparado = true;
		}
		
		if (invitado == Protocolo.VALOR_JUGADOR_PREPARADO) {
			hayInvitado = true;
			invitadoPreparado = true;
		} else if (invitado == Protocolo.VALOR_JUGADOR_PRESENTE) {
			hayInvitado = true;
		}
		
		EstadoSala resultado = new EstadoSala(cancelada, hayInvitado, 
				anfitrionPreparado, invitadoPreparado);
		
		return new RespuestaActualizarSala(resultado);
	}
	
	private InetAddress leerDireccion() throws IOException {
		byte[] direccionBytes = this.leerNBytes(4);
		return InetAddress.getByAddress(direccionBytes);
	}

	private int leerPuerto() throws IOException {
		byte[] puertoBytes = this.leerNBytes(2);
		int puerto = (puertoBytes[0] & 0xFF) << 8 | (puertoBytes[1] & 0xFF);
		return puerto;
	}

	private byte[] leerNBytes(int n) throws IOException {
		if (n < 0) throw new IllegalArgumentException("No puedes leer una cantidad negativa de bytes");

		byte[] resultado = new byte[n];
		int leidos = 0;
		int totalLeidos = 0;
		while (totalLeidos < n) {
			leidos = this.lectura.read(resultado, totalLeidos, n - totalLeidos);
			totalLeidos += leidos;
		}

		return resultado;
	}

	@Override
	public void enviarOk() throws IOException {
		this.escritura.write(OK.aBytes());
	}

	@Override
	public void enviarError() throws IOException {
		this.escritura.write(ERROR.aBytes());
	}

	@Override
	public void cerrarConexion() throws IOException {
		this.hostRemoto.close();
	}

	@Override
	public Usuario usuarioRemoto() {
		return this.usuarioRemoto;
	}

	@Override
	public Usuario usuarioLocal() {
		return this.usuarioLocal;
	}
}
