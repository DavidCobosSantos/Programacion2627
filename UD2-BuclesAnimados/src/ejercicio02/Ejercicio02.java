package ejercicio02;

import java.util.Scanner;

public class Ejercicio02 {
//	02. Rectángulo hueco
//	Dibuja solo el contorno. Las posiciones interiores son espacios.
//	Ejemplo de entrada: 4 filas, 7 columnas
//	Salida esperada:
//	*******
//	*     *
//	*     *
//	*******
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduzca un número de filas: ");
		Integer filas = sc.nextInt();
		System.out.print("Introduzca un número de columnas: ");
		Integer columnas = sc.nextInt();
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				if (i == 0 || i == filas-1 || j == 0 || j == columnas-1 || j==columnas/2 || i==filas/2||i==j||i+j==filas-1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		sc.close();
	}
}
