package tipos;

import java.util.Objects;

public class Videojuego {
	private final String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;

	public Videojuego(String cODIGO, String titulo, Integer minutosJugados, Boolean completado) {
		codigo = cODIGO;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}

	public Videojuego(String cODIGO, String titulo) {
		this(cODIGO, titulo, 0, false);
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getcodigo() {
		return codigo;
	}

	public Integer getMinutosJugados() {
		return minutosJugados;
	}

	public Boolean getCompletado() {
		return completado;
	}

	public void jugar(Integer minutos) {
		if (minutos > 0 && !completado) {
			minutosJugados += minutos;
		}
	}

	public void completar() {
		completado = true;
	}

	public Double getHorasJugadas() {
		return minutosJugados/60.0;
	}

	@Override
	public String toString() {
		return "Videojuego [CODIGO=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuego other = (Videojuego) obj;
		return Objects.equals(codigo, other.codigo);
	}
	
}