package pa.dados;

/**
 * Main de prueba para Dados. Es solo para uso local: no se entrega.
 */
public class DadosMain {

	public static void main(String[] args) {
		// { cantidadDados, sumaObjetivo, esperado }
		int[][] casos = {
				// Ejemplos de la consigna
				{ 3, 3, 1 }, { 3, 7, 15 }, { 3, 10, 27 }, { 3, 12, 25 }, { 3, 18, 1 },
				// Valores de la tabla hecha a mano
				{ 1, 6, 1 }, { 2, 7, 6 }, { 2, 10, 3 }, { 4, 10, 80 }, { 5, 10, 126 }, { 6, 10, 126 }, { 0, 0, 0 },
				// Sumas imposibles
				{ 3, 2, 0 }, { 3, 19, 0 }, { 3, 0, 0 }, { 3, -1, 0 }, { 1, 7, 0 }, { 6, 1000000, 0 } };

		int fallos = 0;
		for (int[] c : casos) {
			int obtenido = Dados.calcularCombinaciones(c[0], c[1]);
			boolean ok = obtenido == c[2];
			if (!ok) {
				fallos++;
			}
			System.out.printf("%s calcularCombinaciones(%d, %d) -> %d (esperado %d)%n", ok ? "OK   " : "FALLA", c[0],
					c[1], obtenido, c[2]);
		}
		System.out.println(fallos == 0 ? "\nTodos los casos pasaron." : "\nFallaron " + fallos + " casos.");
	}
}
