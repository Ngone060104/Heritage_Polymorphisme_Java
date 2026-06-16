package Personne;

public class Prof extends Personne {
    // Le symbole '-' signifie 'private' en UML
    private String grade;
    private String specialite;

     public Prof() {
        super();
    }

    public Prof(String nom, String prenom, String email, String grade, String specialite) {
        super(nom, prenom, email); // Transmission au parent
        this.grade = grade;
        this.specialite = specialite;
    }
     public String getGrade() {
        return grade;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    @Override
    public void afficherInfo() {
        System.out.println("Prof{ grade = " + this.grade + " | specialite= " + this.specialite + "  } -> ");
        super.afficherInfo();
    }
}
