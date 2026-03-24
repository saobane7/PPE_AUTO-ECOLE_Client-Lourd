package controleur;

public class Examen {

    private int idExamen;
    private String type;
    private String dateExamen;
    private String heure;
    private int idClient;
    private String lieu;
    private String resultat;
    private String notes;

    public Examen(String type, String dateExamen, String heure,
                 int idClient, String lieu, String resultat, String notes) {
        this.type = type;
        this.dateExamen = dateExamen;
        this.heure = heure;
        this.idClient = idClient;
        this.lieu = lieu;
        this.resultat = resultat;
        this.notes = notes;
    }

    public Examen(int idExamen, String type, String dateExamen, String heure,
                 int idClient, String lieu, String resultat, String notes) {
        this(type, dateExamen, heure, idClient, lieu, resultat, notes);
        this.idExamen = idExamen;
    }
    
    // getters setters

	public int getIdExamen() {
		return idExamen;
	}

	public void setIdExamen(int idExamen) {
		this.idExamen = idExamen;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDateExamen() {
		return dateExamen;
	}

	public void setDateExamen(String dateExamen) {
		this.dateExamen = dateExamen;
	}

	public String getHeure() {
		return heure;
	}

	public void setHeure(String heure) {
		this.heure = heure;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public String getLieu() {
		return lieu;
	}

	public void setLieu(String lieu) {
		this.lieu = lieu;
	}

	public String getResultat() {
		return resultat;
	}

	public void setResultat(String resultat) {
		this.resultat = resultat;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

 
    
}
