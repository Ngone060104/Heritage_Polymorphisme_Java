package Personne;

public class Personne {
     // Le symbole '#' signifie 'protected' en UML
    protected String nom;
    protected String prenom;
    protected String email;

     public String getNom(){
            return nom;
        }
        public String getPrenom(){
            return prenom;
        }
        public String getEmail(){
            return email;
        }
         public void setNom(String nom){
            this.nom=nom;
        }

        public void setPrenom(String prenom){
            this.prenom=prenom;
        }

        public void setEmail(String email){
            this.email=email;
        }

      // Constructeur
    public Personne(String nom, String prenom,String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public Personne() {
    // Laissez ce constructeur complètement vide
}

    public void afficherInfo(){
        System.out.println("Personne{ nom = " + this.nom + " | prenom = " + this.prenom + " | email = "+ this.email + " | }") ;    
    }

    
    
}
