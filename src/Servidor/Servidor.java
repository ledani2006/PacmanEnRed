package Servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ProtocoloRed.ConexionProtocolo;
import Sala.Salas;

//  Modificador de visibilidad package
class Servidor {
	public static final String DOMINIO = "localhost";
	public static final int PUERTO = 3939;
	private static final int MAX_SALAS = Byte.MAX_VALUE;
	
	// Modificador de visibilidad package
	static Salas salasAbiertas = new Salas(MAX_SALAS);
	
	public static void main(String[] args) {
		try (ServerSocket ss = new ServerSocket(PUERTO)) {
			ExecutorService pool = Executors.newCachedThreadPool();
			
			while (true) {
				try {
					Socket cliente = ss.accept();
					pool.execute(new Atendedor(new ConexionProtocolo(cliente)));
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
