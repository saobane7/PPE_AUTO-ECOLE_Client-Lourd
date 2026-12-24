package modele;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

 
import controleur.Client;
import controleur.CoursPratique;
import controleur.CoursTheorique;
 
import controleur.Examen;
import controleur.InscriptionTheorique;
 
import controleur.Moniteur;
 
import controleur.User;

public class Modele {
	//liste des requetes SQL 
	private static BDD uneBdd = new BDD("localhost","sat_auto", "root", "" ); 
	
	//private static BDD uneBdd = new BDD("172.20.1.101","sat_auto", "user", "user" ); 
	
	/************ Requetes User ****************/
	
	public static User selectWhereUser(String email, String mdp) {
	    User unUser = null;

	    // 1) Client
	    String requeteClient = "select * from client where email='" + email + "' and mot_de_passe='" + mdp + "';";
	    try {
	        uneBdd.seConnecter();
	        Statement unStat = uneBdd.getMaConnexion().createStatement();
	        ResultSet unRes = unStat.executeQuery(requeteClient);
	        if (unRes.next()) {
	            unUser = new User(0, unRes.getString("nom"), unRes.getString("prenom"),
	                    unRes.getString("email"), unRes.getString("mot_de_passe"), "client");
	            unUser.setIdClient(unRes.getInt("id_client"));
	            unUser.setTelephone(unRes.getString("telephone"));
	            System.out.println("[DEBUG] Client trouvé : id_client=" + unRes.getInt("id_client"));
	        }
	        unStat.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException exp) { System.out.println("Erreur client : " + requeteClient); exp.printStackTrace(); }

	    // 2) Admin
	    if (unUser == null) {
	        String requeteAdmin = "select * from admin where email='" + email + "' and mdp='" + mdp + "';";
	        try {
	            uneBdd.seConnecter();
	            Statement unStat = uneBdd.getMaConnexion().createStatement();
	            ResultSet unRes = unStat.executeQuery(requeteAdmin);
	            if (unRes.next()) {
	                unUser = new User(unRes.getInt("id_admin"), unRes.getString("nom"), unRes.getString("prenom"),
	                        unRes.getString("email"), unRes.getString("mdp"), "admin");
	                unUser.setIdClient(0);
	                unUser.setTelephone(unRes.getString("telephone"));
	                System.out.println("[DEBUG] Admin trouvé : id_admin=" + unRes.getInt("id_admin"));
	            }
	            unStat.close();
	            uneBdd.seDeConnecter();
	        } catch(SQLException exp) { System.out.println("Erreur admin : " + requeteAdmin); exp.printStackTrace(); }
	    }

	    // 3) Moniteur
	    if (unUser == null) {
	        String requeteMoniteur = "select * from moniteur where email='" + email + "' and mot_de_passe='" + mdp + "';";
	        try {
	            uneBdd.seConnecter();
	            Statement unStat = uneBdd.getMaConnexion().createStatement();
	            ResultSet unRes = unStat.executeQuery(requeteMoniteur);
	            if (unRes.next()) {
	                unUser = new User(0, unRes.getString("nom"), unRes.getString("prenom"),
	                        unRes.getString("email"), unRes.getString("mot_de_passe"), "moniteur");
	                unUser.setIdClient(0);
	                unUser.setIdMoniteur(unRes.getInt("id_moniteur"));
	                unUser.setTelephone(unRes.getString("telephone"));
	                System.out.println("[DEBUG] Moniteur trouvé : id_moniteur=" + unRes.getInt("id_moniteur"));
	            }
	            unStat.close();
	            uneBdd.seDeConnecter();
	        } catch(SQLException exp) { System.out.println("Erreur moniteur : " + requeteMoniteur); exp.printStackTrace(); }
	    }

	    return unUser;
	}
	public static void updateUser(User unUser) {
	    String requete;
	    if (unUser.getIdClient() > 0) {
	        requete = "update client set nom='" + unUser.getNom()
	            + "', prenom='" + unUser.getPrenom()
	            + "', email='" + unUser.getEmail()
	            + "', mot_de_passe='" + unUser.getMdp()
	            + "', telephone='" + unUser.getTelephone()
	            + "' where id_client=" + unUser.getIdClient() + ";";
	    } else if (unUser.getIdMoniteur() > 0) {
	        requete = "update moniteur set nom='" + unUser.getNom()
	            + "', prenom='" + unUser.getPrenom()
	            + "', email='" + unUser.getEmail()
	            + "', mot_de_passe='" + unUser.getMdp()
	            + "', telephone='" + unUser.getTelephone()
	            + "' where id_moniteur=" + unUser.getIdMoniteur() + ";";
	    } else {
	        requete = "update admin set nom='" + unUser.getNom()
	            + "', prenom='" + unUser.getPrenom()
	            + "', email='" + unUser.getEmail()
	            + "', mdp='" + unUser.getMdp()
	            + "', telephone='" + unUser.getTelephone()
	            + "' where id_admin=" + unUser.getIduser() + ";";
	    }
	    executerRequete(requete);
	}
	/************ REQUETES CLIENTS *************/
	
