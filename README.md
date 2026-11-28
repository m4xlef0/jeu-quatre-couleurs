# Jeu des quatre couleurs

Projet Java réalisé dans le cadre des TP de Conception et Programmation Objet (EPF, 2e année, 2026-2027).

## Contexte

Le jeu des quatre couleurs est un jeu d'alignement pour deux joueurs. Chaque joueur a sa propre grille de 4x4 cases. À chaque tour, deux pions sont tirés au sort parmi quatre couleurs (rouge, vert, jaune, bleu) : un joueur choisit un pion et le place dans sa grille, l'autre joueur place le pion restant dans la sienne. Les rôles s'inversent au tour suivant.

Quand un joueur aligne 4 pions de la même couleur (ligne, colonne ou diagonale), il gagne la médaille de cette couleur et sa grille se vide. Le premier qui a les 4 médailles gagne. Si la grille d'un joueur se remplit sans alignement, il perd.

## Objectifs

- Partie 1 : faire jouer un joueur seul, tout dans le `main` (tableaux, saisies, conditions, boucles).
- Partie 2 : créer une classe `Joueur` pour faire jouer deux humains l'un contre l'autre (classes, objets, méthodes).
- Partie 3 : permettre à un joueur de jouer contre l'ordinateur, avec une vraie stratégie.

## Fonctionnalités réalisées

- Choix du mode au lancement : deux joueurs humains, ou un joueur contre l'ordinateur.
- Tirage au sort de deux pions à chaque tour, affichés avec leur nom (ex. « Rouge (1) et Bleu (4) »).
- Choix du pion et de la case (ligne puis colonne, de 1 à 4), avec vérification des saisies : case occupée, hors grille, valeur qui n'est pas un nombre.
- Détection des alignements en ligne, en colonne et sur les deux diagonales.
- Attribution des médailles et vidage de la grille après un alignement.
- Détection de la fin de partie (4 médailles ou grille pleine) et affichage du gagnant, des grilles et des médailles.
- Ordinateur avec une stratégie : il donne un score à chaque case selon les lignes qu'elle fait avancer, termine un alignement dès qu'il peut, et choisit le pion qui l'aide le plus tout en aidant le moins possible son adversaire.

## Technologies utilisées

- Java (JDK 17 ou plus récent, pour `Random.nextInt(min, max)`)
- NetBeans (projet en mode console)
- Git et GitHub pour le suivi des versions

## Structure du projet

```
jeu-quatre-couleurs/
├── src/tpjeu/
│   ├── TPJeu.java      programme principal
│   └── Joueur.java     classe Joueur (grille, médailles, méthodes de jeu, IA)
├── nbproject/          fichiers du projet NetBeans
├── build.xml
├── manifest.mf
└── README.md
```

## Ouvrir et exécuter le projet

**Avec NetBeans**

1. Télécharger le dépôt : bouton vert « Code » puis « Download ZIP », et le dézipper (ou `git clone` avec l'adresse du dépôt).
2. Dans NetBeans : File → Open Project, puis sélectionner le dossier du projet.
3. Lancer avec le bouton Run (flèche verte) ou F6. Le jeu se joue dans la fenêtre Output.

**En ligne de commande**

```
javac -d out src/tpjeu/*.java
java -cp out tpjeu.TPJeu
```

## Version rendue

La version rendue correspond au tag `v1.0` du dépôt.
