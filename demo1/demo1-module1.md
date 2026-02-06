# Démo 1 - Module 1

Objectif: faire pratiquer le Module 1 Intro Java (vs Python) : 5 exercices (difficulté croissante)

Accents: 
- fonctions/signatures
- tableaux 2D
- comparaisons lexicographiques
- `indexOf`
- conversions String/primitifs, 
- args` (ligne de commande)
- Scanner avancé (`nextLine`)
- petits cas d’erreurs runtime.



---

## Ex 1: IDE Java (10–12 min)
### But
Mettre tout le monde capable de: créer un projet, créer une classe, exécuter, lire erreurs, configurer arguments.

### Auxiliaire démonstre
1) **Créer un projet**
- New Project Java”, choisir version du JDK
- Nom: `demo-module1`, dossier local.

2) **Structure minimale**
- Créer un package `demo`.
- Créer une classe `Hello.java`.
- Coller et exécuter exemple hello world (réparer déclaration de package si necessaire):

```java
public class Hello {
  public static void main(String[] args) {
    System.out.println("Hello, Java!");
  }
}
````

3. **Où regarder quand ça casse**

* Montrer: messages de compilation (ligne, colonne).
* Ex: enlever un `;` et relancer, puis lire le message.

4. **Configuration “Run”**

* Ouvrir la config d’exécution (Run/Debug configurations).
* Ajouter des arguments de ligne de commande: `Alice 3 10`
* Vérifier que `args` reçoit bien ces valeurs:

```java
import java.util.Arrays;

public class ArgsEcho {
  public static void main(String[] args) {
    System.out.println(Arrays.toString(args));
  }
}
```

5. **Debug (mini)**

* Mettre un breakpoint sur `println`.
* Step over / resume (30 secondes, juste pour démystifier).

Sortie attendue avec args: `[Alice, 3, 10]`

---

## Ex 2: Fonctions: signature et décomposition (8–10 min)

### But

