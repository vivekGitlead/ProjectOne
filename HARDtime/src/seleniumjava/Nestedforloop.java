package seleniumjava;

public class Nestedforloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k = 0;

		for (int i = 0; i < 3; i++) {

			for (int j = 0; j < 3; j++) {

				System.out.print(k + " ");

				k = k + 1;
			} // inner forloop

			System.out.println();

		} // outer forloop

	}

}
