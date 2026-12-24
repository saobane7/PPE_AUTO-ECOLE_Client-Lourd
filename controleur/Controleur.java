package controleur;

import java.util.ArrayList;

import modele.Modele;

public class Controleur {

	public static User selectWhereUser(String email, String mdp) {
		//controler email, controler mdp 
		
		return Modele.selectWhereUser(email, mdp);
	}
	public static void updateUser(User unUser) {
		Modele.updateUser(unUser);
	}
	/*********************CLIENT*************/
	public static void insertClient(Client unClient) {
	    Modele.insertClient(unClient);
	}

	public static ArrayList<Client> selectAllClients(String filtre) {
	    return Modele.selectAllClients(filtre);
	}

	public static void deleteClient(int idClient) {
	    Modele.deleteClient(idClient);
	}

	public static void updateClient(Client unClient) {
	    Modele.updateClient(unClient);
	}
	/**********************Moniteur*********************/
	
	public static void insertMoniteur(Moniteur unMoniteur) {
	    Modele.insertMoniteur(unMoniteur);
	}

	public static ArrayList<Moniteur> selectAllMoniteurs(String filtre) {
	    return Modele.selectAllMoniteurs(filtre);
	}

	public static void deleteMoniteur(int idMoniteur) {
	    Modele.deleteMoniteur(idMoniteur);
	}

	public static void updateMoniteur(Moniteur unMoniteur) {
	    Modele.updateMoniteur(unMoniteur);
	}
	
	/**********************COURS THEORIQUE*********************/
	
	public static void insertCoursTheorique(CoursTheorique unCours) {
	    Modele.insertCoursTheorique(unCours);
	}

	public static ArrayList<CoursTheorique> selectAllCoursTheoriques(String filtre) {
	    return Modele.selectAllCoursTheoriques(filtre);
	}

	public static void deleteCoursTheorique(int idCours) {
	    Modele.deleteCoursTheorique(idCours);
	}

	public static void updateCoursTheorique(CoursTheorique unCours) {
	    Modele.updateCoursTheorique(unCours);
	}
	
	/**********************INSCRIPTION THEORIQUE*********************/
	
	public static void insertInscriptionTheorique(InscriptionTheorique uneInscription) {
	    Modele.insertInscriptionTheorique(uneInscription);
	}

	public static ArrayList<InscriptionTheorique> selectAllInscriptionsTheoriques(String filtre) {
	    return Modele.selectAllInscriptionsTheoriques(filtre);
	}

	public static void deleteInscriptionTheorique(int idInscription) {
	    Modele.deleteInscriptionTheorique(idInscription);
	}

	public static void updateInscriptionTheorique(InscriptionTheorique uneInscription) {
	    Modele.updateInscriptionTheorique(uneInscription);
	}
	
	/**********************COURS PRATIQUE******************/

	
	public static void insertCoursPratique(CoursPratique unCours) {
	    Modele.insertCoursPratique(unCours);
	}

	public static ArrayList<CoursPratique> selectAllCoursPratiques(String filtre) {
	    return Modele.selectAllCoursPratiques(filtre);
	}

	public static void deleteCoursPratique(int idSeance) {
	    Modele.deleteCoursPratique(idSeance);
	}

	public static void updateCoursPratique(CoursPratique unCours) {
	    Modele.updateCoursPratique(unCours);
	}
	
	/**********************EXAMEN******************/
	
	
	public static void insertExamen(Examen unExamen) {
	    Modele.insertExamen(unExamen);
	}

	public static ArrayList<Examen> selectAllExamens(String filtre) {
	    return Modele.selectAllExamens(filtre);
	}

	public static void deleteExamen(int idExamen) {
	    Modele.deleteExamen(idExamen);
	}

	public static void updateExamen(Examen unExamen) {
	    Modele.updateExamen(unExamen);
	}
	
	
	/*****************BESOIN**********************/
	
	public static CoursPratique selectCoursPratiqueDuJour(int idClient) {
	    return Modele.selectCoursPratiqueDuJour(idClient);
	}

	public static CoursPratique selectProchainCoursPratique(int idClient) {
	    return Modele.selectProchainCoursPratique(idClient);
	}

	public static int[] getStatsHeuresClient(int idClient) {
	    return Modele.getStatsHeuresClient(idClient);
	}

	public static ArrayList<CoursPratique> selectTroisProchainsCours(int idClient) {
	    return Modele.selectTroisProchainsCours(idClient);
	}
	
	public static ArrayList<CoursPratique> selectCoursPratiquesByClient(int idClient) {
	    return Modele.selectCoursPratiquesByClient(idClient);
	}
	public static ArrayList<Examen> selectExamensByClient(int idClient) {
	    return Modele.selectExamensByClient(idClient);
	}
	public static Moniteur selectMoniteurById(int idMoniteur) {
	    return Modele.selectMoniteurById(idMoniteur);
	}
	public static ArrayList<InscriptionTheorique> selectInscriptionsByClient(int idClient) {
	    return Modele.selectInscriptionsByClient(idClient);
	}
	public static ArrayList<CoursTheorique> selectCoursTheoriquesDisponibles() {
	    return Modele.selectCoursTheoriquesDisponibles();
	}
	
	public static ArrayList<CoursPratique> selectCoursPratiquesByMoniteur(int idMoniteur) {
	    return Modele.selectCoursPratiquesByMoniteur(idMoniteur);
	}
	public static ArrayList<Client> selectElevesByMoniteur(int idMoniteur) {
	    return Modele.selectElevesByMoniteur(idMoniteur);
	}
	public static int[] getStatsMoniteur(int idMoniteur) {
	    return Modele.getStatsMoniteur(idMoniteur);
	}
	
	public static void updateStatutCoursPratique(int idSeance, String statut) {
	    Modele.updateStatutCoursPratique(idSeance, statut);
	}

	public static void updateStatutCoursTheorique(int idCours, String statut) {
	    Modele.updateStatutCoursTheorique(idCours, statut);
	}




}