import java.util.Scanner;

public class SousMenus {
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
                    GestionDesTaches.ajouter();
                    break;

                case 2:
                    GestionDesTaches.modifier();
                    break;

                case 3:
                    GestionDesTaches.supprimer();
                    break;

                case 4:
                    Menu.afficherMenu();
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
                    GestionDesTaches.mesTaches();
                    break;

                case 2:
                    GestionDesTaches.mesTachesEnCours();
                    break;

                case 3:
                    GestionDesTaches.mesTachesTerminées();
                    break;

                case 4:
                    Menu.afficherMenu();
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
}
