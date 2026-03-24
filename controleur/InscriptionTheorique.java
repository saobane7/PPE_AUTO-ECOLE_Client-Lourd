package controleur;

public class InscriptionTheorique {

    private int idInscription;
    private int idCours;
    private int idClient;
    private boolean present;

    public InscriptionTheorique(int idCours, int idClient, boolean present) {
        this.idCours = idCours;
        this.idClient = idClient;
        this.present = present;
    }

    public InscriptionTheorique(int idInscription, int idCours, int idClient, boolean present) {
        this(idCours, idClient, present);
        this.idInscription = idInscription;
    }
    
    // getters setters
    
	public int getIdInscription() {
		return idInscription;
	}

	public void setIdInscription(int idInscription) {
		this.idInscription = idInscription;
	}

	public int getIdCours() {
		return idCours;
	}

	public void setIdCours(int idCours) {
		this.idCours = idCours;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public boolean isPresent() {
		return present;
	}

	public void setPresent(boolean present) {
		this.present = present;
	}

    
}
