/*
 * Maxence LEFORESTIER
 * Victoire BLAIN
 * Groupe : CB
 * TP Jeu des quatre couleurs
 * Rôle : classe représentant un joueur et sa grille
 * Septembre-Novembre 2026
 */
package tpjeu;

import java.util.Scanner;
import java.util.Random;

/**
 * @author VictoireBlain MaxenceLeforestier
 */
public class Joueur {

    // couleurs des pions
    public static final int ROUGE = 1;
    public static final int VERT = 2;
    public static final int JAUNE = 3;
    public static final int BLEU = 4;

    // un seul Scanner et un seul Random pour tout le programme
    private static Scanner sc = new Scanner(System.in);
    private static Random gen = new Random();

    private String pseudo;      // pseudo du joueur
    private boolean humain;     // true si humain, false si ordinateur
    private int[][] grille;     // grille de jeu (0 = case vide)
    private boolean medRouge;   // médaille rouge gagnée ou non
    private boolean medVerte;
    private boolean medJaune;
    private boolean medBleue;
    private int nbreVides;      // nombre de cases vides de la grille

    // constructeur d'un joueur humain
    public Joueur(String pseudo) {
        this.pseudo = pseudo;
        humain = true;
        grille = new int[4][4];
        nbreVides = 16;
        medRouge = false;
        medVerte = false;
        medJaune = false;
        medBleue = false;
    }

    public String getPseudo() {
        return pseudo;
    }

    public boolean estHumain() {
        return humain;
    }

    // ---------------------------------------------------------------
    // Méthodes utilitaires
    // ---------------------------------------------------------------

    // renvoie le nom d'une couleur, par exemple "Rouge (1)"
    public static String nomCouleur(int coul) {
        String nom = "";
        switch (coul) {
            case ROUGE:
                nom = "Rouge (1)";
                break;
            case VERT:
                nom = "Vert (2)";
                break;
            case JAUNE:
                nom = "Jaune (3)";
                break;
            case BLEU:
                nom = "Bleu (4)";
                break;
        }
        return nom;
    }

    // lit un entier au clavier en redemandant si la saisie n'est pas un nombre
    private static int lireEntier() {
        while (!sc.hasNextInt()) {
            System.out.println("Il faut taper un nombre :");
            sc.next();
        }
        return sc.nextInt();
    }

    // lit une ligne de texte au clavier (utilisée par le programme principal)
    public static String lireLigne() {
        return sc.nextLine().trim();
    }

    // indique si le joueur possède déjà la médaille de cette couleur
    private boolean aMedaille(int coul) {
        boolean res = false;
        if (coul == ROUGE) {
            res = medRouge;
        }
        if (coul == VERT) {
            res = medVerte;
        }
        if (coul == JAUNE) {
            res = medJaune;
        }
        if (coul == BLEU) {
            res = medBleue;
        }
        return res;
    }

    // ---------------------------------------------------------------
    // Méthodes du schéma UML (partie 2)
    // ---------------------------------------------------------------

