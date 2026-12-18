package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {
	private String nombre;
	private List<Videojuego> videojuegos;

	public Ludoteca(String nombre) {
		this.nombre = nombre;
		this.videojuegos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos);
	}

	public Videojuego buscarVideojuego(String codigo) {
		Videojuego res = null;
		for (Videojuego videojuego : videojuegos) {
			if (videojuego.getcodigo().equals(codigo)) {
				res = videojuego;
				break;
			}
		}
		return res;
	}

	public Boolean agregarVideojuego(Videojuego videojuego) {
		Boolean res = false;
		if (videojuego != null && buscarVideojuego(videojuego.getcodigo()) == null) {
			videojuegos.add(videojuego);
			res = true;
		}

		return res;
	}

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> res = new ArrayList<>();
		for (Videojuego v : videojuegos) {
			if (!v.getCompletado()) {
				res.add(v);
			}
		}
		return res;
	}

	public Videojuego masJugado() {
		Videojuego res = null;
		for (Videojuego v : videojuegos) {
			if (res == null || v.getMinutosJugados() > res.getMinutosJugados()) {
				res = v;
			}
		}
		return res;
	}
}
