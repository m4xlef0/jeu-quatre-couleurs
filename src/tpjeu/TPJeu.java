/*
 * Maxence LEFORESTIER
 * Victoire BLAIN
 * Groupe : CB
 * TP Jeu des quatre couleurs
 * Rôle : programme principal, partie entre deux joueurs humains
 * Septembre-Octobre 2026
 */
package tpjeu;

/**
 * @author VictoireBlain MaxenceLeforestier
 */
public class TPJeu {

    public static void main(String[] args) {
        System.out.println("===== JEU DES QUATRE COULEURS =====");
        System.out.println("Entrez le pseudo du premier joueur :");
        String pseudo1 = Joueur.lireLigne();
        System.out.println("Entrez le pseudo du deuxième joueur :");
        String pseudo2 = Joueur.lireLigne();

        Joueur joueur1 = new Joueur(pseudo1);
        Joueur joueur2 = new Joueur(pseudo2);

        System.out.println("\n----- DEBUT DE LA PARTIE -----");
        joueur1.afficher();
        joueur2.afficher();

        Joueur gagnant = null;

        // les joueurs choisissent le pion à tour de rôle
        while (gagnant == null) {
            System.out.println("\n----- TOUR DE " + joueur1.getPseudo() + " -----");
            joueur1.tourJeu(joueur2);
            gagnant = joueur1.desigVainq(joueur2);

            if (gagnant == null) {
                System.out.println("\n----- TOUR DE " + joueur2.getPseudo() + " -----");
                joueur2.tourJeu(joueur1);
                gagnant = joueur2.desigVainq(joueur1);
            }
        }

        System.out.println("\n===== FIN DE LA PARTIE =====");
        System.out.println("Le gagnant est : " + gagnant.getPseudo());

        System.out.println("\n----- GRILLES ET MEDAILLES FINALES -----");
        joueur1.afficher();
        joueur2.afficher();
    }
}
