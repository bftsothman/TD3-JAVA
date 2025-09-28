package scolarite;

public class Personnel extends Personne{
	protected String adresse;
    protected float salaire;

    public Personnel() {
        super();
        this.adresse = "";
        this.salaire = 0;
    }
    public Personnel(String nom, byte age, String adresse, float salaire) {
        super(nom, age);
        this.adresse = adresse;
        this.salaire = salaire;
    }

    public Personnel(Personnel personnel) {
        super(personnel);
        this.adresse = personnel.adresse;
        this.salaire = personnel.salaire;
    }
    public void setPersonnel(String nom, byte age, String adresse, float salaire) {
        super.setPersonne(nom, age);
        this.adresse = adresse;
        this.salaire = salaire;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public float getSalaire() {
        return this.salaire;
    }
    
    public String toString() {
        return super.toString() + ", Adresse : " + this.adresse + ", Salaire : " + this.salaire;
    }}                                                                            