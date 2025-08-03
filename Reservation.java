import java.time.LocalDate;

public class Reservation {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public void setChambre(Chambre chambre) {
        this.chambre = chambre;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getPrenomClient() {
        return prenomClient;
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient = prenomClient;
    }

    public String getTelephoneClient() {
        return telephoneClient;
    }

    public void setTelephoneClient(String telephoneClient) {
        this.telephoneClient = telephoneClient;
    }

    public String getEmailClient() {
        return emailClient;
    }

    public void setEmailClient(String emailClient) {
        this.emailClient = emailClient;
    }

    public LocalDate getDateArrivee() {
        return dateArrivee;
    }

    public void setDateArrivee(LocalDate dateArrivee) {
        this.dateArrivee = dateArrivee;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(LocalDate dateDepart) {
        this.dateDepart = dateDepart;
    }

    public int getNombreNuits() {
        return nombreNuits;
    }

    public void setNombreNuits(int nombreNuits) {
        this.nombreNuits = nombreNuits;
    }

    public int getNombrePersonnes() {
        return nombrePersonnes;
    }

    public void setNombrePersonnes(int nombrePersonnes) {
        this.nombrePersonnes = nombrePersonnes;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public double getAcompteVerse() {
        return acompteVerse;
    }

    public void setAcompteVerse(double acompteVerse) {
        this.acompteVerse = acompteVerse;
    }

    public StatutReservation getStatut() {
        return statut;
    }

    public void setStatut(StatutReservation statut) {
        this.statut = statut;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }

    private int id;
    private String numero;
    private Chambre chambre;
    private String nomClient;
    private String prenomClient;
    private String telephoneClient;
    private String emailClient;
    private LocalDate dateArrivee;
    private LocalDate dateDepart;
    private int nombreNuits;
    private int nombrePersonnes;
    private double montantTotal;
    private double acompteVerse;
    private StatutReservation statut;
    private LocalDate dateReservation;
    private int cpt = 0;

    public Reservation(Chambre chambre, String nomClient, String prenomClient,
                       String telephoneClient, String emailClient, LocalDate dateArrivee, LocalDate dateDepart,
                       int nombreNuits, int nombrePersonnes, double montantTotal,
                       double acompteVerse, StatutReservation statut) {
        this.id = genererId();
        this.numero = genererNumeroReservation();
        this.chambre = chambre;
        this.nomClient = nomClient;
        this.prenomClient = prenomClient;
        this.telephoneClient = telephoneClient;
        this.emailClient = emailClient;
        this.dateArrivee = dateArrivee;
        this.dateDepart = dateDepart;
        this.nombreNuits = nombreNuits;
        this.nombrePersonnes = nombrePersonnes;
        this.montantTotal = montantTotal;
        this.acompteVerse = acompteVerse;
        this.statut = statut;
        this.dateReservation = LocalDate.now();
    }
    private int genererId(){
        cpt++;
        return cpt;
    }
    private String genererNumeroReservation(){
        return "RSV-"+LocalDate.now().getYear()+"-"+String.format("%03d", id);
    }

    @Override
    public String toString() {
        return "dateReservation=" + dateReservation +
                ", statut=" + statut +
                ", acompteVerse=" + acompteVerse +
                ", montantTotal=" + montantTotal +
                ", nombrePersonnes=" + nombrePersonnes +
                ", nombreNuits=" + nombreNuits +
                ", dateDepart=" + dateDepart +
                ", dateArrivee=" + dateArrivee +
                ", emailClient='" + emailClient + '\'' +
                ", telephoneClient='" + telephoneClient + '\'' +
                ", prenomClient='" + prenomClient + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", chambre=" + chambre +
                ", numero='" + numero + '\'' +
                ", id=" + id;
    }
}