    // affiche la grille et les médailles du joueur
    public void afficher() {
        System.out.println("Grille de " + pseudo + " :");
        System.out.println("   1 2 3 4");
        for (int i = 0; i < 4; i++) {
            System.out.print((i + 1) + "  ");
            for (int j = 0; j < 4; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Médailles -> Rouge : " + medRouge
                + " | Verte : " + medVerte
                + " | Jaune : " + medJaune
                + " | Bleue : " + medBleue);
        System.out.println("Cases vides : " + nbreVides);
    }

    // le joueur choisit une des deux couleurs tirées au sort
    public int choixCouleur(int[] tabCoul) {
        System.out.println(pseudo + ", quel pion choisis-tu ? ("
                + tabCoul[0] + " ou " + tabCoul[1] + ")");
        int coul = lireEntier();
        while (coul != tabCoul[0] && coul != tabCoul[1]) {
            System.out.println("Choix invalide. Tape "
                    + tabCoul[0] + " ou " + tabCoul[1] + " :");
            coul = lireEntier();
        }
        return coul;
    }

    // le joueur place un pion de la couleur coul dans sa grille
    // renvoie les coordonnées (indices de 0 à 3) de la case choisie
    public int[] placeCouleur(int coul) {
        int[] tabCoord = new int[2];
        boolean caseLibre = false;

        while (!caseLibre) {
            System.out.println(pseudo + ", quelle case choisis-tu pour le pion "
                    + nomCouleur(coul) + " (ligne puis colonne entre 1 et 4) ?");
            int lig = lireEntier();
            int col = lireEntier();

            if (lig >= 1 && lig <= 4 && col >= 1 && col <= 4) {
                if (grille[lig - 1][col - 1] == 0) {
                    caseLibre = true;
                    grille[lig - 1][col - 1] = coul;
                    nbreVides = nbreVides - 1;
                    tabCoord[0] = lig - 1;
                    tabCoord[1] = col - 1;
                } else {
                    System.out.println("Cette case est déjà occupée !");
                }
            } else {
                System.out.println("En dehors de la grille ! Choisis entre 1 et 4.");
            }
        }
        return tabCoord;
    }

    // vérifie si le pion posé en tabCoord forme un alignement de 4
    // si oui, donne la médaille correspondante et renvoie true
    public boolean verifAligne(int[] tabCoord) {
        int l = tabCoord[0];
        int c = tabCoord[1];
        int coul = grille[l][c];
        boolean alignement;

        // ligne l
        alignement = grille[l][0] == coul && grille[l][1] == coul
                && grille[l][2] == coul && grille[l][3] == coul;

        // colonne c
        if (!alignement) {
            alignement = grille[0][c] == coul && grille[1][c] == coul
                    && grille[2][c] == coul && grille[3][c] == coul;
        }

        // diagonale principale (seulement si le pion est dessus)
        if (!alignement && l == c) {
            alignement = grille[0][0] == coul && grille[1][1] == coul
                    && grille[2][2] == coul && grille[3][3] == coul;
        }

        // autre diagonale
        if (!alignement && l + c == 3) {
            alignement = grille[0][3] == coul && grille[1][2] == coul
                    && grille[2][1] == coul && grille[3][0] == coul;
        }

        if (alignement) {
            System.out.println("BRAVO " + pseudo + " ! Alignement de "
                    + nomCouleur(coul) + " !");
            if (aMedaille(coul)) {
                System.out.println("Tu avais déjà cette médaille.");
            } else {
                System.out.println("Tu gagnes la médaille " + nomCouleur(coul) + ".");
            }
            if (coul == ROUGE) {
                medRouge = true;
            }
            if (coul == VERT) {
                medVerte = true;
            }
            if (coul == JAUNE) {
                medJaune = true;
            }
            if (coul == BLEU) {
                medBleue = true;
            }
        }
        return alignement;
    }

    // vide la grille du joueur
    public void videGrille() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                grille[i][j] = 0;
            }
        }
        nbreVides = 16;
        System.out.println("La grille de " + pseudo + " a été vidée.");
    }

    // le joueur pose un pion de couleur coul (humain ou ordinateur),
    // puis on vérifie l'alignement et on vide la grille si besoin
    private void jouerPion(int coul) {
        int[] tabCoord = placeCouleur(coul);
        if (verifAligne(tabCoord)) {
            videGrille();
        }
        afficher();
    }

    // tire au sort deux couleurs différentes ou non, entre 1 et 4
    private int[] tirage() {
        int[] tabCoul = new int[2];
        tabCoul[0] = gen.nextInt(1, 5);
        tabCoul[1] = gen.nextInt(1, 5);
        System.out.println("\nTirage au sort de deux pions : "
                + nomCouleur(tabCoul[0]) + " et " + nomCouleur(tabCoul[1]));
        return tabCoul;
    }

    // un tour de jeu entre deux humains : le joueur choisit un pion,
    // l'adversaire joue avec l'autre
    public void tourJeu(Joueur adv) {
        int[] tabCoul = tirage();
        int coul = choixCouleur(tabCoul);
        int autre;
        if (coul == tabCoul[0]) {
            autre = tabCoul[1];
        } else {
            autre = tabCoul[0];
        }
        jouerPion(coul);
        System.out.println("\n" + adv.getPseudo() + " joue le pion restant : "
                + nomCouleur(autre));
        adv.jouerPion(autre);
    }

    // renvoie 2 si le joueur a gagné (4 médailles), 1 s'il a perdu
    // (grille pleine), 0 sinon
    public int verifTermine() {
        int res = 0;
        if (medRouge && medVerte && medJaune && medBleue) {
            res = 2;
        } else if (nbreVides == 0) {
            res = 1;
        }
        return res;
    }

    // renvoie le vainqueur si la partie est finie, null sinon
    public Joueur desigVainq(Joueur adv) {
        Joueur vainqueur = null;
        int moi = verifTermine();
        int lui = adv.verifTermine();

        if (moi == 2) {
            vainqueur = this;
        } else if (lui == 2) {
            vainqueur = adv;
        } else if (moi == 1) {
            vainqueur = adv;
        } else if (lui == 1) {
            vainqueur = this;
        }
        return vainqueur;
    }
}
