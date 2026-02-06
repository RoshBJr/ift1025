

**Objectif** : classes vs instances, constructeurs, appels de méthodes, `this` (désambiguïsation), et un dernier crochet sur `static` (méthodes/attributs de classe). 

**Fil rouge** : on transforme `CurrencyTools` (utilitaires statiques du bloc 1) en un mini-design OO :
- La classe `Money` encapsule (montant + devise)
- La classe `CurrencyConverter` encapsule (taux + devise de base)
- On termine par : "certaines choses appartiennent à la classe": utilisation de `static` dans `Money`

---

## Ex 1: Classe `Money` : état, constructeur, `toString`

### Énoncé

Créer un fichier `Money.java` :

**Spécifications**
- Attributs publics (pour rester simple) :
  - `public double amount;`
  - `public String currency;`
- Constructeur :
  - `public Money(double amount, String currency) { ... }`
- Méthode :
  - `public String toString()` qui affiche quelque chose de clair, ex: `"10.0 USD"`

**Exemple de test dans `main` (dans une autre classe, par exemple `CurrencyMain`)**
```java
Money m = new Money(10, "usd");
System.out.println(m);
````

### Indices et leçons appris

* Une classe est un type. `Money` devient un nouveau type.
* `this` pointe l’instance qu’on initialise.
* Le constructeur impose une création "complète" : pas de `new Money()` incomplet.

---

## Exe 2: Classe `CurrencyConverter` : encapsuler les taux et devise de base

### Énoncé

Créer `CurrencyConverter.java`.

**Spécifications**

* Attributs :

  * `public String baseCurrency;`  (nous allons supposer que c'est toujours egal à `"CAD"`)
  * `public double usdToCad;`
  * `public double eurToCad;`
* Constructeur qui initialise ces champs (inclure une paramètre pour base, même si c'est toujours `"CAD"`).
* Méthode d’instance :

  * `public double rateToBase(String currency)` : retourne le taux vers la devise de base (ici CAD).
  * pour devise inconnue, retourne`Double.NaN`

**Test**

```java
CurrencyConverter cc = new CurrencyConverter("CAD", 1.35, 1.47);
System.out.println(cc.rateToBase("USD"));
```

### Indices et leçons appris

* Une instance de convertisseur = un “contexte” de taux.
* `this.usdToCad`: chaque convertisseur peut avoir ses propres taux.

---

## Ex 3: Conversion OO : `convertToCad(Money m)` et piège `this`

### Énoncé

Ajouter à `CurrencyConverter` une méthode :

```java
public Money toCad(Money m)
```

Règles :

* normaliser la devise avant de choisir le taux avec une méthode sécondaire normalizeCurrency (voir ci-dessous)
* si inconnu, retourner `new Money(Double.NaN, this.baseCurrency)`
* sinon, retourner un **nouvel objet** Money en CAD

**Important :** introduire volontairement un risque d’ambiguïté :

* créer une méthode `normalizeCurrency(String currency)`
* et utiliser `this` si nécessaire dans le code

**Test**


CurrencyConverter cc = new CurrencyConverter("CAD", 1.35, 1.47);
Money a = new Money(10, " usd ");
Money cad = cc.toCad(a);
System.out.println(cad);
```


### Indices et leçons appris

* On encapsule la logique : `cc.toCad(m)` au lieu de `toCad(amount, currency)`.
* "Créer un nouvel objet" évite des effets de bord.
* `this` = l’instance *réceptrice* de l’appel (`cc`).

---

## Ex 4: Tableaux d’objets : moyenne de paiements `Money[]`

### Énoncé

Imaginons que ce convertisseur va être utilisé pour calculer la moyenne d'un ensemble de paiements.

Ajouter à `CurrencyConverter` la méthode:

```java
public double avgInCad(Money[] payments)
```

Règles :

* si le tableau `null` ou vide, retourner `Double.NaN`
* chaque élément peut être `null` (piège volontaire) :

  * si `payments[i] == null`, ignorer ou retourner `Double.NaN` (choisir une politique et l’assumer)
* convertir chaque paiement en CAD via `toCad`

**Test**

```java
Money[] batch = new Money[] {
    new Money(10, "USD"),
    new Money(20, " usd "),
    new Money(30, "USD")
};
System.out.println(cc.avgInCad(batch));
```

### Indices et leçons appris

* Tableau d’objets = tableau de **références** (possibles `null`).
* Qu'est-ce qui se passe dans le modèle mémoire (stack et heap)?
* Les signatures deviennent plus propres : on passe un objet cohérent.

---

## Ex 5: `static` : ce qui appartient à la classe `Money`

### Énoncé

On veut un affichage cohérent partout : symbole, nombre de décimales, normalisation.
Ce n’est pas une propriété d’une instance : c’est commun à toutes.

Dans la classe `Money`, ajouter :

1. Un attribut de classe :

```java
public static final int DEFAULT_DECIMALS = 2;
```

2. Une méthode **statique** utilitaire :

```java
public static String symbolFor(String currency)
```

* currency normalisée en majuscules, trim
* `"CAD"` et `"USD"` devraient affichés comme `"$"`
* `"EUR"`, comme `"E"` (ou `"€"` si vous le préférez.)
* autre devise (inconnu), comme `"?"` (ou un emoji comme 💰! Java est Unicode!)

3. Modifier `toString()` pour utiliser `symbolFor` et afficher 2 décimales :

* ex: `"$13.50 CAD"` ou `"E12.00 EUR"` (choisissez un format simple et restez constant)

**Tests**

```java
Money x = new Money(12.5, " eur ");
System.out.println(x);  // doit afficher avec E (ou €)
System.out.println(Money.symbolFor("usd"));
System.out.println(Money.DEFAULT_DECIMALS);
```

### Indices et leçons appris

* **Instance** : ce qui varie d’un objet à l’autre (`amount`, `currency`).
* **Static** : ce qui est partagé par *toutes* les instances (symboles, constantes, utilitaires).
* Formule à marteler :
  **instance methods agissent *comme* un object; static methods act *sur* des objets.**
* Bonus : `Money.symbolFor(...)` montre l’appel via la classe, pas via une instance.

---

### Mini-méthode main pour démontrer le résultat

```java
public class Demo2 {
    public static void main(String[] args) {
        CurrencyConverter cc = new CurrencyConverter("CAD", 1.35, 1.47);

        Money a = new Money(10, " usd ");
        Money b = new Money(15, "EUR");
        Money c = new Money(7.5, "cad");

        System.out.println("a -> " + cc.toCad(a));
        System.out.println("b -> " + cc.toCad(b));
        System.out.println("c -> " + cc.toCad(c));

        Money[] batch = new Money[] { a, b, c };
        System.out.println("avg (CAD) = " + cc.avgInCad(batch));

        System.out.println("symbol usd = " + Money.symbolFor("usd"));
        System.out.println("decimals = " + Money.DEFAULT_DECIMALS);
    }
}
```

