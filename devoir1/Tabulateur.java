import java.util.Arrays;
import java.util.Scanner;

/**
 * Une classe pour le Devoir 1 du IFT1025 Programmation 2, Hiver 2026.
 */
public class Tabulateur {

	/**
	 * Cette fonction prend un tableau de Strings en paramètre et retourne un
	 * nouveau tableau contenant les mêmes éléments, avec une case disponible de
	 * plus.
	 * 
	 * CORRIGEZ CETTE FONCTION SANS TOUCHER AUX AUTRES FONCTIONS
	 * 
	 * @param tab un tableau de Strings
	 * @return un tableau de Strings avec tout contenu de l'entrée, plus une case
	 *         avec la valeur null à la fin. Si l'entrée est null, la fonction
	 *         retourne null aussi.
	 */
	public static String[] agrandirTableau(String[] tab) {
		if (tab == null) {
			return tab;
		}
		int oldLength = tab.length;
		int newLength = oldLength + 1;
		String[] newTable = new String[newLength];
		for (int i = 0; i < oldLength; i++)
			newTable[i] = tab[i];
		return newTable;
	}

	/**
	 * Cette fonction lit des mots sur la ligne de commande et les retourne dans un
	 * tableau de Strings. Chaque "mot" (au sens du programme) est définit comme une
	 * ligne complète, du début de la ligne entrée jusqu'au prochain \n.
	 * 
	 * Ne changez pas cette fonction!
	 * 
	 * @return un tableau avec tous les mots lus sauf "stop".
	 */
	public static String[] lireMots() {
		Scanner s = new Scanner(System.in);

		String[] mots = new String[1];

		String next = s.nextLine();
		while (!next.equalsIgnoreCase("stop")) {
			mots[mots.length - 1] = next;
			mots = agrandirTableau(mots);
			next = s.nextLine();
		}
		s.close();

		return mots;
	}

	/**
	 * Cette fonction prend en paramètre un tableau de mots et retourne un nouveau
	 * tableau contenant ces mots triés en ordre croissant.
	 * 
	 * Ne changez pas cette fonction!
	 * 
	 * @param mots le tableau à trier
	 * @return copie du tableau d'entrée, dont les éléments sont triés
	 */
	public static String[] trier(String[] mots) {
		String[] copy = Arrays.copyOf(mots, mots.length);
		Arrays.sort(copy);
		return copy;
	}


	/**
	 * Fonction principale du programme.
	 * 
	 * Ne changez pas cette fonction!
	 * 
	 * @param args paramètres de ligne de commande
	 */
	public static void main(String[] args) {
		String[] mots = lireMots();

		mots = Arrays.copyOf(mots, mots.length - 1);

		mots = trier(mots);
		for (String m : mots)
			System.out.println(m);

	}
}
