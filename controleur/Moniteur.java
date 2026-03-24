package controleur;

public class Moniteur {

    private int idMoniteur;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String telephone;
    private String dateEmbauche;
    private String numeroAgrement;

    public Moniteur(String nom, String prenom, String email, String motDePasse,
                    String telephone, String dateEmbauche, String numeroAgrement) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.telephone = telephone;
        this.dateEmbauche = dateEmbauche;
        this.numeroAgrement = numeroAgrement;
    }

    public Moniteur(int idMoniteur, String nom, String prenom, String email, String motDePasse,
                    String telephone, String dateEmbauche, String numeroAgrement) {
        this(nom, prenom, email, motDePasse, telephone, dateEmbauche, numeroAgrement);
        this.idMoniteur = idMoniteur;
    }

    public int getIdMoniteur() { return idMoniteur; }
    public void setIdMoniteur(int idMoniteur) { this.idMoniteur = idMoniteur; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(String dateEmbauche) { this.dateEmbauche = dateEmbauche; }

    public String getNumeroAgrement() { return numeroAgrement; }
    public void setNumeroAgrement(String numeroAgrement) { this.numeroAgrement = numeroAgrement; }
}
