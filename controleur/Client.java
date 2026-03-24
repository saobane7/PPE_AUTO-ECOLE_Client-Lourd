package controleur;

public class Client {

    private int idClient;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String telephone;
    private String dateNaissance;
    private String type;

    // Sans ID
    public Client(String nom, String prenom, String email, String motDePasse,
                  String telephone, String dateNaissance, String type) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.telephone = telephone;
        this.dateNaissance = dateNaissance;
        this.type = type;
    }

    // Avec ID
    public Client(int idClient, String nom, String prenom, String email, String motDePasse,
                  String telephone, String dateNaissance, String type) {
        this(nom, prenom, email, motDePasse, telephone, dateNaissance, type);
        this.idClient = idClient;
    }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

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

    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
