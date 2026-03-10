import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class GestionDesTaches {
    ArrayList<String>listeTache = new ArrayList<>();
    static int compteTache = 1;

    //fonction qui ajoute les taches dans le fichier
    public static void ajouter() {
        Scanner sc = new Scanner(System.in);
        int id_tache = 0;

        System.out.println("Veuillez saisir votre tache");
        String nom = sc.nextLine();
        System.out.println("Décrivez votre tache");
        String description = sc.nextLine();
        System.out.println("Quel est le statut de votre tache ? 'E' pour en cours et 'T' pour terminé");
        String statut = sc.nextLine();

            while (!statut.equals ("E") && !statut.equals ("T")) {
                System.out.println("Entrez uniquement E ou T");
                statut = sc.nextLine();
                
            }

        LocalDateTime heureCreation = LocalDateTime.now();
        System.out.println("Date et heure d'ajout de la tâche : " + heureCreation);
        System.out.println("");
        System.out.println(nom + "|" + description + "|" + statut + "|" + heureCreation);
        System.out.println("");
        int id = compteTache;
        compteTache++;

        try {
            FileWriter writer = new FileWriter("Json.txt", true);
            writer.write("\n");
            writer.write("ID : "  + id + "\n");
            writer.write("Nom de la tache : " + nom + "\n");
            writer.write("Description : " + description + "\n");
            writer.write("Statut  de la tache : " + statut + "\n");
            writer.write("Date et heure d'ajout : " + heureCreation + "\n");
            writer.write("\n");
            writer.close();

            System.out.println("votre tache a été enregistrée avec succès a : " + heureCreation);
            SousMenus.gestionDeTaches();
            
        } catch (IOException e) {
            System.out.println("Erreur lors de l'ajout de la tache");
            SousMenus.gestionDeTaches();
        }

        sc.close();
        

    }

    public static void modifier() {

    }

    public static void supprimer() {

    }

    public static void mesTaches() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("Json.txt"));
            String ligne;

            while ((ligne = reader.readLine()) != null) {
                System.out.println(ligne);
            }

            reader.close();
            SousMenus.suiviDeTaches();
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier");
            SousMenus.suiviDeTaches();
        }
        

    }

    public static void mesTachesEnCours() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("Json.txt"));
            String ligne;
            String id = "";
            String nom = "";
            String description = "";
            LocalDateTime heureCreation = LocalDateTime.now();

            while ((ligne = reader.readLine()) != null) {
                if (ligne.contains("ID")) {
                    id = ligne;

                }else if (ligne.contains("Nom")) {
                    nom = ligne;

                }else if (ligne.contains("Description")) {
                    description = ligne;

                }else if (ligne.contains("Statut  de la tache : E")) {
                    System.out.println(id);
                    System.out.println(nom);
                    System.out.println(description);
                    System.out.println(ligne);
                    System.out.println(heureCreation);
                    
                }
            }

            reader.close();
            SousMenus.suiviDeTaches();
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier");
            SousMenus.suiviDeTaches();
        }

    }

    public static void mesTachesTerminées() {
          try {
            BufferedReader reader = new BufferedReader(new FileReader("Json.txt"));
            String ligne;
            String id = "";
            String nom = "";
            String description = "";
            LocalDateTime heureCreation = LocalDateTime.now();

            while ((ligne = reader.readLine()) != null) {
                if (ligne.contains("ID")) {
                    id = ligne;

                }else if (ligne.contains("Nom")) {
                    nom = ligne;

                }else if (ligne.contains("Description")) {
                    description = ligne;

                }else if (ligne.contains("Statut  de la tache : T")) {
                    System.out.println(id);
                    System.out.println(nom);
                    System.out.println(description);
                    System.out.println(ligne);
                    System.out.println(heureCreation);
                    
                }
            }

            reader.close();
            SousMenus.suiviDeTaches();
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier");
            SousMenus.suiviDeTaches();
        }

    }
}
