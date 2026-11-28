/*
 * Maxence LEFORESTIER
 * Victoire BLAIN
 * Groupe : CB
 * TP Jeu des quatre couleurs
 * Rôle : programme principal, lance une partie à deux joueurs humains
 *        ou contre l'ordinateur
 * Septembre-Novembre 2026
 */
package tpjeu;

/**
 * @author VictoireBlain MaxenceLeforestier
 */
public class TPJeu {

    public static void main(String[] args) {
        System.out.println("===== JEU DES QUATRE COULEURS =====");
        System.out.println("1 : deux joueurs humains");
        System.out.println("2 : un joueur contre l'ordinateur");
        System.out.println("Ton choix :");
        String mode = Joueur.lireLigne();
        while (!mode.equals("1") && !mode.equals("2")) {
            System.out.println("Tape 1 ou 2 :");
            mode = Joueur.lireLigne();
        }
        boolean contreOrdi = mode.equals("2");

        System.out.println("Entrez le pseudo du premier joueur :");
        String pseudo1 = Joueur.lireLigne();
        Joueur joueur1 = new Joueur(pseudo1);

        Joueur joueur2;
        if (contreOrdi) {
            joueur2 = new Joueur();
        } else {
            System.out.println("Entrez le pseudo du deuxième joueur :");
            String pseudo2 = Joueur.lireLigne();
            joueur2 = new Joueur(pseudo2);
        }

        System.out.println("\n----- DEBUT DE LA PARTIE -----");
        joueur1.afficher();
        joueur2.afficher();

        Joueur gagnant = null;

        // les joueurs choisissent le pion à tour de rôle
        while (gagnant == null) {
            System.out.println("\n----- TOUR DE " + joueur1.getPseudo() + " -----");
            if (contreOrdi) {
                joueur1.tourJeuIA(joueur2);
            } else {
                joueur1.tourJeu(joueur2);
            }
            gagnant = joueur1.desigVainq(joueur2);

            if (gagnant == null) {
                System.out.println("\n----- TOUR DE " + joueur2.getPseudo() + " -----");
                if (contreOrdi) {
                    joueur2.tourJeuIA(joueur1);
                } else {
                    joueur2.tourJeu(joueur1);
                }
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
