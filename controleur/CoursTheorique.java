package controleur;

public class CoursTheorique {

    private int idCours;
    private String titre;
    private String dateCours;
    private String heureDebut;
    private String heureFin;
    private String salle;
    private int placesMax;
    private String statut;

    public CoursTheorique(String titre, String dateCours, String heureDebut,
                          String heureFin, String salle, int placesMax, String statut) {
        this.titre = titre;
        this.dateCours = dateCours;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.salle = salle;
        this.placesMax = placesMax;
        this.statut = statut;
    }

    public CoursTheorique(int idCours, String titre, String dateCours, String heureDebut,
                          String heureFin, String salle, int placesMax, String statut) {
        this(titre, dateCours, heureDebut, heureFin, salle, placesMax, statut);
        this.idCours = idCours;
    }
    
 // getters setters
    

	public int getIdCours() {
		return idCours;
	}

	public void setIdCours(int idCours) {
		this.idCours = idCours;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getDateCours() {
		return dateCours;
	}

	public void setDateCours(String dateCours) {
		this.dateCours = dateCours;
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

	public String getSalle() {
		return salle;
	}

	public void setSalle(String salle) {
		this.salle = salle;
	}

	public int getPlacesMax() {
		return placesMax;
	}

	public void setPlacesMax(int placesMax) {
		this.placesMax = placesMax;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

}
