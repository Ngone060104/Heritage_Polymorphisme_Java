package Personne;

import java.util.Scanner;

public class Main {
   
    public static void Menu() {
        System.out.println("======= Gestion des Etudiants POO ======== \n");
        System.out.println("1. Ajouter un prof \n");
        System.out.println("2. Ajouter un Etu \n");
        System.out.println("3. Lister les profs\n");
        System.out.println("4. Listez les etudiants\n");
        System.out.println("5. Listez Tous\n");
        System.out.println("6. QUITTEZ\n");
    }

    // Fonction 1 : Crée un Prof vide, le remplit avec les setters, puis le range
    public static int ajouterProf(Personne[] repertoire, int nbPersonne , Scanner sc){
        if (nbPersonne >= repertoire.length){
            System.out.println("Erreur : Le répertoire est plein !");
            return nbPersonne;
        }
   // 1. Création de l'objet vide
        Prof p = new Prof();
        System.out.print("Nom : "); 
        p.setNom(sc.nextLine());
        System.out.print("Prénom : "); 
        p.setPrenom(sc.nextLine());
        System.out.print("Email : ");   
        p.setEmail(sc.nextLine());
        System.out.print("Grade : ");   
        p.setGrade(sc.nextLine());
        System.out.print("Spécialité : ");
        p.setSpecialite(sc.nextLine());
        repertoire[nbPersonne] = p;
       return nbPersonne + 1; 
    }

    // Fonction 2 : Crée un Étudiant vide, le remplit avec les setters, puis le
    // range
    public static int ajouterEtudiant(Personne[] repertoire, int nbPersonne , Scanner sc){
        if (nbPersonne >= repertoire.length){
            System.out.println("Erreur : Le répertoire est plein !");
            return nbPersonne;
        }
   // 1. Création de l'objet vide
        Etudiant etu = new Etudiant();
        System.out.print("Nom : "); 
        etu.setNom(sc.nextLine());
        System.out.print("Prénom : "); 
        etu.setPrenom(sc.nextLine());
        System.out.print("Email : ");   
        etu.setEmail(sc.nextLine());
        System.out.print("Matricule : ");   
        etu.setMatricule(sc.nextLine());
        System.out.print("Filiere : ");
        etu.setFiliere(sc.nextLine());
        repertoire[nbPersonne] = etu;
       return nbPersonne + 1 ; 
    }

    // Fonction 3 : Parcourt le tableau et filtre uniquement les Profs
    // Traduction pour l'ordinateur :
    // "Est-ce que l'objet caché dans la case i EST UN Professeur ?"

    // Si c'est VRAI : on exécute ce code et on l'affiche.
    // Si c'est FAUX (c'est un étudiant) : Java ignore cette ligne et passe à la
    // case suivante.
    // instanceof est un filtre de sécurité. Il renvoie true (vrai) si l'objet
    // correspond à la classe demandée, et false (faux) si l'objet est d'une autre
    // classe.
    public static void listProf(Personne[] repertoire, int nbPersonne) {
        System.out.println("\n--- LISTE DES PROFESSEURS ---");
        for (int i = 0; i < nbPersonne; i++) {
            if (repertoire[i] instanceof Prof) {
                repertoire[i].afficherInfo();
            }
        }
    }

    // Fonction 3 : Parcourt le tableau et filtre uniquement les etudiants
    public static void listEtudiant(Personne[] repertoire, int nbPersonne) {
        System.out.println("\n--- LISTE DES ETUDIANTS ---");
        for (int i = 0; i < nbPersonne; i++) {
            if (repertoire[i] instanceof Etudiant) {
                repertoire[i].afficherInfo();
            }
        }
    }

    // Fonction 5 : Affiche tout le monde (Le Polymorphisme en action)
    public static void listTous(Personne[] repertoire, int nbPersonne) {
        System.out.println("\n--- LISTE DES ETUDIANTS ---");
        for (int i = 0; i < nbPersonne; i++) {
            repertoire[i].afficherInfo();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;
        Personne[] repertoire = new Personne[100];
        int nbPersonne = 0;
       

        do {
            Menu();
            System.out.println("Entrer votre choix : \n");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                nbPersonne = ajouterProf(repertoire,nbPersonne,sc);
                    break;
                case 2:
                nbPersonne = ajouterEtudiant(repertoire, nbPersonne, sc);
                    break;
                case 3:
                    listProf(repertoire,nbPersonne);
                    break;
                case 4:
                    listEtudiant(repertoire, nbPersonne);
                    break;
                case 5:
                    listTous(repertoire, nbPersonne);
                    break;
                case 6:
                    System.out.println("Au revoir");
                    break;
                default:
                    System.out.println(" Choix indisponible ");
                    break;
            }

        } while (choix != 6);

    }

}
