package test;

import tipos.Coleccion;
import tipos.Genero;
import tipos.Plataforma;
import tipos.Videojuego;
/*
 * Temática: Gestión de una colección de videojuegos entre la clase 
 * contenedora y los objetos de tipo Videojuego.
 * Decisiones de diseño: Se ha puesto toda la lógica de negocio (altas sin duplicados ni nulos, 
 * búsquedas por identificador, filtrados en listas nuevas, cálculos estadísticos y operaciones propias 
 * de la temática) dentro de la clase contenedora para proteger la colección interna, dejando en el 
 * main únicamente las pruebas de funcionamiento.
 */
public class TestTotal {
	public static void main(String[] args) {
		Videojuego v1 = new Videojuego("27", "Minecraft", Genero.SANDBOX, Plataforma.PC, 6300, 136, 136);
		Videojuego v2 = new Videojuego("28", "Hello Neighbor", Genero.HORROR, Plataforma.PC, 5, 30, 12);
		Videojuego v3 = new Videojuego("29", "Geometry Dash", Genero.PLATAFORM, Plataforma.ANDROID_IOS, 1169, 547, 353);
		Videojuego v4 = new Videojuego("30", "Pokemon Púrpura", Genero.RPG, Plataforma.NINTENDO_SWICTH, 20, 0, 0);
		Videojuego v5 = new Videojuego("31", "Halo: Combat Evolved Anniversary", Genero.FPS, Plataforma.XBOX, 845, 44,
				31);
		Videojuego v6 = new Videojuego("32", "Infamous Second Son", Genero.ACTION, Plataforma.PS5, 780, 300, 20);
		Videojuego v7 = new Videojuego("32", "R.E.P.O.", Genero.HORROR, Plataforma.PC, 780, 300, 20);
		Videojuego v8 = new Videojuego(null, "Que juego ha creado willyrex", Genero.ACTION, Plataforma.PS5, 780, 300,
				20);

		Coleccion c = new Coleccion("33", "Pepe");
		Coleccion cVacia = new Coleccion("34", "Pobre");
		System.out.println("----Agregar----");
		c.agregar(v2);
		c.agregar(v3);
		c.agregar(v4);
		c.agregar(v5);
		c.agregar(v1);
		c.agregar(v6);
		c.agregar(v7);
		c.agregar(v8);
		System.out.println(c);
		
		System.out.println("----Buscar Por ID----");
		System.out.println(c.buscarPorId("31"));
		System.out.println(c.buscarPorId("101"));
		
		System.out.println("----Eliminar----");
		System.out.println(c.eliminarPorId("31"));
		System.out.println(c.eliminarPorId("31"));
		
		System.out.println("----Filtro----");
		System.out.println(c.filtrarPorPlataforma(Plataforma.PC));
		System.out.println(c.filtrarPorPlataforma(Plataforma.XBOX));
		
		System.out.println("----Primero Con Mínimo de Horas/EJ3----");
		System.out.println(c.primeroConMinimoHoras(3, 6, 1));
		System.out.println(c.primeroConMinimoHoras(3, 6, 100000));
		
		System.out.println("----Primer Ventana/EJ6----");
		System.out.println(c.primeraVentanaSumarHoras(2, 1180));
		System.out.println(cVacia.primeraVentanaSumarHoras(2, 1180));
		
		System.out.println("----Threshold/EJ7----");
		System.out.println(c);
		System.out.println(c.alternatesAchivements(781));
		System.out.println(cVacia.alternatesAchivements(600));
		
		System.out.println("----Ordenado Horas de Juego----");
		c.ordenadoPorHorasDeJuego();
		cVacia.ordenadoPorHorasDeJuego();
		
		System.out.println("----Media de Horas de Juego----");
		System.out.println(c.calcularMediaHorasJugadasEn());
		System.out.println(cVacia.calcularMediaHorasJugadasEn());
		
		System.out.println("----Mayor de Horas de Juego----");
		System.out.println(c.obtenerMayorHorasJugadas());
		System.out.println(cVacia.obtenerMayorHorasJugadas());
		
		System.out.println("----Actualizar objeto----");
		System.out.println(v1.getHorasJugadas());
		v1.registrarHoras(5);
		System.out.println(v1.getHorasJugadas());
		try {
			v1.registrarHoras(-2);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		System.out.println("----Ampliación----");
		System.out.println(c.buscarPorNombre("Minecraft"));
		System.out.println(cVacia.buscarPorNombre("Minecraft"));
		
		System.out.println("----Clasificar/EJ1----");
		c.clasificarColeccion();
		cVacia.clasificarColeccion();
		
		System.out.println("----Estrellas/EJ2----");
		c.estrellasColeccion();
		cVacia.estrellasColeccion();
		
		System.out.println("----Recursiva/EJ4----");
		System.out.println(c.horasTotales());
		System.out.println(cVacia.horasTotales());
		
		System.out.println("----Logros Casi Crecientes/EJ5----");
		System.out.println(c.logrosCasiCrecientes());
		System.out.println(cVacia.logrosCasiCrecientes());
	}
}
