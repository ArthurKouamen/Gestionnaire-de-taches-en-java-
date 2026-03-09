
import java.time.LocalDateTime;

//pour la création d'une tâche
public class Taches {
    //définition des attributs d'une tâche
    private String nom;
    private String description;
    private String statut;
    private LocalDateTime heureCreation;

    //définition du constructeur par défaut
    public Taches() {
        this.nom = "";
        this.description = "";
        this.statut = "";
        this.heureCreation = LocalDateTime.now();
    }

    //constructeur à arguments
    public Taches( String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.statut = statut;
        this.heureCreation = heureCreation;
    }

    //getter et setter

    
}