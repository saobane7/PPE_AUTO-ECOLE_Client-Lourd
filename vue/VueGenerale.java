package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controleur.AutoEcole;


public class VueGenerale extends JFrame implements ActionListener{
	
	private JPanel panelMenu = new JPanel();
	private JButton btProfil = new JButton("Profil");
	
	private JButton btClients = new JButton("Clients");
	private JButton btMoniteurs = new JButton("Moniteurs");
	private JButton btCoursPratique = new JButton("CoursPratique");
	private JButton btCoursTheorique = new JButton("CoursTheorique");
	
	private JButton btQuitter = new JButton("Quitter");
	
	//creation des panels
	private PanelProfil unPanelProfil = new PanelProfil("Gestion du profil");
	private PanelClients unPanelClients = new PanelClients("Gestion des Clients");
	private PanelMoniteurs unPanelMoniteurs = new PanelMoniteurs("Gestion des Moniteurs");
	private PanelCoursPratique unPanelCoursPratique= new PanelCoursPratique("Gestion des Cours Pratiques");
	private PanelCoursTheorique unPanelCoursTheorique = new PanelCoursTheorique("Gestion des Cours théoriques");
	private Object btProfesseurs;

	
	public VueGenerale() {
		this.setTitle("CL Scolarite Iris");
		this.setBounds(200, 10, 1000, 600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.getContentPane().setBackground(Color.gray);
		this.setLayout(null);
		
		//placement du panel avec les boutons
		this.panelMenu.setBounds(100, 10, 800, 30);
		this.panelMenu.setBackground(Color.gray);
		this.panelMenu.setLayout(new GridLayout(1, 6, 10, 10));
		this.panelMenu.add(this.btProfil);
		this.panelMenu.add(this.btClients);
		this.panelMenu.add(this.btMoniteurs);
		this.panelMenu.add(this.btCoursPratique);
		this.panelMenu.add(this.btCoursTheorique);
		this.panelMenu.add(this.btQuitter);
		this.add(this.panelMenu);
		
		// rendre les boutons ecoutables
		this.btProfil.addActionListener(this);
		this.btClients.addActionListener(this);
		this.btMoniteurs.addActionListener(this);
		this.btCoursPratique.addActionListener(this);
		this.btCoursTheorique.addActionListener(this);
		this.btQuitter.addActionListener(this);
		
		
		//ajouter les panels dans la fenetre
		this.add(this.unPanelProfil);
		this.add(this.unPanelClients);
		this.add(this.unPanelMoniteurs);
		this.add(this.unPanelCoursPratique);
		this.add(this.unPanelCoursTheorique);

		this.setVisible(true);
	}
	
	public void affichePanel(int choix) {
		this.unPanelProfil.setVisible(false);
		this.unPanelClients.setVisible(false);
		this.unPanelMoniteurs.setVisible(false);
		this.unPanelCoursPratique.setVisible(false);
		this.unPanelCoursTheorique.setVisible(false);
		switch (choix) {
		case 1 : this.unPanelProfil.setVisible(true);break;
		case 2 : this.unPanelClients.setVisible(true);break;
		case 3 : this.unPanelMoniteurs.setVisible(true);break;
		case 4 : this.unPanelCoursPratique.setVisible(true);break;
		case 5 : this.unPanelCoursTheorique.setVisible(true);break;
		
		}
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.btQuitter) {
			int retour = JOptionPane.showConfirmDialog(this, "Voulez-vous quitter l'application", "Quitter l'application", JOptionPane.YES_NO_OPTION);
			if(retour == 0) {
				AutoEcole.creerDetruireVueGenerale(false);
				AutoEcole.rendrevisibleVueConnexion(true);
			}
		}
		else if (e.getSource() == this.btProfil) {
			this.affichePanel(1);
		}
		else if (e.getSource() == this.btClients) {
			this.affichePanel(2);
		}
		else if (e.getSource() == this.btMoniteurs) {
			this.affichePanel(3);
		}
		else if (e.getSource() == this.btCoursPratique) {
			this.affichePanel(4);
		}
		else if (e.getSource() == this.btCoursTheorique) {
			this.affichePanel(5);
		}
	}

}
