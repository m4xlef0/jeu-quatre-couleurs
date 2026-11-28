/*
 * Maxence LEFORESTIER
 * Victoire BLAIN
 * Groupe : CB
 * TP Jeu des quatre couleurs
 * Rôle : partie 1, un joueur humain joue seul (tout dans le main)
 * Septembre-Octobre 2026
 */
package tpjeu;

import java.util.Scanner;
import java.util.Random;

/**
 * @author VictoireBlain MaxenceLeforestier
 */
public class TPJeu {

    public static void main(String[] args) {
        String pseudo;              // le pseudo du joueur
        int[][] grille;             // la grille du jeu
        grille = new int[4][4];     // création de la grille
        boolean medRouge = false;
        final int rouge = 1;
        boolean medJaune = false;
        final int jaune = 3;
        boolean medVerte = false;
        final int vert = 2;
        boolean medBleue = false;
        final int bleu = 4;

        int nbreVides = 16;

        Scanner sc = new Scanner(System.in);
        Random gen = new Random();

        System.out.println("Entrez votre pseudo :");
        pseudo = sc.nextLine();

        System.out.println("Grille appartenant à " + pseudo + " : ");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }

        while (nbreVides > 0 && !(medRouge && medVerte && medJaune && medBleue)) {

            // Tirage au sort de deux pions
            int x1 = gen.nextInt(1, 5);
            int x2 = gen.nextInt(1, 5);

            // Affichage du nom des couleurs
            String nom1 = "";
            String nom2 = "";

            if (x1 == rouge) {
                nom1 = "Rouge (1)";
            }
            if (x1 == vert) {
                nom1 = "Vert (2)";
            }
            if (x1 == jaune) {
                nom1 = "Jaune (3)";
            }
            if (x1 == bleu) {
                nom1 = "Bleu (4)";
            }

            if (x2 == rouge) {
                nom2 = "Rouge (1)";
            }
            if (x2 == vert) {
                nom2 = "Vert (2)";
            }
            if (x2 == jaune) {
                nom2 = "Jaune (3)";
            }
            if (x2 == bleu) {
                nom2 = "Bleu (4)";
            }

            System.out.println("\nTirage au sort de deux pions : "
                    + nom1 + " et " + nom2);
            System.out.println(pseudo + ", quel pion choisis-tu ? ("
                    + x1 + " ou " + x2 + ")");

            int coulChoisie = sc.nextInt();
            while (coulChoisie != x1 && coulChoisie != x2) {
                System.out.println("Choix invalide. Tape "
                        + x1 + " ou " + x2 + " :");
                coulChoisie = sc.nextInt();
            }

            int lig;
            int col;
            boolean caseLibre = false;

            while (!caseLibre) {
                System.out.println("Quelle case choisis-tu "
                        + "(ligne puis colonne entre 1 et 4) ?");
                lig = sc.nextInt();
                col = sc.nextInt();

                if (lig >= 1 && lig <= 4 && col >= 1 && col <= 4) {
                    if (grille[lig - 1][col - 1] == 0) {
                        caseLibre = true;
                        // Placement du pion
                        grille[lig - 1][col - 1] = coulChoisie;
                        nbreVides = nbreVides - 1;
                    } else {
                        System.out.println("Cette case est déjà occupée !");
                    }
                } else {
                    System.out.println("En dehors de la grille ! "
                            + "Choisis entre 1 et 4.");
                }
            }

            boolean alignement = false;
            int coulGagnante = 0;

            for (int i = 0; i < 4; i++) {
                if (grille[i][0] != 0
                        && grille[i][0] == grille[i][1]
                        && grille[i][1] == grille[i][2]
                        && grille[i][2] == grille[i][3]) {
                    alignement = true;
                    coulGagnante = grille[i][0];
                }
            }

            for (int j = 0; j < 4; j++) {
                if (grille[0][j] != 0
                        && grille[0][j] == grille[1][j]
                        && grille[1][j] == grille[2][j]
                        && grille[2][j] == grille[3][j]) {
                    alignement = true;
                    coulGagnante = grille[0][j];
                }
            }

            if (grille[0][0] != 0
                    && grille[0][0] == grille[1][1]
                    && grille[1][1] == grille[2][2]
                    && grille[2][2] == grille[3][3]) {
                alignement = true;
                coulGagnante = grille[0][0];
            }

            if (grille[0][3] != 0
                    && grille[0][3] == grille[1][2]
                    && grille[1][2] == grille[2][1]
                    && grille[2][1] == grille[3][0]) {
                alignement = true;
                coulGagnante = grille[0][3];
            }

            if (alignement) {
                System.out.println("BRAVO ! Tu as réalisé un alignement "
                        + "avec la couleur " + coulGagnante + " !");

                if (coulGagnante == rouge) {
                    medRouge = true;
                }
                if (coulGagnante == vert) {
                    medVerte = true;
                }
                if (coulGagnante == jaune) {
                    medJaune = true;
                }
                if (coulGagnante == bleu) {
                    medBleue = true;
                }

                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        grille[i][j] = 0;
                    }
                }

                nbreVides = 16;
                System.out.println("Ta grille a été vidée.");
            }

            System.out.println("\nGrille de " + pseudo + " :");
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(grille[i][j] + " ");
                }
                System.out.println();
            }

            // Affichage des médailles
            System.out.println("Médailles -> Rouge : " + medRouge
                    + " | Verte : " + medVerte
                    + " | Jaune : " + medJaune
                    + " | Bleue : " + medBleue);

            System.out.println("Cases vides restantes : " + nbreVides);
        }

        // Fin de partie
        if (medRouge && medVerte && medJaune && medBleue) {
            System.out.println("FÉLICITATIONS " + pseudo
                    + ", tu as gagné avec les 4 médailles !");
        } else {
            System.out.println("GAME OVER : Ta grille est pleine "
                    + "sans alignement.");
        }

    } // fin du main

} // classe
