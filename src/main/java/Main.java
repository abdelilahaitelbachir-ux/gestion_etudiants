import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // CREATE : ajouter un etudiant
    public static void ajouterEtudiant(String nom, String prenom, String email) {

        String sql = "INSERT INTO etudiant (nom, prenom, email) VALUES (?, ?, ?)";

        try (Connection cn = connexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, email);

            if (ps.executeUpdate() > 0) {
                System.out.println("Etudiant ajoute avec succes !");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // READ : afficher tous les etudiants
    public static void afficherEtudiants() {

        String sql = "SELECT * FROM etudiant";

        try (Connection cn = connexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean trouve = false;

            while (rs.next()) {

                trouve = true;

                System.out.println("-------------------");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Nom : " + rs.getString("nom"));
                System.out.println("Prenom : " + rs.getString("prenom"));
                System.out.println("Email : " + rs.getString("email"));
            }

            if (!trouve) {
                System.out.println("Aucun etudiant enregistre.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // READ : rechercher par ID
    public static void rechercherEtudiant(int id) {

        String sql = "SELECT * FROM etudiant WHERE id = ?";

        try (Connection cn = connexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("ID : " + rs.getInt("id"));
                    System.out.println("Nom : " + rs.getString("nom"));
                    System.out.println("Prenom : " + rs.getString("prenom"));
                    System.out.println("Email : " + rs.getString("email"));

                } else {
                    System.out.println("Etudiant introuvable !");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // UPDATE : modifier l'email
    public static void modifierEtudiant(int id, String email) {

        String sql = "UPDATE etudiant SET email = ? WHERE id = ?";

        try (Connection cn = connexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Etudiant modifie !");
            } else {
                System.out.println("Etudiant introuvable !");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // DELETE : supprimer par ID
    public static void supprimerEtudiant(int id) {

        String sql = "DELETE FROM etudiant WHERE id = ?";

        try (Connection cn = connexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Etudiant supprime !");
            } else {
                System.out.println("Etudiant introuvable !");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // Lire un entier
    public static int lireEntier() {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.print("Saisir un nombre : ");
            }
        }
    }

    // MAIN
    public static void main(String[] args) {

        int choix;

        do {

            System.out.println("\n===== GESTION DES ETUDIANTS =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Afficher");
            System.out.println("3. Rechercher");
            System.out.println("4. Modifier");
            System.out.println("5. Supprimer");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");

            choix = lireEntier();

            switch (choix) {

                case 1:

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Prenom : ");
                    String prenom = sc.nextLine();

                    System.out.print("Email : ");
                    String email = sc.nextLine();

                    ajouterEtudiant(nom, prenom, email);

                    break;

                case 2:

                    afficherEtudiants();

                    break;

                case 3:

                    System.out.print("ID : ");
                    rechercherEtudiant(lireEntier());

                    break;

                case 4:

                    System.out.print("ID : ");
                    int idM = lireEntier();

                    System.out.print("Nouvel email : ");
                    modifierEtudiant(idM, sc.nextLine());

                    break;

                case 5:

                    System.out.print("ID : ");
                    supprimerEtudiant(lireEntier());

                    break;

                case 0:

                    System.out.println("Au revoir !");

                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}
