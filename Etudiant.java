package Personne;

public class Etudiant extends Personne {

    private String matricule;
    private String filiere;

     public Etudiant() {
        super(); // Appelle le constructeur de Personne
    }

    @Override
    public void afficherInfo() {
        System.out.println("Etudiant{ matricule = " + this.matricule + " | filiere = " + this.filiere + "  } -> ");
        super.afficherInfo();
    }

   

    public Etudiant(String nom, String prenom, String email, String matricule, String filiere) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.filiere = filiere;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

}
