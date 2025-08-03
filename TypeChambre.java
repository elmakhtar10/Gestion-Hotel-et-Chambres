public class TypeChambre {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getTarifNuit() {
        return tarifNuit;
    }

    public void setTarifNuit(double tarifNuit) {
        this.tarifNuit = tarifNuit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCapacitePersonnes() {
        return capacitePersonnes;
    }

    public void setCapacitePersonnes(int capacitePersonnes) {
        this.capacitePersonnes = capacitePersonnes;
    }

    private int id;
    private String code;
    private String libelle;// Standard, Deluxe, Suite, Présidentielle
    private double tarifNuit;
    private String description;
    private int capacitePersonnes;
    private int cpt = 0;

    public TypeChambre(String libelle, double tarifNuit, String description, int capacitePersonnes) {
        this.id = genererId();
        this.code = code();
        this.libelle = libelle;
        this.tarifNuit = tarifNuit;
        this.description = description;
        this.capacitePersonnes = capacitePersonnes;
    }
    private int genererId(){
        cpt++;
        return cpt;
    }
    private String code(){
        return "TC-"+"-"+libelle+"-"+String.format("%03d", id);
    }
}
