package controleur;

public class CoursPratique {

    private int idSeance;
    private String dateSeance;
    private String heureDebut;
    private String heureFin;
    private int idMoniteur;
    private int idClient;
    private String statut;
    private String notes;
    private String vehicule; 

    public CoursPratique(String dateSeance, String heureDebut, String heureFin,
                         int idMoniteur, int idClient, String statut, String notes , String vehicule) {
        this.dateSeance = dateSeance;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.idMoniteur = idMoniteur;
        this.idClient = idClient;
        this.statut = statut;
        this.notes = notes;
    }

    public CoursPratique(int idSeance, String dateSeance, String heureDebut, String heureFin,
                         int idMoniteur, int idClient, String statut, String notes , String vehicule) {
        this(dateSeance, heureDebut, heureFin, idMoniteur, idClient, statut, notes,  vehicule);
        this.idSeance = idSeance;
    }
    

    // getters setters

	public int getIdSeance() {
		return idSeance;
	}

	public void setIdSeance(int idSeance) {
		this.idSeance = idSeance;
	}

	public String getDateSeance() {
		return dateSeance;
	}

	public void setDateSeance(String dateSeance) {
		this.dateSeance = dateSeance;
	}

	public String getHeureDebut() {
		return heureDebut;
	}

	public void setHeureDebut(String heureDebut) {
		this.heureDebut = heureDebut;
	}

	public String getHeureFin() {
		return heureFin;
	}

	public void setHeureFin(String heureFin) {
		this.heureFin = heureFin;
	}

	public int getIdMoniteur() {
		return idMoniteur;
	}

	public void setIdMoniteur(int idMoniteur) {
		this.idMoniteur = idMoniteur;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public String getVehicule() {
		return vehicule;
	}

	public void setVehicule(String vehicule) {
		this.vehicule = vehicule;
	}

    
    
}
