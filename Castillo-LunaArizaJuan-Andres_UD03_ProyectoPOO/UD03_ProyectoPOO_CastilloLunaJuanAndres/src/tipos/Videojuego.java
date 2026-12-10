package tipos;

import java.util.Objects;

public class Videojuego {
	private final String ID;
	private String nombre;
	private Genero genero;
	private Plataforma plataforma;
	private Integer horasJugadas;
	private final Integer LOGROS_TOTALES;
	private Integer logros;

	public Videojuego(String id, String nombre, Genero genero, Plataforma plataforma, Integer horasJugadas,
			Integer logrosTotales, Integer logros) {

		this.ID = id;
		this.nombre = nombre;
		this.genero = genero;
		this.plataforma = plataforma;
		this.horasJugadas = horasJugadas;
		this.LOGROS_TOTALES = logrosTotales;
		this.logros = logros;
		if (horasJugadas < 0) {
			throw new IllegalArgumentException("Horas negativas.");
		}
		if (logros < 0) {
			throw new IllegalArgumentException("Logros negativos.");
		}

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public Plataforma getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(Plataforma plataforma) {
		this.plataforma = plataforma;
	}

	public Integer getHorasJugadas() {
		return horasJugadas;
	}

	public void setHorasJugadas(Integer horasJugadas) {
		this.horasJugadas = horasJugadas;
	}

	public Integer getLogros() {
		return logros;
	}

	public void setLogros(Integer logros) {
		this.logros = logros;
	}

	public String getId() {
		return ID;
	}

	public Integer getLogrosTotales() {
		return LOGROS_TOTALES;
	}

	// Metodo para actualizar las horas jugadas.

	public void registrarHoras(Integer horasNuevas) {
		if (horasNuevas < 0) {
			throw new IllegalArgumentException("Horas nuevas negativas.");
		}
		horasJugadas += horasNuevas;
	}

	// Metodo para actualizar los logros

	public void registrarLogros(Integer logrosNuevos) {
		if (logrosNuevos < 0) {
			throw new IllegalArgumentException("Logros nuevos negativos.");
		}
		logros += logrosNuevos;
	}

	// Metodo para calcular los logros que nos quedan por conseguir

	public Integer getLogrosRestantes() {
		return LOGROS_TOTALES - logros;
	}

	@Override
	public String toString() {
		return "Videojuego [Nombre=" + nombre + ", Horas jugadas=" + horasJugadas + ", Logros=" + logros + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(ID, LOGROS_TOTALES, genero, horasJugadas, logros, nombre, plataforma);
	}

	public boolean equalsID(Object obj) {
		if (this == obj) // detecta si es igual
			return true;
		if (obj == null)// detecta si es null
			return true;
		if (getClass() != obj.getClass())
			return false;
		Videojuego other = (Videojuego) obj;
		return Objects.equals(ID, other.ID);
	}

	public String clasificar() {
		String res = null;
		if (this.getHorasJugadas() == 0) {
			res = "No has Jugado.";
		} else {
			if (this.getLogrosRestantes() == 0) {
				res = "Platinado.";
			} else if (this.getLogros() == this.getLogrosTotales() / 2) {
				res = "Vas por la mitad.";
			} else if (this.getLogros() == 0) {
				res = "No tienes logros.";
			} else {
				res = "Aún te falta para el platino.";
			}
		}
		return res;
	}

	public void estrellas() {
		if (this.getLogros() == 0) {
			System.out.print(this.getNombre() + ": ");
			System.out.println();
		} else {
			Double cont = (double) this.getLogros() / this.getLogrosTotales();
			System.out.print(this.getNombre() + ": ");
			for (int i = 0; i <= cont * 5; i++) {

				System.out.print("*");
			}
			System.out.println();
		}
	}

	public boolean equalsIDNoNull(Object obj) {
		if (this == obj) // detecta si es igual
			return true;
		if (obj == null)// detecta si es null
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuego other = (Videojuego) obj;
		return Objects.equals(ID, other.ID);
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
		return Objects.equals(ID, other.ID) && Objects.equals(LOGROS_TOTALES, other.LOGROS_TOTALES)
				&& genero == other.genero && Objects.equals(horasJugadas, other.horasJugadas)
				&& Objects.equals(logros, other.logros) && Objects.equals(nombre, other.nombre)
				&& plataforma == other.plataforma;
	}

}