	public static void insertClient(Client unClient) {
	    String requete = "insert into client values (null,'"+unClient.getNom()+"','"
	            +unClient.getPrenom()+"','"+unClient.getEmail()+"','"+unClient.getMotDePasse()+"','"
	            +unClient.getTelephone()+"','"+unClient.getDateNaissance()+"','"+unClient.getType()+"');";
	    executerRequete(requete);
	}

	public static void deleteClient(int idClient) {
	    String requete = "delete from client where id_client = "+idClient+";";
	    executerRequete(requete);
	}

	public static void updateClient(Client unClient) {
	    String requete = "update client set nom='"+unClient.getNom()+"', prenom='"
	            +unClient.getPrenom()+"', email='"+unClient.getEmail()+"', mot_de_passe='"
	            +unClient.getMotDePasse()+"', telephone='"+unClient.getTelephone()
	            +"', date_naissance='"+unClient.getDateNaissance()+"', type='"+unClient.getType()
	            +"' where id_client="+unClient.getIdClient()+";";
	    executerRequete(requete);
	}

	public static ArrayList<Client> selectAllClients(String filtre){
	    ArrayList<Client> lesClients = new ArrayList<>();
	    String requete;

	    if(filtre.equals("")){
	        requete="select * from client;";
	    } else {
	        requete="select * from client where nom like '%"+filtre+"%' or prenom like '%"+filtre+"%';";
	    }

	    try{
	        uneBdd.seConnecter();
	        Statement unStat=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=unStat.executeQuery(requete);

	        while(rs.next()){
	            Client unClient=new Client(rs.getInt("id_client"),
	                    rs.getString("nom"),rs.getString("prenom"),rs.getString("email"),
	                    rs.getString("mot_de_passe"),rs.getString("telephone"),
	                    rs.getString("date_naissance"),rs.getString("type"));
	            lesClients.add(unClient);
	        }
	        unStat.close();
	        uneBdd.seDeConnecter();
	    }
	    catch(SQLException exp){
	        System.out.println("Erreur :"+requete);
	    }
	    return lesClients;
	}
	
	
	
	/************ REQUETES MONITEURS *************/
	
	public static void insertMoniteur(Moniteur m){
	    String requete="insert into moniteur values(null,'"+m.getNom()+"','"+m.getPrenom()+"','"
	            +m.getEmail()+"','"+m.getMotDePasse()+"','"+m.getTelephone()+"','"
	            +m.getDateEmbauche()+"','"+m.getNumeroAgrement()+"');";
	    executerRequete(requete);
	}

	public static void deleteMoniteur(int id){
	    executerRequete("delete from moniteur where id_moniteur="+id+";");
	}

	public static void updateMoniteur(Moniteur m){
	    String requete="update moniteur set nom='"+m.getNom()+"', prenom='"+m.getPrenom()
	            +"', email='"+m.getEmail()+"', mot_de_passe='"+m.getMotDePasse()
	            +"', telephone='"+m.getTelephone()+"', date_embauche='"+m.getDateEmbauche()
	            +"', numero_agrement='"+m.getNumeroAgrement()+"' where id_moniteur="+m.getIdMoniteur()+";";
	    executerRequete(requete);
	}

