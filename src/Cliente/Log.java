package Cliente;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

// Desarrollé esta clase para poder depurar los errores que aparecían.
// Sincroniza dentro de un mismo proceso, pero solo hay un fichero,
// si lo usan varios procesos habrá condiciones de carrera y errores.
public class Log {
	private static final Log lock = new Log();
	private static final PrintStream log = iniciar();
	
	private static PrintStream iniciar() {
		try {
			return new PrintStream(new FileOutputStream("./log.txt"));
		} catch(IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private Log() {}

	
	public static void loguear(String s) {
		synchronized (lock) {
			log.println(s);
		}
	}
}
