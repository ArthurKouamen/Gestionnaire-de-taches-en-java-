/* Application pour la gestion 
des taches quotidiènne
@author Arthur Kouamen
@version 1.0 */

import java.util.Scanner;

public class Taches {

    public static void main(String[] args) {

        //déclarations des variables
        Scanner sc = new Scanner(System.in);
        int choix;

        //création du menu principal
        System.out.println("*****************************");
        System.out.println("*     GESTION DES TACHES     ");
        System.out.println("*****************************");
        System.out.println("");
        System.out.println("Menu principal");
        System.out.println("1. Gérer mes tâches");
        System.out.println("1. Suivre mes taches");
        System.out.println("0. Quitter");
        choix = sc.nextInt();
        sc.nextLine(); //pour néttoyer le buffer

        do {
            switch (choix) {
                case 1:
                    gestionDeTaches();
                    break;

                case 2:
                    suiviDeTaches();
                    break;

                case 0:
                    System.out.println("");
                    System.out.println("Merci d'avoir utilisé l'application");
                    break;
            
                default:
                    System.out.println("Mauvais choix");
                    break;
            }
            
        } while (choix != 0);

        
    }

    public static void gestionDeTaches() {

    }

    public static void suiviDeTaches() {

    }
}