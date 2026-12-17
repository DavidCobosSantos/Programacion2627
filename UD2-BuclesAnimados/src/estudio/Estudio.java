package estudio;

public class Estudio {
	public static void pintura(Integer num) {
		for (int i = 0; i < num; i++) {
			for (int j = 0; j < num; j++) {
				if (i+j==num-1||j==num-1||i==num-1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
