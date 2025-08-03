import java.time.LocalDate;

public class Chambre {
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

    public TypeChambre getTypeChambre() {
        return typeChambre;
    }

    public void setTypeChambre(TypeChambre typeChambre) {
        this.typeChambre = typeChambre;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public int getEtage() {
        return etage;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    public boolean isClimatisation() {
        return climatisation;
    }

    public void setClimatisation(boolean climatisation) {
        this.climatisation = climatisation;
    }

    public boolean isBalcon() {
        return balcon;
    }

    public void setBalcon(boolean balcon) {
        this.balcon = balcon;
    }

    public boolean isVueOcean() {
        return vueOcean;
    }

    public void setVueOcean(boolean vueOcean) {
        this.vueOcean = vueOcean;
    }

    public LocalDate getDateDerniereRenovation() {
        return dateDerniereRenovation;
    }

    public void setDateDerniereRenovation(LocalDate dateDerniereRenovation) {
        this.dateDerniereRenovation = dateDerniereRenovation;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    private int id;
    private String numero;
    private TypeChambre typeChambre;
    private Statut statut;
    private int etage;
    private boolean climatisation;
    private boolean balcon;
    private boolean vueOcean;
    private LocalDate dateDerniereRenovation;
    private LocalDate dateCreation;
    private int cpt = 0;
    public Chambre(TypeChambre typeChambre, Statut statut, int etage, boolean climatisation,
                   boolean balcon, boolean vueOcean, LocalDate dateDerniereRenovation, LocalDate dateCreation) {
        this.id = genererId();
        this.typeChambre = typeChambre;
        this.etage = etage;
        this.numero = generateNumeroChambre();
        this.statut = statut;
        this.climatisation = climatisation;
        this.balcon = balcon;
        this.vueOcean = vueOcean;
        this.dateDerniereRenovation = dateDerniereRenovation;
        this.dateCreation = dateCreation;
    }

    private int genererId(){
        cpt++;
        return cpt;
    }
    private String generateNumeroChambre(){
        return "CH-"+typeChambre.getLibelle()+"-0"+etage+"-"+String.format("%03d", id);
    }

    @Override
    public String toString() {
        return "id = " + id +
                ", numero = " + numero +
                ", typeChambre = " + typeChambre.getLibelle() +
                ", statut = " + statut +
                ", etage = " + etage +
                ", climatisation = " + climatisation +
                ", balcon = " + balcon +
                ", vueOcean = " + vueOcean +
                ", dateDerniereRenovation = " + dateDerniereRenovation +
                ", dateCreation = " + dateCreation ;

    }
}
