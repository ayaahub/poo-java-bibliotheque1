# Gestion d'une bibliothèque (POO en Java)

Mini-projet réalisé pour m'entraîner à la programmation orientée objet en Java (chapitre 2).
Il modélise des livres et des romans dans une petite bibliothèque.

## Concepts utilisés

- **Classe, objet, constructeur** : classe `Livre` avec les attributs `titre`, `auteur` et `prix`.
- **Encapsulation** : attributs `private`, getters et setter. Le setter du prix lance une
  `IllegalArgumentException` si le prix est inférieur ou égal à 0.
- **`static` et `final`** : compteur `nbLivres` qui compte les livres créés, et constante `DUREE_EMPRUNT = 14` jours.
- **Héritage** : `Roman` hérite de `Livre` (`extends`) et ajoute un `genre`, avec `super(...)`.
- **Redéfinition** : `afficher()` est redéfinie dans `Roman` avec `@Override`.
- **Polymorphisme** : un tableau `Livre[]` contient des `Livre` et des `Roman`, et chaque objet
  affiche sa propre version de `afficher()`.
- **Méthode statique** : `total(Livre[] livres)` calcule la somme des prix.

## Structure du projet

```
src/
├── Livre.java   # classe de base
├── Roman.java   # classe fille de Livre
└── Main.java    # programme de test
```

## Lancer le programme

1. Cloner le dépôt :
   `git clone https://github.com/ayaahub/poo-java-bibliotheque1.git`
2. Ouvrir le dossier dans IntelliJ IDEA.
3. Exécuter la classe `Main`.

La console affiche les livres, le nombre de livres créés, puis le total des prix.

## Prochaines étapes

- [ ] Menu interactif avec `Scanner`
- [ ] Classe abstraite et interface `Empruntable`
- [ ] Version web (HTML, CSS, JavaScript)
~~~~
## Auteur

[Votre prénom] - étudiant(e) en [votre