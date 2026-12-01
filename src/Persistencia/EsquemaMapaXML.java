package Persistencia;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import Partida.Posicion;
import ProtocoloRed.Protocolo;

final class EsquemaMapaXML implements ServicioEsquemaMapa {
	private static final File xml = new File("src/Persistencia/pacmanXML.xml");
	private static EsquemaMapaXML singleton = null;
	
	private int numeroFilas = 0;
	private int numeroColumnas = 0;
	private int numFantasmas = 0;
	private int numJugadores = 0;
	private List<Posicion> posInicialFantasmas = null;
	private List<Posicion> posInicialJugadores = null;
	private byte[] mapaBytes = null;
	
	public static void main(String[] args) {
		ServicioEsquemaMapa esquema = EsquemaMapaXML.obtenerEsquemaMapa();
		
		System.out.println("numFilas="+esquema.numFilas());
		System.out.println("numColumnas="+esquema.numColumnas());
		System.out.println("numFantasmas="+esquema.numFantasmasPermitidos());
		System.out.println("numJugadores="+esquema.numJugadoresPermitidos());

		System.out.println("Posiciones fantasmas=");
		for (Posicion p : esquema.posicionesInicialesFantasmas()) {
			System.out.println("fila="+p.fila+ " columa="+p.columna);
		}
		
		System.out.println("Posiciones jugadores=");
		for (Posicion p : esquema.posicionesInicialesJugadores()) {
			System.out.println("fila="+p.fila+ " columa="+p.columna);
		}
		
		byte[] mapa = esquema.obtenerMapaBytes();
		int i = 0;
		while (i < mapa.length) {
			if (mapa[i] == Protocolo.VALOR_PARED) {
				System.out.print("#");
			} else if (mapa[i] == Protocolo.VALOR_PUNTO) {
				System.out.print(".");
			} else {
				System.out.print(" ");
			}
			
			i++;
			if (i % esquema.numColumnas() == 0) {
				System.out.println();
			}
		}
	}
	
	private EsquemaMapaXML() {
		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			Document d = db.parse(xml);
			
			Element mapa = d.getDocumentElement();
			
			// Obtengo dimensiones
			this.numeroFilas = Integer.parseInt(mapa.getAttribute("numFilas"));
			this.numeroColumnas = Integer.parseInt(mapa.getAttribute("numColumnas"));
			
			// Obtengo caracteres usados
			char caracterPared = mapa.getAttribute("caracterPared").charAt(0);
			char caracterPunto = mapa.getAttribute("caracterPunto").charAt(0);
			
			
			// Obtengo posiciones iniciales
			this.posInicialFantasmas = new ArrayList<>();
			this.posInicialJugadores = new ArrayList<>();
			
			NodeList posicionesIniciales = mapa.getElementsByTagName("posicionInicial");
			
			int fila = 0;
			int columna = 0;
			Element posicionInicial = null;
			for (int i = 0; i < posicionesIniciales.getLength(); i++) {
				posicionInicial = (Element) posicionesIniciales.item(i);
				fila = Integer.parseInt(posicionInicial.getElementsByTagName("fila").item(0).getTextContent());
				columna = Integer.parseInt(posicionInicial.getElementsByTagName("columna").item(0).getTextContent());

				if (posicionInicial.getAttribute("tipo").equals("fantasma")) {
					this.posInicialFantasmas.add(new Posicion(fila, columna));
					this.numFantasmas++;
				} else {
					this.posInicialJugadores.add(new Posicion(fila, columna));
					this.numJugadores++;
				}
			}
			
			// Convertir el mapa de caracteres en bytes del protocolo
			Element nodoCaracteres = (Element) mapa.getElementsByTagName("caracteres").item(0);
			String textoMapa = quitarSaltosLineaEIdentaciones(nodoCaracteres.getTextContent());
			char[] mapaCaracteres = textoMapa.toCharArray();
			
			this.mapaBytes = new byte[this.numeroFilas * this.numeroColumnas];
			
			int i = 0;
			while (i < mapaCaracteres.length) {
				if (mapaCaracteres[i] == caracterPared) {
					this.mapaBytes[i] = Protocolo.VALOR_PARED;
				} else if (mapaCaracteres[i] == caracterPunto) {
					this.mapaBytes[i] = Protocolo.VALOR_PUNTO;
				} else {
					this.mapaBytes[i] = Protocolo.VALOR_VACIO;
				}
				i++;
			}
		} catch (IOException | SAXException | ParserConfigurationException e) {
			e.printStackTrace();
			System.exit(-1);
		}
	}
	
	private String quitarSaltosLineaEIdentaciones(String s) {
		StringBuilder sb = new StringBuilder();
		for (String linea : s.split("\n")) {
			String lineaLimpia = linea.trim();
			if (!lineaLimpia.isEmpty()) {
				sb.append(lineaLimpia);
			}
		}
		return sb.toString();
	}
	
	public static ServicioEsquemaMapa obtenerEsquemaMapa() {
		if (singleton == null) {
			singleton = new EsquemaMapaXML();
		}
		
		return singleton;
	}
	
	@Override
	public int numFilas() {
		return this.numeroFilas;
	}

	@Override
	public int numColumnas() {
		return this.numeroColumnas;
	}

	@Override
	public int numFantasmasPermitidos() {
		return this.numFantasmas;
	}

	@Override
	public int numJugadoresPermitidos() {
		return this.numJugadores;
	}

	@Override
	public List<Posicion> posicionesInicialesFantasmas() {
		return this.posInicialFantasmas;
	}

	@Override
	public List<Posicion> posicionesInicialesJugadores() {
		return this.posInicialJugadores;	
	}

	@Override
	public byte[] obtenerMapaBytes() {
		return this.mapaBytes;
	}
}
