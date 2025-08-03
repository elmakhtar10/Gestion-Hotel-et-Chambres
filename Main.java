import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void menu(){
        System.out.println("=== GESTION HÔTEL ISI ROYAL PALACE ===");
        System.out.println("1. Ajouter une chambre");
        System.out.println("2. Lister les chambres");
        System.out.println("3. Modifier une chambre");
        System.out.println("4. Supprimer une chambre");
        System.out.println("5. Effectuer une réservation");
        System.out.println("6. Gérer les arrivées/départs");
        System.out.println("7. Consulter planning");
        System.out.println("8. Statistiques");
        System.out.println("9. Quitter");
    }
    public static void menuArriveeDepart(){
        System.out.println("=== GESTION ARRIVÉES/DÉPARTS ===");
        System.out.println("1. Arrivées du jour");
        System.out.println("2. Départs du jour");
        System.out.println("3. Check-in client");
        System.out.println("4. Check-out client");
        System.out.println("5. Retour menu principal");

    }
    public static void sousMenu(int choice, ArrayList<Reservation> reservations){
        if(choice == 1){
            Hotel.arriveeAujourdhui(reservations);
        }
        else if(choice == 2){
            Hotel.departAjourdhui(reservations);
        }
        else if(choice == 3){
            Hotel.checkIn(reservations);
        }
        else if(choice == 4){
            Hotel.checkOut(reservations);
        }
        else System.out.println("choix invalide, Veuillez reesayer");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<TypeChambre> typeChambres = new ArrayList<>();
        ArrayList<Chambre> chambres = new ArrayList<>();
        ArrayList<Reservation> reservations = new ArrayList<>();

        while (true){
            menu();
            System.out.print("Que voulez vous faire? : ");
            int choix = scanner.nextInt();
            switch (choix){
                case 1: Hotel.ajouterChambre(chambres, typeChambres);
                    break;
                case 2: Hotel.listerChambre(chambres);
                    break;
                case 3: Hotel.modifierChambre(chambres);
                    break;
                case 4: Hotel.supprimerChambre(chambres);
                    break;
                case 5: Hotel.creerReservation(chambres, reservations);
                    break;
                case 6:
                    int choice;
                    do{
                        menuArriveeDepart();
                        System.out.print("Que voulez vous faire? : ");
                        choice = scanner.nextInt();
                        sousMenu(choice, reservations);
                    }while (choice != 5);
                    break;
                case 7: Hotel.afficherPlanning(reservations, chambres);
                    break;
                case 8: Hotel.statistiqueChambres(chambres, reservations);
                    break;
                case 9:
                    System.out.println("Au revoir...");
                    return;
            }
        }
    }
}