	public static ArrayList<Moniteur> selectAllMoniteurs(String filtre){
	    ArrayList<Moniteur> liste=new ArrayList<>();
	    String req=filtre.equals("")?"select * from moniteur;":
	            "select * from moniteur where nom like '%"+filtre+"%';";

	    try{
	        uneBdd.seConnecter();
	        Statement st=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=st.executeQuery(req);

	        while(rs.next()){
	            liste.add(new Moniteur(rs.getInt("id_moniteur"),
	                    rs.getString("nom"),rs.getString("prenom"),rs.getString("email"),
	                    rs.getString("mot_de_passe"),rs.getString("telephone"),
	                    rs.getString("date_embauche"),rs.getString("numero_agrement")));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    }catch(SQLException e){System.out.println(req);}
	    return liste;
	}
	
	/************ REQUETES COURS THEORIQUE *************/
	
	public static void insertCoursTheorique(CoursTheorique c){
	    executerRequete("insert into cours_theorique values(null,'"+c.getTitre()+"','"
	            +c.getDateCours()+"','"+c.getHeureDebut()+"','"+c.getHeureFin()+"','"
	            +c.getSalle()+"',"+c.getPlacesMax()+",'"+c.getStatut()+"');");
	}

	public static void deleteCoursTheorique(int id){
	    executerRequete("delete from cours_theorique where id_cours="+id+";");
	}

	public static void updateCoursTheorique(CoursTheorique c){
	    String requete = "update cours_theorique set titre='" + c.getTitre()
	        + "', date_cours='" + c.getDateCours()
	        + "', heure_debut='" + c.getHeureDebut()
	        + "', heure_fin='" + c.getHeureFin()
	        + "', salle='" + c.getSalle()
	        + "', places_max=" + c.getPlacesMax()
	        + ", statut='" + c.getStatut()
	        + "' where id_cours=" + c.getIdCours() + ";";
	    executerRequete(requete);
	}

	public static ArrayList<CoursTheorique> selectAllCoursTheoriques(String filtre){
	    ArrayList<CoursTheorique> liste=new ArrayList<>();
	    String req=filtre.equals("")?"select * from cours_theorique;":
	            "select * from cours_theorique where titre like '%"+filtre+"%';";

	    try{
	        uneBdd.seConnecter();
	        Statement st=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=st.executeQuery(req);

	        while(rs.next()){
	            liste.add(new CoursTheorique(rs.getInt("id_cours"),
	                    rs.getString("titre"),rs.getString("date_cours"),
	                    rs.getString("heure_debut"),rs.getString("heure_fin"),
	                    rs.getString("salle"),rs.getInt("places_max"),rs.getString("statut")));
	        }
	        st.close(); uneBdd.seDeConnecter();
	    }catch(SQLException e){}
	    return liste;
	}

	
	
	
	
	/************ REQUETES INSCRIPTION THEORIQUE *************/
	
	public static void insertInscriptionTheorique(InscriptionTheorique i){
	    String requete = "insert into inscription_theorique values(null,"
	            +i.getIdCours()+","+i.getIdClient()+","+i.isPresent()+");";
	    executerRequete(requete);
	}

	public static void deleteInscriptionTheorique(int id){
	    executerRequete("delete from inscription_theorique where id_inscription="+id+";");
	}

	public static void updateInscriptionTheorique(InscriptionTheorique i){
	    String requete="update inscription_theorique set id_cours="+i.getIdCours()
	            +", id_client="+i.getIdClient()+", present="+i.isPresent()
	            +" where id_inscription="+i.getIdInscription()+";";
	    executerRequete(requete);
	}

	public static ArrayList<InscriptionTheorique> selectAllInscriptionsTheoriques(String filtre){
	    ArrayList<InscriptionTheorique> liste=new ArrayList<>();
	    String req="select * from inscription_theorique;";

	    try{
	        uneBdd.seConnecter();
	        Statement st=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=st.executeQuery(req);

	        while(rs.next()){
	            liste.add(new InscriptionTheorique(
	                    rs.getInt("id_inscription"),
	                    rs.getInt("id_cours"),
	                    rs.getInt("id_client"),
	                    rs.getBoolean("present")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    }catch(SQLException e){
	        System.out.println(req);
	    }
	    return liste;
	}

	
	/************ REQUETES COURS PRATIQUES*************/
	
	public static void insertCoursPratique(CoursPratique c){
	    String requete="insert into cours_pratique values(null,'"+c.getDateSeance()+"','"
	            +c.getHeureDebut()+"','"+c.getHeureFin()+"',"+c.getIdMoniteur()+","
	            +c.getIdClient()+",'"+c.getVehicule() +"','"+c.getStatut()+"','"+c.getNotes()+"');";
	    executerRequete(requete);
	}

	public static void deleteCoursPratique(int id){
	    executerRequete("delete from cours_pratique where id_seance="+id+";");
	}

	public static void updateCoursPratique(CoursPratique c){
	    String requete="update cours_pratique set date_seance='"+c.getDateSeance()
	            +"', heure_debut='"+c.getHeureDebut()+"', heure_fin='"+c.getHeureFin()
	            +"', id_moniteur="+c.getIdMoniteur()+", id_client="+c.getIdClient()
	            +", statut='"+c.getStatut()+"', notes='"+c.getNotes() +"', type_vehicule='"+c.getVehicule()
	            +"' where id_seance="+c.getIdSeance()+";";
	    executerRequete(requete);
	}

	public static ArrayList<CoursPratique> selectAllCoursPratiques(String filtre){
	    ArrayList<CoursPratique> liste=new ArrayList<>();
	    String req="select * from cours_pratique;";

	    try{
	        uneBdd.seConnecter();
	        Statement st=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=st.executeQuery(req);

	        while(rs.next()){
	            liste.add(new CoursPratique(
	                    rs.getInt("id_seance"),
	                    rs.getString("date_seance"),
	                    rs.getString("heure_debut"),
	                    rs.getString("heure_fin"),
	                    rs.getInt("id_moniteur"),
	                    rs.getInt("id_client"),
	                    rs.getString("statut"),
	                    rs.getString("notes"), 
	                    rs.getString("type_vehicule")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    }catch(SQLException e){
	        System.out.println(req);
	    }
	    return liste;
	}

	
	
	
	/************ EXAMEN*************/
	
	public static void insertExamen(Examen e){
	    String requete="insert into examen values(null,'"+e.getType()+"','"
	            +e.getDateExamen()+"','"+e.getHeure()+"',"+e.getIdClient()
	            +",'"+e.getLieu()+"','"+e.getResultat()+"','"+e.getNotes()+"');";
	    executerRequete(requete);
	}

	public static void deleteExamen(int id){
	    executerRequete("delete from examen where id_examen="+id+";");
	}

	public static void updateExamen(Examen e){
	    String requete="update examen set type='"+e.getType()+"', date_examen='"
	            +e.getDateExamen()+"', heure='"+e.getHeure()+"', id_client="+e.getIdClient()
	            +", lieu='"+e.getLieu()+"', resultat='"+e.getResultat()+"', notes='"
	            +e.getNotes()+"' where id_examen="+e.getIdExamen()+";";
	    executerRequete(requete);
	}

	public static ArrayList<Examen> selectAllExamens(String filtre){
	    ArrayList<Examen> liste=new ArrayList<>();
	    String req="select * from examen;";

	    try{
	        uneBdd.seConnecter();
	        Statement st=uneBdd.getMaConnexion().createStatement();
	        ResultSet rs=st.executeQuery(req);

	        while(rs.next()){
	            liste.add(new Examen(
	                    rs.getInt("id_examen"),
	                    rs.getString("type"),
	                    rs.getString("date_examen"),
	                    rs.getString("heure"),
	                    rs.getInt("id_client"),
	                    rs.getString("lieu"),
	                    rs.getString("resultat"),
	                    rs.getString("notes")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    }catch(SQLException e){
	        System.out.println(req);
	    }
	    return liste;
	}
	

	    
	/******************* Autres méthodes *******************/
	public static boolean executerRequete(String requete) {
	    try {
	        uneBdd.seConnecter();
	        if (uneBdd.getMaConnexion() == null) {
	            System.out.println("ERREUR : connexion BDD null. Requête non exécutée : " + requete);
	            return false;
	        }
	        Statement unStat = uneBdd.getMaConnexion().createStatement();
	        int nb = unStat.executeUpdate(requete);
	        unStat.close();
	        uneBdd.seDeConnecter();
	        System.out.println("[SQL OK] " + nb + " ligne(s) affectée(s) : " + requete);
	        return nb > 0;
	    } catch(SQLException exp) {
	        System.out.println("ERREUR SQL : " + requete);
	        exp.printStackTrace();
	        return false;
	    }
	}
	
	// Récupère le cours pratique du jour pour un client donné
	public static CoursPratique selectCoursPratiqueDuJour(int idClient) {
	    CoursPratique cours = null;
	    String requete = "SELECT * FROM cours_pratique WHERE id_client=" + idClient 
                + " AND date_seance = CURDATE() AND statut != 'annule' "
                + "ORDER BY heure_debut ASC LIMIT 1;";
	    try {
	        uneBdd.seConnecter();
	        Statement unStat = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = unStat.executeQuery(requete);
	        if (rs.next()) {
	            cours = new CoursPratique(
	                rs.getInt("id_seance"),
	                rs.getString("date_seance"),
	                rs.getString("heure_debut"),
	                rs.getString("heure_fin"),
	                rs.getInt("id_moniteur"),
	                rs.getInt("id_client"),
	                rs.getString("statut"),
	                rs.getString("notes"),
	                rs.getString("type_vehicule")
	            );
	        }
	        unStat.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur cours du jour : " + requete); }
	    return cours;
	}

	// Récupère le prochain cours pratique (futur) pour un client donné
	public static CoursPratique selectProchainCoursPratique(int idClient) {
	    CoursPratique cours = null;
	    String requete = "SELECT * FROM cours_pratique WHERE id_client=" + idClient 
                + " AND statut = 'planifie' "
                + "ORDER BY date_seance ASC, heure_debut ASC LIMIT 1;";
	    try {
	        uneBdd.seConnecter();
	        Statement unStat = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = unStat.executeQuery(requete);
	        if (rs.next()) {
	            cours = new CoursPratique(
	                rs.getInt("id_seance"),
	                rs.getString("date_seance"),
	                rs.getString("heure_debut"),
	                rs.getString("heure_fin"),
	                rs.getInt("id_moniteur"),
	                rs.getInt("id_client"),
	                rs.getString("statut"),
	                rs.getString("notes"),
	                rs.getString("type_vehicule")
	            );
	        }
	        unStat.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur prochain cours : " + requete); }
	    return cours;
	}

	// Récupère les statistiques des heures pour un client
	public static int[] getStatsHeuresClient(int idClient) {
	    int[] stats = new int[4]; // [total_effectuees, total_programmees]
	    // Total effectuées (statut = 'termine')
	    String req1 = "SELECT SUM(TIMESTAMPDIFF(MINUTE, heure_debut, heure_fin)) AS total FROM cours_pratique WHERE id_client=" + idClient + " AND statut='termine';";
	    // Total programmées (statut = 'planifie')
	    String req2 = "SELECT SUM(TIMESTAMPDIFF(MINUTE, heure_debut, heure_fin)) AS total FROM cours_pratique WHERE id_client=" + idClient + " AND statut='planifie';";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(req1);
	        if (rs.next()) stats[0] = rs.getInt("total");
	        rs = st.executeQuery(req2);
	        if (rs.next()) stats[1] = rs.getInt("total");
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur stats"); }
	    // Convertir minutes en heures (arrondi à 0.5 près par exemple)
	    stats[0] = stats[0] / 60; // heures pleines
	    stats[1] = stats[1] / 60;
	    return stats;
	}

	// Récupère les 3 prochains cours pratiques pour un client
	public static ArrayList<CoursPratique> selectTroisProchainsCours(int idClient) {
	    ArrayList<CoursPratique> liste = new ArrayList<>();
	 // Dans Modele.selectTroisProchainsCours
	    String requete = "SELECT * FROM cours_pratique WHERE id_client=" + idClient 
                + " AND statut = 'planifie' "
                + " AND date_seance >= CURDATE() "
                + "ORDER BY date_seance ASC, heure_debut ASC LIMIT 3;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new CoursPratique(
	                rs.getInt("id_seance"),
	                rs.getString("date_seance"),
	                rs.getString("heure_debut"),
	                rs.getString("heure_fin"),
	                rs.getInt("id_moniteur"),
	                rs.getInt("id_client"),
	                rs.getString("statut"),
	                rs.getString("notes"),
	                rs.getString("type_vehicule")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur 3 prochains"); }
	    return liste;
	}
	
	public static ArrayList<CoursPratique> selectCoursPratiquesByClient(int idClient) {
	    ArrayList<CoursPratique> liste = new ArrayList<>();
	    String requete = "SELECT * FROM cours_pratique WHERE id_client=" + idClient
	        + " ORDER BY date_seance DESC, heure_debut DESC;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new CoursPratique(
	                rs.getInt("id_seance"),
	                rs.getString("date_seance"),
	                rs.getString("heure_debut"),
	                rs.getString("heure_fin"),
	                rs.getInt("id_moniteur"),
	                rs.getInt("id_client"),
	                rs.getString("statut"),
	                rs.getString("notes"),
	                rs.getString("type_vehicule")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur cours pratiques client : " + requete); }
	    return liste;
	}

	public static ArrayList<Examen> selectExamensByClient(int idClient) {
	    ArrayList<Examen> liste = new ArrayList<>();
	    String requete = "SELECT * FROM examen WHERE id_client=" + idClient
	        + " ORDER BY date_examen DESC, heure DESC;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new Examen(
	                rs.getInt("id_examen"),
	                rs.getString("type"),
	                rs.getString("date_examen"),
	                rs.getString("heure"),
	                rs.getInt("id_client"),
	                rs.getString("lieu"),
	                rs.getString("resultat"),
	                rs.getString("notes")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur examens client : " + requete); }
	    return liste;
	}

	public static Moniteur selectMoniteurById(int idMoniteur) {
	    Moniteur m = null;
	    String requete = "SELECT * FROM moniteur WHERE id_moniteur=" + idMoniteur + ";";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        if (rs.next()) {
	            m = new Moniteur(
	                rs.getInt("id_moniteur"),
	                rs.getString("nom"),
	                rs.getString("prenom"),
	                rs.getString("email"),
	                rs.getString("mot_de_passe"),
	                rs.getString("telephone"),
	                rs.getString("date_embauche"),
	                rs.getString("numero_agrement")
	            );
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur moniteur : " + requete); }
	    return m;
	}

	public static ArrayList<InscriptionTheorique> selectInscriptionsByClient(int idClient) {
	    ArrayList<InscriptionTheorique> liste = new ArrayList<>();
	    String requete = "SELECT * FROM inscription_theorique WHERE id_client=" + idClient + ";";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new InscriptionTheorique(
	                rs.getInt("id_inscription"),
	                rs.getInt("id_cours"),
	                rs.getInt("id_client"),
	                rs.getBoolean("present")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur inscriptions : " + requete); }
	    return liste;
	}

	public static ArrayList<CoursTheorique> selectCoursTheoriquesDisponibles() {
	    ArrayList<CoursTheorique> liste = new ArrayList<>();
	    String requete = "SELECT * FROM cours_theorique WHERE statut='planifie'"
	        + " AND date_cours >= CURDATE() ORDER BY date_cours ASC, heure_debut ASC;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new CoursTheorique(
	                rs.getInt("id_cours"),
	                rs.getString("titre"),
	                rs.getString("date_cours"),
	                rs.getString("heure_debut"),
	                rs.getString("heure_fin"),
	                rs.getString("salle"),
	                rs.getInt("places_max"),
	                rs.getString("statut")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur cours théoriques dispo : " + requete); }
	    return liste;
	}
	
	public static ArrayList<CoursPratique> selectCoursPratiquesByMoniteur(int idMoniteur) {
	    ArrayList<CoursPratique> liste = new ArrayList<>();
	    String requete = "SELECT * FROM cours_pratique WHERE id_moniteur=" + idMoniteur
	        + " ORDER BY date_seance DESC, heure_debut DESC;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new CoursPratique(
	                rs.getInt("id_seance"), rs.getString("date_seance"),
	                rs.getString("heure_debut"), rs.getString("heure_fin"),
	                rs.getInt("id_moniteur"), rs.getInt("id_client"),
	                rs.getString("statut"), rs.getString("notes"),
	                rs.getString("type_vehicule")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur cours moniteur : " + requete); }
	    return liste;
	}

	public static ArrayList<Client> selectElevesByMoniteur(int idMoniteur) {
	    ArrayList<Client> liste = new ArrayList<>();
	    String requete = "SELECT DISTINCT c.* FROM client c "
	        + "INNER JOIN cours_pratique cp ON c.id_client = cp.id_client "
	        + "WHERE cp.id_moniteur=" + idMoniteur
	        + " ORDER BY c.nom ASC, c.prenom ASC;";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(requete);
	        while (rs.next()) {
	            liste.add(new Client(
	                rs.getInt("id_client"), rs.getString("nom"), rs.getString("prenom"),
	                rs.getString("email"), rs.getString("mot_de_passe"),
	                rs.getString("telephone"), rs.getString("date_naissance"),
	                rs.getString("type")
	            ));
	        }
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur élèves moniteur : " + requete); }
	    return liste;
	}

	// Renvoie : [0]=total cours, [1]=cours terminés, [2]=cours planifiés,
//	           [3]=nb élèves distincts, [4]=heures effectuées, [5]=heures programmées
	public static int[] getStatsMoniteur(int idMoniteur) {
	    int[] stats = new int[6];
	    String req1 = "SELECT COUNT(*) AS n FROM cours_pratique WHERE id_moniteur=" + idMoniteur + ";";
	    String req2 = "SELECT COUNT(*) AS n FROM cours_pratique WHERE id_moniteur=" + idMoniteur + " AND statut='termine';";
	    String req3 = "SELECT COUNT(*) AS n FROM cours_pratique WHERE id_moniteur=" + idMoniteur + " AND statut='planifie';";
	    String req4 = "SELECT COUNT(DISTINCT id_client) AS n FROM cours_pratique WHERE id_moniteur=" + idMoniteur + ";";
	    String req5 = "SELECT COALESCE(SUM(TIMESTAMPDIFF(MINUTE, heure_debut, heure_fin)),0) AS n "
	                + "FROM cours_pratique WHERE id_moniteur=" + idMoniteur + " AND statut='termine';";
	    String req6 = "SELECT COALESCE(SUM(TIMESTAMPDIFF(MINUTE, heure_debut, heure_fin)),0) AS n "
	                + "FROM cours_pratique WHERE id_moniteur=" + idMoniteur + " AND statut='planifie';";
	    try {
	        uneBdd.seConnecter();
	        Statement st = uneBdd.getMaConnexion().createStatement();
	        ResultSet rs = st.executeQuery(req1); if (rs.next()) stats[0] = rs.getInt("n");
	        rs = st.executeQuery(req2); if (rs.next()) stats[1] = rs.getInt("n");
	        rs = st.executeQuery(req3); if (rs.next()) stats[2] = rs.getInt("n");
	        rs = st.executeQuery(req4); if (rs.next()) stats[3] = rs.getInt("n");
	        rs = st.executeQuery(req5); if (rs.next()) stats[4] = rs.getInt("n") / 60;
	        rs = st.executeQuery(req6); if (rs.next()) stats[5] = rs.getInt("n") / 60;
	        st.close();
	        uneBdd.seDeConnecter();
	    } catch(SQLException e) { System.out.println("Erreur stats moniteur"); }
	    return stats;
	}

	public static ArrayList<Client> selectElevesByMoniteurForStats(int idMoniteur) {
	    return selectElevesByMoniteur(idMoniteur);
	}
	
	public static void updateStatutCoursPratique(int idSeance, String statut) {
	    String requete = "update cours_pratique set statut='" + statut
	        + "' where id_seance=" + idSeance + ";";
	    executerRequete(requete);
	}

	public static void updateStatutCoursTheorique(int idCours, String statut) {
	    String requete = "update cours_theorique set statut='" + statut
	        + "' where id_cours=" + idCours + ";";
	    executerRequete(requete);
	}
}
	
	
