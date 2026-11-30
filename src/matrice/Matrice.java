package matrice;

public class Matrice {

	static void affiche(int[][] t) {
		for (int i = 0; i < t.length; i++) {
			for (int j = 0; j < t[i].length; j++) {
				System.out.print(t[i][j] + "\t");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) throws InterruptedException {

		// Lire n depuis args ou prendre 10 par défaut
		int n = Integer.parseInt(args.length > 0 ? args[0] : "10");

		// Créer une matrice n×n
		int[][] m = new int[n][n];

		// Tableau pour stocker la somme de chaque ligne
		int[] som = new int[n];

		// Remplir la matrice avec des valeurs aléatoires (0..9)
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = (int) (Math.random() * 10);
			}
		}

		// Afficher la matrice
		affiche(m);

		// Créer et démarrer un thread par ligne
		ThreadSom[] threadSoms = new ThreadSom[n];
		for (int i = 0; i < n; i++) {
			threadSoms[i] = new ThreadSom(m[i], i);
			threadSoms[i].start();
		}

		// Attendre la fin de tous les threads
		for (int i = 0; i < n; i++) {
			threadSoms[i].join();
		}

		// Afficher la somme de chaque ligne et calculer la somme totale
		int total = 0;
		for (int i = 0; i < n; i++) {
			som[i] = threadSoms[i].som;
			System.out.println("Ligne " + i + " -> " + som[i]);
			total += som[i];
		}

		// Affichage du résultat final
		System.out.println("Somme = " + total);
	}

}