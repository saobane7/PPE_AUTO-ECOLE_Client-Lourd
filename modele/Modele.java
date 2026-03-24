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
	
	/************ Requetes User ****************/
	public static User selectWhereUser(String email, String mdp) {
		User unUser = null; 
		String requete ="select * from user where email ='"+email+"' and mdp='"+mdp+"';";
		try {
			uneBdd.seConnecter();
			Statement unStat = uneBdd.getMaConnexion().createStatement(); //prepare en PDO
			ResultSet unRes = unStat.executeQuery(requete); //execute en PDO
			if (unRes.next()) { //s'il y a un resultat 
				unUser = new User (unRes.getInt("iduser"), unRes.getString("nom"), 
						unRes.getString("prenom"), unRes.getString("email"), 
						unRes.getString("mdp"),unRes.getString("droits") ); 
			}
			unStat.close();
			uneBdd.seDeConnecter();
		}
		catch(SQLException exp) {
			System.out.println("Erreur d'execution de la requete :" + requete);
		}
		return unUser; 
	}
	 public static void updateUser(User unUser) {
		 String requete = "update user set nom'"+unUser.getNom()
		 + "', prenom = '" + unUser.getPrenom() + "', email = '"
		 +unUser.getEmail() + "', mdp ='"+ unUser.getMdp()+"',droits='"+unUser.getDroits()+"' where iduser =" + unUser.getIduser()+";"; 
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
	    executerRequete("update cours_theorique set titre='"+c.getTitre()+"', salle='"
	            +c.getSalle()+"' where id_cours="+c.getIdCours()+";");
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
	            +", statut='"+c.getStatut()+"', notes='"+c.getNotes() +"', type_vehicule='"+c.getNotes()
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
	public static void executerRequete (String requete) {
		 try {
				uneBdd.seConnecter();
				Statement unStat = uneBdd.getMaConnexion().createStatement(); 
				unStat.execute(requete);
				unStat.close();
				uneBdd.seDeConnecter();
			 }
			 catch(SQLException exp) {
					System.out.println("Erreur d'execution de la requete :" + requete);
			}
	}
}
	
	
