package Cliente;

abstract class EstadoApp {
	protected final AppPacman app;
	protected final ServicioRenderizador renderizador;
	
	// Pre: app != null, renderizador != null
	// Post: crea un estado de EstadoApp asociado a la app y renderizador dados.
	protected EstadoApp(AppPacman app, ServicioRenderizador renderizador) {
		this.app = app;
		this.renderizador = renderizador;
	}
	
	// Pre: No hay predondición.
	// Post: ejecuta una iteración del estado actual de la aplicación y devuelve el siguiente estado a ejecutar.
	public abstract EstadoApp ejecutar();
}
