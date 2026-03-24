package controleur;
import vue.VueConnexion;
import vue.VueGenerale;

public class AutoEcole {
	private static VueConnexion uneVueConnexion;
	private static VueGenerale uneVueGenerale;
	
	private static User userConnecte = null;
	
	
	public static void main(String[] args) {
		uneVueConnexion = new VueConnexion();
	}
	
	
	public static User getUserConnecte() {
		return userConnecte;
	}


	public static void setUserConnecte(User userConnecte) {
		AutoEcole.userConnecte = userConnecte;
	}


	public static void rendrevisibleVueConnexion(boolean action) {
		uneVueConnexion.setVisible(action);
	}
	
	public static void creerDetruireVueGenerale(boolean action) {
		if(action == true) {
			uneVueGenerale = new VueGenerale();
		}else {
			uneVueGenerale.dispose();
		}
	}
	

}
