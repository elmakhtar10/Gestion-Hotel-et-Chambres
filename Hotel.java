import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class Hotel {
    public static Scanner scanner = new Scanner(System.in);
    private static void menuTypeChambre(){
        System.out.println("1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");
        System.out.println("4. Présidentielle");
    }
    private static void ajouterTypeChambre(ArrayList<TypeChambre> typeChambres){
        typeChambres.add(new TypeChambre("STD", 75000, "Chambre Standard", 2));
        typeChambres.add(new TypeChambre("DLX", 125000, "Chambre Deluxe", 3));
        typeChambres.add(new TypeChambre("SUI", 200000, "Chambre Suite", 4));
        typeChambres.add(new TypeChambre("PRE", 350000, "Chambre Présidentielle", 4));
    }
    private static LocalDate saisirDate(String message){
        while (true){
            try {
                System.out.print(message);
                String date = scanner.nextLine();
                return LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }catch (DateTimeException e){
                System.out.println("La Date est invalide, Veuillez reessayer.");
            }
        }
    }
    private static TypeChambre rechercheTypeChambre(ArrayList<TypeChambre> typeChambres,String libelle){
        for(TypeChambre typeChambre1 : typeChambres){
            if(typeChambre1.getLibelle().equalsIgnoreCase(libelle)){
                return typeChambre1;
            }
        }
        return null;
    }
    private static Chambre saisirInfoChambre(ArrayList<TypeChambre> typeChambres){
        ajouterTypeChambre(typeChambres);
        menuTypeChambre();
        System.out.print("Choisir le type de chambre que vous voulez louer: ");
        String libelle = "";
        int choix = scanner.nextInt();
        scanner.nextLine();
        switch (choix){
            case 1: libelle = "STD";
                break;
            case 2: libelle = "DLX";
                break;
            case 3: libelle = "SUI";
                break;
            case 4: libelle = "PRE";
                break;
            default:
                System.out.println("Choix invalide, Veuillez reesayer.");
        }
        TypeChambre typeChambre = rechercheTypeChambre(typeChambres, libelle);

        Statut statut = null;
        while (statut == null){
            try{
                System.out.println("Statut Chambre: ");
                System.out.println("LIBRE");
                System.out.println("OCCUPEE");
                System.out.println("MAINTENANCE");
                System.out.println("HORS_SERVICE");
                System.out.print("Entrez le status de la chambre: ");
                String statutChambre = scanner.nextLine().toUpperCase();
                statut = Statut.valueOf(statutChambre);
            } catch (IllegalArgumentException e) {
                System.out.println("Le statut de la chambre est invalide, Veuillez reessayer.");
            }
        }
        System.out.print("Etage: ");
        int etage = scanner.nextInt();
        while (etage < 1 || etage > 5){
            System.out.println("L'etage doit etre compris entre 1 et 5.");
            System.out.print("Etage: ");
            etage = scanner.nextInt();
        }
        scanner.nextLine();
        System.out.println("La chambre a t'elle une climatisation(oui/non) : ");
        String climatisation = scanner.nextLine();
        boolean hasClimatisation = climatisation.equalsIgnoreCase("oui");
        System.out.println("La chambre a t'elle un balcon(oui/non) : ");
        String balcon = scanner.nextLine();
        boolean hasBalcon= balcon.equalsIgnoreCase("oui");
        System.out.println("La chambre a t'elle une vue vers l'ocean(oui/non) : ");
        String vueOcean = scanner.nextLine();
        boolean hasvueOcean= vueOcean.equalsIgnoreCase("oui");
        LocalDate dateDerniereRenovation = saisirDate("Entrez la date derniere renovation format(dd/MM/yyyy): ");
        LocalDate dateCreation = saisirDate("Entrez la date de creation format(dd/MM/yyyy): ");
        while (dateCreation.isAfter(dateDerniereRenovation)){
            System.out.println("La date de creation doit etre avant la date de renovation.");
            dateCreation = saisirDate("Entrez la date de creation format(dd/MM/yyyy): ");
        }
        return new Chambre(typeChambre,statut,etage,hasClimatisation,hasBalcon,hasvueOcean,dateDerniereRenovation,dateCreation);
    }
    public static void ajouterChambre(ArrayList<Chambre> chambres, ArrayList<TypeChambre> typeChambres){
        Chambre chambre = saisirInfoChambre(typeChambres);
        chambres.add(chambre);
        System.out.println("Chambre ajoutee avec succes.");
    }
    private static void filtrerChambre(){
        System.out.println("1. Toutes les chambres");
        System.out.println("2. Type de Chambre");
        System.out.println("3. Etage");
        System.out.println("4. Statut");
        System.out.println("5. Chambres avec vue ocean");

    }
    private static void filterChambreParType(ArrayList<Chambre> chambres, String libelle){
        boolean trouve = false;
        for(Chambre chambre : chambres){
            if(chambre.getTypeChambre().getLibelle().equalsIgnoreCase(libelle)){
                System.out.println("id = " + chambre.getId() +
                        ", numero = " + chambre.getNumero() +
                        ", typeChambre = " + chambre.getTypeChambre().getLibelle() +
                        ", statut = " + chambre.getStatut() +
                        ", etage = " + chambre.getEtage() +
                        ", dateDerniereRenovation = " + chambre.getDateDerniereRenovation() +
                        ", dateCreation = " + chambre.getDateCreation() +
                        ", Climatisation: " + (chambre.isClimatisation() ? "disponible" : "indisponible") +
                        ", Balcon: " + (chambre.isBalcon() ? "disponible" : "indisponible") +
                        ", Vue vers L'ocean: " + (chambre.isVueOcean() ? "disponible" : "indisponible"));
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Il n'y a pas de chambre type "+libelle);
        }
    }
    private static void afficherToutesLesChambres(ArrayList<Chambre> chambres){
        for (Chambre chambre : chambres) {
            System.out.println("id : " + chambre.getId() +
                    ", numero : " + chambre.getNumero() +
                    ", typeChambre : " + chambre.getTypeChambre().getLibelle() +
                    ", statut : " + chambre.getStatut() +
                    ", etage : " + chambre.getEtage() +
                    ", dateDerniereRenovation : " + chambre.getDateDerniereRenovation() +
                    ", dateCreation : " + chambre.getDateCreation() +
                    ", Climatisation : " + (chambre.isClimatisation() ? "disponible" : "indisponible") +
                    ", Balcon : " + (chambre.isBalcon() ? "disponible" : "indisponible") +
                    ", Vue vers L'ocean : " + (chambre.isVueOcean() ? "disponible" : "indisponible"));
        }
    }
    private static void filterParEtage(ArrayList<Chambre> chambres, int etage){
        boolean trouve = false;
        for(Chambre chambre : chambres){
            if(chambre.getEtage() == etage){
                System.out.println("id = " + chambre.getId() +
                        ", numero = " + chambre.getNumero() +
                        ", typeChambre = " + chambre.getTypeChambre().getLibelle() +
                        ", statut = " + chambre.getStatut() +
                        ", etage = " + chambre.getEtage() +
                        ", dateDerniereRenovation = " + chambre.getDateDerniereRenovation() +
                        ", dateCreation = " + chambre.getDateCreation() +
                        ", Climatisation: " + (chambre.isClimatisation() ? "disponible" : "indisponible") +
                        ", Balcon: " + (chambre.isBalcon() ? "disponible" : "indisponible") +
                        ", Vue vers L'ocean: " + (chambre.isVueOcean() ? "disponible" : "indisponible"));
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Il n'y a pas de chambre a l'etage "+etage);
        }
    }
    private static void filterParStatut(ArrayList<Chambre> chambres, Statut statut){
        boolean trouve = false;
        for(Chambre chambre : chambres){
            if(chambre.getStatut().equals(statut)){
                System.out.println("id = " + chambre.getId() +
                        ", numero = " + chambre.getNumero() +
                        ", typeChambre = " + chambre.getTypeChambre().getLibelle() +
                        ", statut = " + chambre.getStatut() +
                        ", etage = " + chambre.getEtage() +
                        ", dateDerniereRenovation = " + chambre.getDateDerniereRenovation() +
                        ", dateCreation = " + chambre.getDateCreation() +
                        ", Climatisation: " + (chambre.isClimatisation() ? "disponible" : "indisponible") +
                        ", Balcon: " + (chambre.isBalcon() ? "disponible" : "indisponible") +
                        ", Vue vers L'ocean: " + (chambre.isVueOcean() ? "disponible" : "indisponible"));
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Il n'y a pas de chambre pour le statut "+statut);
        }
    }

    private static void filtrerParVueBalcon(ArrayList<Chambre> chambres){
        boolean trouve = false;
        for(Chambre chambre : chambres){
            if(chambre.isBalcon()){
                System.out.println("id = " + chambre.getId() +
                        ", numero = " + chambre.getNumero() +
                        ", typeChambre = " + chambre.getTypeChambre().getLibelle() +
                        ", statut = " + chambre.getStatut() +
                        ", etage = " + chambre.getEtage() +
                        ", dateDerniereRenovation = " + chambre.getDateDerniereRenovation() +
                        ", dateCreation = " + chambre.getDateCreation() +
                        ", Climatisation: " + (chambre.isClimatisation() ? "disponible" : "indisponible") +
                        ", Balcon: " + (chambre.isBalcon() ? "disponible" : "indisponible") +
                        ", Vue vers L'ocean: " + (chambre.isVueOcean() ? "disponible" : "indisponible"));
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Il n'y a pas de chambre qui a un blacon.");
        }
    }
    public static void listerChambre(ArrayList<Chambre> chambres){
        if(chambres.isEmpty()){
            System.out.println("Il n'y a pas encore de chambre.");
            return;
        }
        System.out.println("Filtrer par : ");
        filtrerChambre();
        int choix = scanner.nextInt();
        if(choix == 1) {
            System.out.println("== Affichage de toutes les Chambres ==");
            afficherToutesLesChambres(chambres);
        }
        else if(choix == 2){
            menuTypeChambre();
            System.out.print("Choisir le type de chambre que vous voulez filtre: ");
            String libelle = "";
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1: libelle = "STD";
                    break;
                case 2: libelle = "DLX";
                    break;
                case 3: libelle = "SUI";
                    break;
                case 4: libelle = "PRE";
                    break;
                default:
                    System.out.println("Choix invalide, Veuillez reesayer.");
            }
            System.out.println("== Affichage par type de chambre ==");
            filterChambreParType(chambres, libelle);
        }
        else if(choix == 3){
            System.out.println("Entrez le numero de l'etage: ");
            int etage = scanner.nextInt();
            while(etage < 1 || etage > 5){
                System.out.println("L'etage doit etre entre 1 et 5.");
                System.out.println("Entrez l'etage: ");
                etage = scanner.nextInt();
            }
            System.out.println("== Affichage des chambres par numero etage ==");
            filterParEtage(chambres, etage);
        }
        else if(choix == 4){
            Statut statut = null;
            scanner.nextLine();
            while (statut == null){
                try{
                    System.out.println("Statut Chambre: ");
                    System.out.println("LIBRE");
                    System.out.println("OCCUPEE");
                    System.out.println("MAINTENANCE");
                    System.out.println("HORS_SERVICE");
                    System.out.print("Entrez le status de la chambre: ");
                    String statutChambre = scanner.nextLine().toUpperCase();
                    statut = Statut.valueOf(statutChambre);
                } catch (IllegalArgumentException e) {
                    System.out.println("Le statut de la chambre est invalide, Veuillez reessayer.");
                }
            }
            System.out.println("== Affichage des chambres par statut ==");
            filterParStatut(chambres, statut);
        }
        else if(choix == 5){
            System.out.println("== Affichage des chambres par vue vers ocean ==");
            filtrerParVueBalcon(chambres);
        }
    }
    public static Chambre rechercherChambreParNumero(ArrayList<Chambre> chambres, String numero){
        for(Chambre chambre : chambres){
            if(chambre.getNumero().equalsIgnoreCase(numero)){
                return chambre;
            }
        }
        return null;
    }
    public static void menuChambre(){
        System.out.println("1. Etage");
        System.out.println("2. Climatisation");
        System.out.println("3. Balcon");
        System.out.println("4. Vue Ocean");
        System.out.println("5. Date derniere renovation");


    }
    public static void modifierChambre(ArrayList<Chambre> chambres){
        if(chambres.isEmpty()){
            System.out.println("Il n'y a pas encore de chambre, Veuillez en creer d'abord.");
            return;
        }
        System.out.println("Entrez le numero de chambre: ");
        String numero = scanner.nextLine();
        Chambre chambre = rechercherChambreParNumero(chambres, numero);
        if(chambre == null){
            System.out.println("Cette chambre n'existe pas.");
            return;
        }
        menuChambre();
        System.out.println("Que voulez vous modifier: ");
        int choix = scanner.nextInt();
        scanner.nextLine();
        switch (choix){
            case 1:
                System.out.println("Entrez l'etage: ");
                int etage = scanner.nextInt();
                while(etage < 1 || etage > 5){
                    System.out.println("L'etage doit etre entre 1 et 5.");
                    System.out.println("Entrez l'etage: ");
                    etage = scanner.nextInt();
                }
                chambre.setEtage(etage);
                System.out.println("Etage modifier avec succes.");
                break;
            case 2:
                System.out.println("La chambre a t'elle une climatisation(oui/non) : ");
                String climatisation = scanner.nextLine();
                boolean hasClimatisation = climatisation.equalsIgnoreCase("oui");
                chambre.setClimatisation(hasClimatisation);
                System.out.println("Climatisation modifier avec succes.");
                break;
            case 3:
                System.out.println("La chambre a t'elle un balcon(oui/non) : ");
                String balcon = scanner.nextLine();
                boolean hasBalcon= balcon.equalsIgnoreCase("oui");
                chambre.setBalcon(hasBalcon);
                System.out.println("Balcon modifier avec succes.");
                break;
            case 4:
                System.out.println("La chambre a t'elle une vue vers l'ocean(oui/non) : ");
                String vueOcean = scanner.nextLine();
                boolean hasvueOcean= vueOcean.equalsIgnoreCase("oui");
                chambre.setVueOcean(hasvueOcean);
                System.out.println("Vue Ocean modifier avec succes.");
                break;
            case 5:
                LocalDate dateDerniereRenovation = saisirDate("Entrez la date derniere renovation format(dd/MM/yyyy): ");
                chambre.setDateDerniereRenovation(dateDerniereRenovation);
                System.out.println("Date renovation modifier avec succes.");
                break;
            default:
                System.out.println("Choix invalide, Veuillez reessayer.");
        }

    }
    public static boolean reservationActive(ArrayList<Chambre> chambres, Chambre chambre){
        for(Chambre chambre1 : chambres){
            if(chambre.getStatut().equals(Statut.OCCUPEE)){
                return true;
            }
        }
        return false;
    }
    public static void supprimerChambre(ArrayList<Chambre> chambres){
        System.out.println("Voulez vous vraiment supprimer la chambre (oui/non) : ");
        String choix = scanner.nextLine();
        if(choix.equalsIgnoreCase("oui")) {
            System.out.println("Entrez le numero de chambre: ");
            String numero = scanner.nextLine();
            Chambre chambre = rechercherChambreParNumero(chambres, numero);
            if (chambre == null) {
                System.out.println("Cette chambre n'existe pas.");
                return;
            }
            if(reservationActive(chambres, chambre)){
                System.out.println("La chambre ne peut pas etre supprimer car elle est occuper.");
                return;
            }
            chambres.remove(chambre);
            System.out.println("Chambre supprimer avec succes.");
        }


    }
    public static boolean numeroValide(String telephone){
        return telephone.length() == 9 && (telephone.startsWith("77")
                || telephone.startsWith("76") || telephone.startsWith("78") || telephone.startsWith("75")
                || telephone.startsWith("70"));
    }
    public static boolean emailValide(String email){
        return email.contains("@") && email.contains(".");
    }
    private static ArrayList<Chambre> chambresDisponibles(ArrayList<Chambre> chambres, ArrayList<Reservation> reservations, LocalDate arrivee, LocalDate depart) {
        ArrayList<Chambre> dispo = new ArrayList<>(chambres);
        for (Reservation r : reservations) {
            if (r.getDateArrivee().isBefore(depart) && r.getDateDepart().isAfter(arrivee)) {
                Statut statut = r.getChambre().getStatut();
                if (statut == Statut.OCCUPEE || statut == Statut.MAINTENANCE || statut == Statut.HORS_SERVICE) {
                    dispo.remove(r.getChambre());
                }
            }
        }
        return dispo;
    }


    private static Chambre affichageChambreDisponible(ArrayList<Chambre> chambreDisponibles){
        for(int i=0; i<chambreDisponibles.size(); i++){
            System.out.println((i + 1) + ". " + chambreDisponibles.get(i).getTypeChambre().getLibelle() +
                    " - Capacité : " + chambreDisponibles.get(i).getTypeChambre().getCapacitePersonnes() +
                    " - Tarif : " + chambreDisponibles.get(i).getTypeChambre().getTarifNuit());
        }
        System.out.print("Faite votre choix: ");
        int choix = scanner.nextInt();
        while (choix < 1 || choix > chambreDisponibles.size()){
            System.out.println("Le choix doit etre entre 1 et "+chambreDisponibles.size());
            System.out.print("Faite votre choix: ");
            choix = scanner.nextInt();
        }
        return chambreDisponibles.get(choix-1);
    }
    public static void creerReservation(ArrayList<Chambre> chambres, ArrayList<Reservation> reservations){
        System.out.println("Entrez le nom du client: ");
        String nom = scanner.nextLine();
        while (nom.length() < 2){
            System.out.println("Entrez le nom du client: ");
            nom = scanner.nextLine();
        }
        System.out.println("Entrez le prenom du client: ");
        String prenom = scanner.nextLine();
        while (prenom.length() < 2){
            System.out.println("Entrez le nom du client: ");
            prenom = scanner.nextLine();
        }
        System.out.println("Entrez le numero de telephone du client: ");
        String telephone = scanner.nextLine();
        while (!numeroValide(telephone)){
            System.out.println("Veuillez saisir un numero de telephone valide.");
            System.out.println("Entrez le numero de telephone du client: ");
            telephone = scanner.nextLine();
        }
        System.out.println("Voulez vous renseignez votre email(oui/non): ");
        String option = scanner.nextLine();
        String email = "";
        if(option.equalsIgnoreCase("oui")){
            System.out.println("Entrez votre email: ");
            email = scanner.nextLine();
            while (!emailValide(email)){
                System.out.println("Veuillez saisir un email valide.");
                System.out.println("Entrez votre email: ");
                email = scanner.nextLine();
            }
        }
        LocalDate dateArrive = saisirDate("Entrez la date d'arrive format(dd/MM/yyyy): ");
        LocalDate dateDepart = saisirDate("Entrez la date de deaprt format(dd/MM/yyyy): ");
        while (dateArrive.isAfter(dateDepart)){
            dateArrive = saisirDate("Entrez la date d'arrive format(dd/MM/yyyy): ");
        }
        while (dateArrive.isBefore(LocalDate.now()) || dateDepart.isBefore(LocalDate.now())){
            System.out.println("La date de depart doit etre apres la date d'arrivee");
            dateArrive = saisirDate("Entrez la date d'arrive format(dd/MM/yyyy): ");
            dateDepart = saisirDate("Entrez la date de depart format(dd/MM/yyyy): ");
        }
        ArrayList<Chambre> chambresDisponible = chambresDisponibles(chambres, reservations, dateArrive, dateDepart);
        if(chambresDisponible.isEmpty()){
            System.out.println("❌ Aucune chambre disponible entre " + dateArrive + " et " + dateDepart);
            return;
        }
        Chambre chambre = affichageChambreDisponible(chambresDisponible);

        int nbrNuits = (int)ChronoUnit.DAYS.between(dateArrive, dateDepart);
        System.out.println("Entrez le nombre de personnes: ");
        int nbrPersonnes = scanner.nextInt();
        while (nbrPersonnes > chambre.getTypeChambre().getCapacitePersonnes()){
            System.out.print("Dépasse la capacité maximale. Réessayez : ");
            System.out.println("Entrez le nombre de personnes: ");
            nbrPersonnes = scanner.nextInt();
        }

        double montantTotal = chambre.getTypeChambre().getTarifNuit() * nbrNuits;
        double acompteMinimum = montantTotal * 0.3;

        System.out.printf("Montant total : %.2f CFA\n", montantTotal);
        System.out.printf("Acompte minimum (30%%) : %.2f CFA\n", acompteMinimum);
        System.out.print("Entrez le montant de l'acompte versé : ");
        double acompteVerse = scanner.nextDouble();
        while (acompteVerse < acompteMinimum) {
            System.out.print("Acompte insuffisant. Réessayez : ");
            acompteVerse = scanner.nextDouble();
        }
        while (acompteVerse > montantTotal){
            System.out.print("Acompte verse doit etre inferieur ou egal au montant total. Réessayez : ");
            acompteVerse = scanner.nextDouble();
        }

        scanner.nextLine();


        System.out.println("\n---- RÉCAPITULATIF ----");
        System.out.println("Client : " + nom + " " + prenom);
        System.out.println("Téléphone : " + telephone);
        if (!email.isEmpty()) System.out.println("Email : " + email);
        System.out.println("Chambre : " + chambre.getTypeChambre().getLibelle());
        System.out.println("Statut Chambre : " + chambre.getStatut());
        System.out.println("Date arrivée : " + dateArrive);
        System.out.println("Date départ : " + dateDepart);
        System.out.println("Nuits : " + nbrNuits);
        System.out.println("Personnes : " + nbrPersonnes);
        System.out.println("Montant total : " + montantTotal);
        System.out.println("Acompte versé : " + acompteVerse);

        System.out.print("Voulez vous confirmez votre reservation (oui/non) : ");
        String confirmation = scanner.nextLine();
        if(confirmation.equalsIgnoreCase("oui")) {
            Reservation reservation = new Reservation(chambre, nom, prenom, telephone, email, dateArrive, dateDepart,
                    nbrNuits, nbrPersonnes, montantTotal, acompteVerse, StatutReservation.CONFIRMEE);
            reservations.add(reservation);
            System.out.println("Reservation creer avec succes.");
        }else System.out.println("Reservation annulee.❌");
    }

    public static void arriveeAujourdhui(ArrayList<Reservation> reservations){
        boolean trouve = false;
        for(Reservation reservation : reservations){
            if(reservation.getDateArrivee().isEqual(LocalDate.now())){
                System.out.println(reservation);
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Aucune arrivee pour aujourd'hui.");
        }
    }
    public static void departAjourdhui(ArrayList<Reservation> reservations){
        boolean trouve = false;
        for(Reservation reservation : reservations){
            if(reservation.getDateDepart().isEqual(LocalDate.now())){
                System.out.println(reservation);
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("Aucun depart pour aujourd'hui.");
        }
    }
    public static void checkIn(ArrayList<Reservation> reservations){
        for(Reservation reservation : reservations){
            if(reservation.getDateArrivee().isEqual(LocalDate.now())){
                reservation.getChambre().setStatut(Statut.OCCUPEE);
            }
        }
        System.out.println("Chambre Occupee");
    }
    public static void checkOut(ArrayList<Reservation> reservations){
        for(Reservation reservation : reservations){
            if(reservation.getDateDepart().isEqual(LocalDate.now())){
                reservation.getChambre().setStatut(Statut.LIBRE);
            }
        }
        System.out.println("Chambre Liberee");
    }
    private static void menuPlanning(){
        System.out.println("1. Planning du jour");
        System.out.println("2. Planning de la semaine");
        System.out.println("3. Planning personnalise(entre 2 dates)");
        System.out.println("4. Recherche de disponibilités pour une période");
    }
    private static void affichage(Reservation reservation){
        String date = reservation.getChambre().getStatut() == Statut.OCCUPEE ? "Départ:"+reservation.getDateDepart() : "-";
        String nom = reservation.getChambre().getStatut() == Statut.OCCUPEE ? "M."+ reservation.getPrenomClient()+
                " "+ reservation.getNomClient() : "-";
        System.out.println(reservation.getChambre().getNumero()+" | "
                + reservation.getChambre().getStatut()+" | "+nom+ " | "+date);
    }
    private static void afficherPlanningJour(ArrayList<Reservation> reservations){
        System.out.println(" PLANNING DU "+LocalDate.now());
        System.out.println("======================");
        for(Reservation reservation : reservations){
            if(reservation.getDateArrivee().isEqual(LocalDate.now()) &&
            reservation.getChambre().getStatut() == Statut.OCCUPEE ||
            reservation.getChambre().getStatut() == Statut.LIBRE){
               affichage(reservation);
            }
        }
    }
    private static void afficherPlanningSemaine(ArrayList<Reservation> reservations){
        LocalDate dateAujourdhui = LocalDate.now();
        LocalDate debutSemaine = dateAujourdhui.with(DayOfWeek.MONDAY);
        LocalDate finSemaine = dateAujourdhui.with(DayOfWeek.SUNDAY);
        boolean trouve = false;
        for(Reservation reservation : reservations){
            if(!reservation.getDateArrivee().isAfter(finSemaine) && !reservation.getDateDepart().isBefore(debutSemaine)){
                trouve = true;
                affichage(reservation);
            }

        }
        if(!trouve){
            System.out.println("❌ Aucune chambre reserve cette semaine ");
        }
    }
    private static void afficherPlanningEntreDeuxDates(ArrayList<Reservation> reservations, LocalDate dateDebut, LocalDate dateFin){
        boolean trouve = false;
        for(Reservation reservation : reservations){
            if(reservation.getDateArrivee().isBefore(dateFin) && reservation.getDateDepart().isAfter(dateDebut)){
                trouve = true;
                affichage(reservation);
            }
        }
        if(!trouve){
            System.out.println("❌ Aucune chambre reserve entre " + dateDebut + " et " + dateFin);
        }
    }
    private static void afficherChambresDisponibles(ArrayList<Chambre> chambres, ArrayList<Reservation> reservations, LocalDate dateDebut, LocalDate dateFin){
        boolean trouve = false;
        for(Chambre chambre : chambres){
            boolean estDisponible = true;
            if (chambre.getStatut() != Statut.LIBRE) {
                continue;
            }
            for(Reservation reservation : reservations){
                if(reservation.getChambre().getId() == chambre.getId()){
                    LocalDate dateDepart = reservation.getDateDepart();
                    LocalDate dateArrivee = reservation.getDateArrivee();
                    if(dateDebut.isBefore(dateArrivee) && dateFin.isAfter(dateDepart)){
                        estDisponible = false;
                        break;
                    }
                }

            }
            if(estDisponible){
                System.out.println(chambre.getNumero()+" | "
                        + chambre.getStatut()+" | " + " - " +" | "+ " - ");
                trouve = true;
            }
        }
        if(!trouve){
            System.out.println("❌ Aucune chambre disponible");
        }

    }
    public static void afficherPlanning(ArrayList<Reservation> reservations, ArrayList<Chambre> chambres){
        menuPlanning();
        System.out.print("Entrez votre choix: ");
        int choix = scanner.nextInt();
        switch (choix){
            case 1:
                afficherPlanningJour(reservations);
                break;
            case 2:
                afficherPlanningSemaine(reservations);
                break;
            case 3:
                scanner.nextLine();
                LocalDate dateDebut = saisirDate("Entrez la date de debut format(dd/MM/yyyy): ");
                LocalDate dateFin = saisirDate("Entrez la date de fin format(dd/MM/yyyy): ");
                afficherPlanningEntreDeuxDates(reservations, dateDebut, dateFin);
                break;
            case 4:
                scanner.nextLine();
                LocalDate debut = saisirDate("Entrez la date de debut format(dd/MM/yyyy): ");
                LocalDate fin = saisirDate("Entrez la date de fin format(dd/MM/yyyy): ");
                afficherChambresDisponibles(chambres, reservations, debut, fin);
                break;
        }
    }

    public static void statistiqueChambres(ArrayList<Chambre> chambres, ArrayList<Reservation> reservations){
        if(reservations.isEmpty()){
            System.out.println("Il n'y a pas encore de reservation");
            return;
        }
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        Chambre chambrePlusReservee = null;
        Chambre chambreMoinsReservee = null;
        for(Chambre chambre : chambres){
            int cpt = 0;
            for(Reservation reservation : reservations){
                if(reservation.getChambre().getId() == chambre.getId()){
                    cpt++;
                }
            }
            if(cpt > max){
                max = cpt;
                chambrePlusReservee = chambre;
            }
            if(cpt < min){
                min = cpt;
                chambreMoinsReservee = chambre;
            }
        }
        if(chambrePlusReservee != null){
            System.out.println("La chambre la plus reservee est "+
            chambrePlusReservee.getTypeChambre().getLibelle()+" avec "+max+" reservation");
        }
        if(chambreMoinsReservee != null){
            System.out.println("La chambre la moins reservee est "+
            chambreMoinsReservee.getTypeChambre().getLibelle()+" avec "+min+" reservation");
        }
    }
}
