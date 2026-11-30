package matrice;

public class ThreadSom extends Thread {

	private int[] t; // ligne de la matrice
	private int numLigne; // numéro (index) de la ligne
	int som = 0; // somme calculée par ce thread

	public ThreadSom(int[] t, int numLigne) {
		super("T-Ligne-" + numLigne); // nom explicite du thread
		this.t = t;
		this.numLigne = numLigne;
	}

	@Override
	public void run() {

		// Debut du traitement

		System.out.println("[START] " + getName() + " -> traite la ligne " + numLigne);

		for (int i = 0; i < t.length; i++) {
			som += t[i];

			try {
				Thread.sleep(2);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		// Fin du traitement

		System.out.println("[END] " + getName() + " -> ligne " + numLigne + " somme = " + som);
	}

}