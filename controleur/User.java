package controleur;

public class User {
    private int iduser;
    private int idClient;
    private int idMoniteur;
    private String nom, prenom, email, mdp, droits;
    private String telephone;

    public User(int iduser, String nom, String prenom, String email, String mdp, String droits) {
        this.iduser = iduser;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.droits = droits;
        this.idClient = 0;
        this.idMoniteur = 0;
        this.telephone = "";
    }

    public User(String nom, String prenom, String email, String mdp, String droits) {
        this.iduser = 0;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.droits = droits;
        this.idClient = 0;
        this.idMoniteur = 0;
        this.telephone = "";
    }

    public int getIduser() { return iduser; }
    public void setIduser(int iduser) { this.iduser = iduser; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }
    public String getDroits() { return droits; }
    public void setDroits(String droits) { this.droits = droits; }
    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }
    public int getIdMoniteur() { return idMoniteur; }
    public void setIdMoniteur(int idMoniteur) { this.idMoniteur = idMoniteur; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
}