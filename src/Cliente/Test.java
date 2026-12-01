package Cliente;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import Partida.Mapa;
import ProtocoloRed.ConexionProtocolo;
import ProtocoloRed.Protocolo;
import ProtocoloRed.ServicioConexionProtocolo;
import Sala.Sala;
import Sala.Usuario;

// Ignorar esta clase.
// La cree para depurar.

public class Test {
	public static final String DOMINIO = "localhost";
	public static final int PUERTO = 3939;
	
	public static void main(String[] args) {
		try (Socket s1 = new Socket(DOMINIO, PUERTO);
			 Socket s2 = new Socket(DOMINIO, PUERTO)) {
			ServicioConexionProtocolo scp1 = new ConexionProtocolo(s1);
			ServicioConexionProtocolo scp2 = new ConexionProtocolo(s2);
			
			ServicioMenuPrincipal smp1 = new GestorMenuPrincipal(scp1);
			ServicioMenuPrincipal smp2 = new GestorMenuPrincipal(scp2);
			
			ServicioSalaEspera sse1 = new GestorSalaEspera(scp1);
			ServicioSalaEspera sse2 = new GestorSalaEspera(scp2);
			
			ServicioPartida sp1 = new GestorPartida(scp1);
			ServicioPartida sp2 = new GestorPartida(scp2);
			
			smp1.crearSala();
			smp2.unirseASala(new Sala(new Usuario(s1.getInetAddress(), s1.getLocalPort())));
			
			sse1.prepararse();
			sse2.prepararse();
			sse1.obtenerEstadoSala();
			sse2.obtenerEstadoSala();
			
			Resultado<Mapa> resultadoMapa1 = sp1.obtenerMapa();
			Resultado<Mapa> resultadoMapa2 = sp2.obtenerMapa();
			
			if (resultadoMapa1.huboExito()) {
				System.out.println("Éxito para s1 : ");
				mostrarMapa(resultadoMapa1.obtenerDato());
			} else {
				System.out.println("Error para s1.");
			}
			
			if (resultadoMapa2.huboExito()) {
				System.out.println("Éxito para s1 : ");
				mostrarMapa(resultadoMapa2.obtenerDato());
			}else {
				System.out.println("Error para s2.");
			}
		} catch (UnknownHostException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private static void mostrarMapa(Mapa mapa) {
		int numColumnas = mapa.numeroColumnas();
		byte[] mapaBytes = mapa.aBytes();
		int i = 2;
		while (i < mapaBytes.length) {
			if (mapaBytes[i] == Protocolo.VALOR_PARED) {
				System.out.print("#");
			} else if (mapaBytes[i] == Protocolo.VALOR_PUNTO) {
				System.out.print(".");
			} else {
				System.out.print(" ");
			}
			
			i++;
			if (i % numColumnas == 0) {
				System.out.println();
			}
		}
	}

}
