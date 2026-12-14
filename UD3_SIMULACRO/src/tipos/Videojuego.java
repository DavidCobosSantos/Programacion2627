package tipos;

public class Videojuego {
	private final String CODIGO;
	private String titulo;
	private Integer minutosJugados;
	private	Boolean completado;
	public Videojuego(String cODIGO, String titulo, Integer minutosJugados, Boolean completado) {
		CODIGO = cODIGO;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}
	public Videojuego(String cODIGO, String titulo) {
		CODIGO = cODIGO;
		this.titulo = titulo;
		this.minutosJugados = 0;
		this.completado = false;
	}
	
	
}
