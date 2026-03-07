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
        System.out.println("*     GESTION DES TACHES    *");
        System.out.println("*****************************");
        System.out.println("");
        System.out.println("Menu principal");
        System.out.println("1. Gérer mes tâches");
        System.out.println("2. Suivre mes taches");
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
        sc.close();
        return;

        
    }

    public static void gestionDeTaches() {

        //déclarations des variables
        Scanner sc = new Scanner(System.in);
        int choix;

        System.out.println("Gérer mes tâches");
        System.out.println("1. Ajouter une tâche");
        System.out.println("2. Mettre à jour une tâche");
        System.out.println("3. Supprimer une tâche");
        System.out.println("4. Retour");
        System.out.println("0. Quitter");
        choix = sc.nextInt();
        sc.nextLine(); //pour néttoyer le buffer

        do {
            switch (choix) {
                case 1:
                    ajouter();
                    break;

                case 2:
                    modifier();
                    break;

                case 3:
                    supprimer();
                    break;

                case 4:
                    main(null);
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
        sc.close();
        return;



    }

    public static void suiviDeTaches() {
         //déclarations des variables
        Scanner sc = new Scanner(System.in);
        int choix;

        System.out.println("Suivi des tâches");
        System.out.println("1. Afficher mes tâches ");
        System.out.println("2. Afficher mes tâches en cours");
        System.out.println("3. Afficher mes tâches terminées");
        System.out.println("4. Retour");
        System.out.println("0. Quitter");
        choix = sc.nextInt();
        sc.nextLine(); //pour néttoyer le buffer

        do {
            switch (choix) {
                case 1:
                    mesTaches();
                    break;

                case 2:
                    mesTachesEnCours();
                    break;

                case 3:
                    mesTachesTerminées();
                    break;

                case 4:
                    main(null);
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
        sc.close();

    }

    public static void ajouter() {

    }

    public static void modifier() {

    }

    public static void supprimer() {

    }

    public static void mesTaches() {

    }

    public static void mesTachesEnCours() {

    }

    public static void mesTachesTerminées() {

    }
}