Pratiquer: écrire des fonctions (pour l'instant, tout est `static`), types de retour, signature = nom + types des paramètres.

### Énoncé

Écrire un programme `MathTools` qui:

* implémente les méthodes `carre(int x)`, `max3(int a, int b, int c)`, `estPair(int n)`
* lit 3 entiers via `Scanner`
* affiche: carré du premier, max des 3, et si le troisième est pair.

### Squelette

```java
import java.util.Scanner;

public class MathTools {

  public static int carre(int x) {
    // TODO
    return 0;
  }

  public static int max3(int a, int b, int c) {
    // TODO (utiliser Math.max)
    return 0;
  }

  public static boolean estPair(int n) {
    // TODO
    return false;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();

    System.out.println("carre(a) = " + carre(a));
    System.out.println("max3 = " + max3(a, b, c));
    System.out.println("c est pair? " + estPair(c));
  }
}
```

### Indices

* Rappeler: chaque fonction a un **type de retour** (ou `void`).
* Rappeler: la signature de `max3(int,int,int)` est différente de, par exemple `max3(double,double,double)`.

---

## Ex 3: `Scanner` piège classique: `nextInt()` puis `nextLine()` (8–10 min)

### But

Faire vivre un bug réel: le `\n` restant dans le buffer.
C'est une piège que vous allez rencontrer tôt ou tard :) 

### Énoncé

Lire:

1. un entier `age` avec `nextInt()`
2. une ligne de texte `nomComplet` avec `nextLine()`.

Afficher: 
- `Bonjour <nomComplet>, âge <age>`.
- 
### Démo du bug

```java
import java.util.Scanner;

public class ScannerTrap {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Age? ");
    int age = sc.nextInt();

    System.out.print("Nom complet? ");
    String nom = sc.nextLine(); // BUG: lit la fin de ligne

    System.out.println("Bonjour " + nom + ", âge " + age);
  }
}
```

### Indices

* Expliqué en 1 phrase: `nextInt()` laisse le `\n`, donc `nextLine()` lit une ligne vide.

---

## Ex 4: String “outils”: `compareTo`, `equalsIgnoreCase`, `indexOf` (10–12 min)

### But

Pratiquer des opérations de recherche/ordre sur String.

### Énoncé

Écrire le programme`StringLab` qui:

* lit deux mots `s1` et `s2` (via `Scanner.nextLine()`)
* affiche:

  1. s’ils sont égaux **sans tenir compte de la casse**
  2. lequel vient avant l’autre selon `compareToIgnoreCase`
  3. si `s1` contient `s2` (position avec `indexOf`, ou `-1`)

### Squelette

```java
public class StringLab {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		exemple1(s1, s2);
		exemple2(s1, s2);
		exemple3(s1, s2);
	}

	private static void exemple1(String s1, String s2) {
		boolean b = false;
		// TODO: changer la valeur de b en utilisant String.equalsIgnoreCase()
		System.out.println("egal ignore casse? " + b);
	}

	private static void exemple2(String s1, String s2) {
		int cmp = 0;
		// TODO: changer la valeur de cmp en utilisant String.compareToIgnoreCase()

		/* TODO: pour chaqune des cas suivants, choisir entre:
		 * System.out.println("meme ordre (egal)"); 
		 * System.out.println("s1 avant s2");
		 * System.out.println("s1 apres s2");
		 */
		if (cmp == 0)
			System.out.println();
		else if (cmp < 0)
			System.out.println();
		else
			System.out.println();
	}

	private static void exemple3(String s1, String s2) {
		int pos = 0;
		//TODO changer la valeur de pos en utilisant String.indexOf()
		System.out.println("position de s2 dans s1 = " + pos);
	}

}
```


### Indices

* Si `pos == -1`, sous-chaîne absente.
* `compareTo` retourne un int: seul le signe compte.

---

## Ex 5: “Mini-programme” args, parsing, 2D array (15–20 min)

### But

Assembler plusieurs concepts: `args`, conversion `parseInt`, tableaux 2D, boucles, calcul.
C’est le premier vrai “petit outil” Java.

### Énoncé

Écrire `GridStats` qui prend sur la ligne de commande:

* `rows cols` puis `rows*cols` nombres entiers.
  Le programme:

1. construit une grille `int[][]`
2. affiche la grille proprement
3. affiche la somme de chaque ligne et la somme totale.

Exemple d’exécution:

```
java GridStats 2 3 1 2 3 4 5 6
```

Grille:

```
1 2 3
4 5 6
```

Sommes lignes: `6` puis `15`, total `21`.

### Squelette (avec TODO)

```java
public class GridStats {
    public static void main(String[] args) {

        // TODO 1: lire le nombre de lignes depuis args
        int rows = /* ??? */;

        // TODO 2: lire le nombre de colonnes depuis args
        int cols = /* ??? */;

        // TODO 3: créer une grille 2D de taille rows x cols
        int[][] g = /* ??? */;

        // TODO 4: remplir la grille avec les valeurs dans args
        // Indice dans args où commencent les valeurs
        int k = /* ??? */;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // TODO 4a: lire un entier depuis args et le placer dans g[i][j]
            }
        }

        // TODO 5: calculer et afficher les sommes
        int total = /* ??? */;

        for (int i = 0; i < rows; i++) {
            int sommeLigne = /* ??? */;

            for (int j = 0; j < cols; j++) {
                // TODO 5a: afficher g[i][j]
                
                // TODO 5b: afficher un espace si ce n'est pas la fin de la ligne
                
                // TODO 5c: ajouter g[i][j] à sommeLigne
            }

            // TODO 5d: passer à la ligne suivante

            // TODO 5e: afficher la somme de la ligne

            // TODO 5f: ajouter sommeLigne à total
        }

        // TODO 6: afficher la somme totale
    }
}

```


### Indices

* `args` contient des `String`, donc utiliser `Integer.parseInt`.
* `args[0]` et `args[1]` définissent le nombre de lignes (`rows`) et le nombre de colonnes (`cols`).
* Les valeurs de la grille sont données après ces deux command-line arguments.
* Un tableau 2D se parcourt avec **deux boucles imbriquées**.
* Les sommes peuvent être calculées **en même temps** que l’affichage.


### Extensions (si certains finissent tôt)

* Valider le nombre d’arguments
* Ajouter le max global / max par ligne.


