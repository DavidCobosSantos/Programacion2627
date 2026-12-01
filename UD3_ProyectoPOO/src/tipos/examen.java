package tipos;

public class examen {
	public static void main(String[] args) {
		Integer n = 5;
		Integer cont = 1;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i==j) {
					System.out.print("1");
				}else if (cont % 2 !=0) {
					if (i==j-cont) {
						System.out.print("0");
					}
				}else if (cont % 2 ==0) {
					if (i==j-cont) {
						System.out.print("1");
					}
				} 
			}
			System.out.println();
		}
	}

}
