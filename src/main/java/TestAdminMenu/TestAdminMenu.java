package TestAdminMenu;
import java.util.Scanner;
import com.appartement.dao.AppartementDAO;
import com.appartement.model.Appartement;

public class TestAdminMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AppartementDAO dao = new AppartementDAO();

        while (true) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Ajouter appartement");
            System.out.println("2. Lister appartements");
            System.out.println("0. Quitter");

            System.out.print("Choix : ");
            int choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                System.out.print("ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Numero : ");
                String num = sc.nextLine();

                System.out.print("Adresse : ");
                String adr = sc.nextLine();

                System.out.print("Surface : ");
                double surf = sc.nextDouble();

                System.out.print("Prix : ");
                double prix = sc.nextDouble();
                sc.nextLine();

                Appartement a = new Appartement(
                    id, num, adr, surf, prix, "DISPONIBLE"
                );

                dao.ajouterAppartement(a);
            }

            else if (choix == 2) {
                dao.listerAppartements().forEach(a ->
                    System.out.println(
                        a.getId() + " | " +
                        a.getNumero() + " | " +
                        a.getAdresse() + " | " +
                        a.getPrix() + " | " +
                        a.getStatut()
                    )
                );
            }

            else {
                System.out.println("👋 Au revoir");
                break;
            }
        }
        sc.close();
    }
}

