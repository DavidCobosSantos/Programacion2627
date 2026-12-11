package tipos;

import java.util.ArrayList;
import java.util.List;

public class Coleccion {
	private final String ID;
	private String nombre;
	private List<Videojuego> coleccion;

	public Coleccion(String iD, String nombre) {
		ID = iD;
		this.nombre = nombre;
		this.coleccion = new ArrayList<Videojuego>();
		if (ID == null || ID.isBlank()) {
			throw new IllegalArgumentException("ID null.");
		}
	}

	public List<Videojuego> getColeccion() {
		return new ArrayList<Videojuego>();
	}

	public String getID() {
		return ID;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void agregar(Videojuego obj) {
		Boolean res = true;
		String id = obj.getId();
		for (Videojuego videojuego : coleccion) {
			if (videojuego.equalsID(id) || videojuego.equalsID(obj)) {
				res = false;
				break;
			}
		}
		if (res) {
			coleccion.add(obj);
		}
		System.out.println(res);
	}

	public Videojuego buscarPorId(String id) {
		Videojuego res = null;

		for (Videojuego videojuego : coleccion) {
			if (videojuego.equalsID(id) || videojuego.getId().equals(id)) {
				res = videojuego;
				break;
			}
		}
		return res;
	}

	public Videojuego buscarPorNombre(String nombre) {
		Videojuego res = null;
		for (Videojuego videojuego : coleccion) {
			if (videojuego.getNombre().equals(nombre)) {
				res = videojuego;
				break;
			}
		}
		return res;
	}

	public String eliminarPorId(String id) {
		String res = null;
		Videojuego del = buscarPorId(id);
		if (del == null) {
			res = "No se ha encontrado el juego";
		} else {
			this.coleccion.remove(del);
			res = "Videojuego Eliminado";
		}
		return res;
	}

	public String contarElementos() {
		return "Número de videojuegos: " + this.coleccion.size() + " " + this.toString();
	}

	public List<Videojuego> filtrarPorMasLogros(Integer con) {
		List<Videojuego> lis = new ArrayList<Videojuego>();
		for (Videojuego videojuego : this.coleccion) {
			if (videojuego.getLogros() > con) {
				lis.add(videojuego);
			}
		}
		return lis;
	}

	public List<Videojuego> filtrarPorMenosLogros(Integer con) {
		List<Videojuego> lis = new ArrayList<Videojuego>();
		for (Videojuego videojuego : this.coleccion) {
			if (videojuego.getLogros() < con) {
				lis.add(videojuego);
			}
		}
		return lis;
	}

	public List<Videojuego> filtrarPorLogros(Integer con) {
		List<Videojuego> lis = new ArrayList<Videojuego>();
		for (Videojuego videojuego : this.coleccion) {
			if (videojuego.getLogros() == con) {
				lis.add(videojuego);
			}
		}
		return lis;
	}

	public List<Videojuego> filtrarPorGenero(Genero gen) {
		List<Videojuego> lis = new ArrayList<Videojuego>();
		for (Videojuego videojuego : this.coleccion) {
			if (videojuego.getGenero().equals(gen)) {
				lis.add(videojuego);
			}
		}
		return lis;
	}

	public String filtrarPorPlataforma(Plataforma plat) {
		List<Videojuego> lis = new ArrayList<Videojuego>();
		for (Videojuego videojuego : this.coleccion) {
			if (videojuego.getPlataforma().equals(plat)) {
				lis.add(videojuego);
			}
		}
		if (lis.size() == 0) {
			return "No ha habido coincidencias.";
		}
		return lis + "";
	}

	public void ordenadoPorHorasDeJuego() {
		Boolean ordenado = false;
		while (!ordenado) {
			ordenado = true;
			for (int i = 0; i < coleccion.size() - 1; i++) {
				Videojuego e = coleccion.get(i);
				Videojuego sig = coleccion.get(i + 1);
				if (e.getHorasJugadas() < sig.getHorasJugadas()) {
					coleccion.set(i, sig);
					coleccion.set(i + 1, e);
					ordenado = false;
				}
			}
		}
		for (Videojuego videojuego : coleccion) {
			System.out.println(videojuego);

		}
	}

	public Videojuego primeroConMinimoHoras(Integer inicio, Integer fin, Integer minimo) {
		Videojuego res = null;
		if (minimo <= obtenerMayorHorasJugadas()) {
			for (int i = inicio; i <= fin; i++) {
				if (coleccion.get(i).getHorasJugadas() >= minimo) {
					res = coleccion.get(i);
					break;
				}
			}
		}
		return res;
	}

	public Integer obtenerMayorHorasJugadas() {
		Integer res = null;
		if (coleccion.size() > 0) {
			res = coleccion.get(0).getHorasJugadas();
		}
		for (Videojuego videojuego : coleccion) {
			if (videojuego.getHorasJugadas() > res) {
				res = videojuego.getHorasJugadas();
			}
		}
		return res;
	}

	public Integer horasTotales() {
		return horasTotales(0);
	}

	private Integer horasTotales(Integer cont) {
		Integer res = 0;
		if (cont == coleccion.size()) {
			res = 0;
		} else {
			res = horasTotales(cont + 1) + coleccion.get(cont).getHorasJugadas();
		}
		return res;
	}

	public Integer calcularMediaHorasJugadasEn() {
		Integer res = 0;
		for (Videojuego videojuego : coleccion) {
			res += videojuego.getHorasJugadas();
		}
		if (coleccion.size() > 0) {
			res /= coleccion.size();
		}
		return res;
	}

	public void clasificarColeccion() {
		for (Videojuego videojuego : coleccion) {
			System.out.println(videojuego.clasificar());
		}
	}

	public Boolean logrosCasiCrecientes() {
		Boolean res = true;
		Integer casi = 0;
		for (int i = 0; i <= coleccion.size() - 1; i++) {
			if (coleccion.get(i).getLogros() <= coleccion.get(i + 1).getLogros()) {
				casi++;
				if (casi >= 2) {
					res = false;
					break;
				}
			}
		}
		return res;
	}

	public Integer primeraVentanaSumarHoras(Integer longitud, Integer objetivo) {
		Integer res = -1;
		Integer suma = 0;
		for (int i = 0; i < coleccion.size() - longitud; i++) {
			suma = 0;
			for (int j = 0; j < longitud; j++) {
				suma += coleccion.get(j + i).getHorasJugadas();
			}
			if (suma >= objetivo) {
				res = i;
				break;
			}
		}
		return res;
	}

	public void estrellasColeccion() {
		for (Videojuego videojuego : coleccion) {
			videojuego.estrellas();
		}
	}

	public Boolean alternatesAchivements(Integer threshold) {
		Boolean ans = true;

		for (int i = 0; i < coleccion.size() - 1; i++) {
			if ((coleccion.get(i).getLogros() <= threshold && coleccion.get(i + 1).getLogros() <= threshold)
					&& (coleccion.get(i).getLogros() >= threshold && coleccion.get(i + 1).getLogros() >= threshold)) {
				ans = false;
				break;
			}
		}

		return ans;
	}

	@Override
	public String toString() {
		System.out.println("Colección [ID=" + ID + ",Nombre=" + nombre + "]");
		for (Videojuego videojuego : coleccion) {
			System.out.println(videojuego);

		}
		return " ";
	}

}
