package test;

import tipos.Videojuego;
import tipos.Genero;
import tipos.Plataforma;

public class TestVideojuego {
	public static void main(String[] args) {
		Videojuego v1 = new Videojuego("27", "Minecraft", Genero.SANDBOX, Plataforma.PC, 500, 300, 20);
		Videojuego v2 = new Videojuego("27", "Minecraft", Genero.SANDBOX, Plataforma.PC, 500, 300, 20);
		System.out.println(v1);

		if (v1.equalsID(v2)) {
			System.out.println("ID igual");
		}
	}
}
