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
import controleur.User;

public class VueGenerale extends JFrame implements ActionListener {

    private static final int P_PROFIL = 1;
    private static final int P_CLIENTS_ADMIN = 2;
    private static final int P_MONITEURS_ADMIN = 3;
    private static final int P_CP_ADMIN = 4;
    private static final int P_CT_ADMIN = 5;
    private static final int P_CP_CLIENT = 6;
    private static final int P_CT_CLIENT = 7;
    private static final int P_EXAMENS_CLIENT = 8;
    private static final int P_MON_MONITEUR_CLIENT = 9;
    private static final int P_ELEVES_MONITEUR = 10;
    private static final int P_COURS_MONITEUR = 11;
    private static final int P_STATS_MONITEUR = 12;

    private JPanel panelMenu = new JPanel();
    private JButton btProfil = new JButton("Profil");
    private JButton btClients = new JButton("Clients");
    private JButton btMoniteurs = new JButton("Moniteurs");
    private JButton btCoursPratique = new JButton("CoursPratique");
    private JButton btCoursTheorique = new JButton("CoursTheorique");
    private JButton btExamens = new JButton("Examens");
    private JButton btMonMoniteur = new JButton("Mon moniteur");
    private JButton btMesEleves = new JButton("Mes élèves");
    private JButton btMesCours = new JButton("Mes cours");
    private JButton btStats = new JButton("Statistiques");
    private JButton btQuitter = new JButton("Quitter");

    // Admin panels
    private PanelProfil unPanelProfil = new PanelProfil("Gestion du profil");
    private PanelClients unPanelClients = new PanelClients("Gestion des Clients");
    private PanelMoniteurs unPanelMoniteurs = new PanelMoniteurs("Gestion des Moniteurs");
    private PanelCoursPratique unPanelCoursPratiqueAdmin = new PanelCoursPratique("Gestion des Cours Pratiques");
    private PanelCoursTheorique unPanelCoursTheoriqueAdmin = new PanelCoursTheorique("Gestion des Cours théoriques");

    // Client panels
    private PanelCoursPratiqueClient unPanelCoursPratiqueClient = new PanelCoursPratiqueClient("Mes cours pratiques");
    private PanelCoursTheoriqueClient unPanelCoursTheoriqueClient = new PanelCoursTheoriqueClient("Cours théoriques");
    private PanelExamensClient unPanelExamensClient = new PanelExamensClient("Mes examens");
    private PanelMonMoniteurClient unPanelMonMoniteurClient = new PanelMonMoniteurClient("Mon moniteur");

    // Moniteur panels
    private PanelMesElevesMoniteur unPanelMesEleves = new PanelMesElevesMoniteur("Mes élèves");
    private PanelMesCoursMoniteur unPanelMesCours = new PanelMesCoursMoniteur("Mes cours");
    private PanelStatsMoniteur unPanelStats = new PanelStatsMoniteur("Statistiques");

    private String role;

    public VueGenerale() {
        this.setTitle("CL Scolarite Iris");
        this.setBounds(200, 10, 1000, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.getContentPane().setBackground(Color.gray);
        this.setLayout(null);

        User connected = AutoEcole.getUserConnecte();
        role = (connected == null) ? "admin" : connected.getDroits();

        this.panelMenu.setBounds(50, 10, 900, 30);
        this.panelMenu.setBackground(Color.gray);

        if ("client".equals(role)) {
            this.panelMenu.setLayout(new GridLayout(1, 6, 10, 10));
            this.panelMenu.add(btProfil);
            this.panelMenu.add(btCoursPratique);
            this.panelMenu.add(btCoursTheorique);
            this.panelMenu.add(btExamens);
            this.panelMenu.add(btMonMoniteur);
            this.panelMenu.add(btQuitter);
        } else if ("moniteur".equals(role)) {
            this.panelMenu.setLayout(new GridLayout(1, 5, 10, 10));
            this.panelMenu.add(btProfil);
            this.panelMenu.add(btMesEleves);
            this.panelMenu.add(btMesCours);
            this.panelMenu.add(btStats);
            this.panelMenu.add(btQuitter);
        } else {
            this.panelMenu.setLayout(new GridLayout(1, 6, 10, 10));
            this.panelMenu.add(btProfil);
            this.panelMenu.add(btClients);
            this.panelMenu.add(btMoniteurs);
            this.panelMenu.add(btCoursPratique);
            this.panelMenu.add(btCoursTheorique);
            this.panelMenu.add(btQuitter);
        }
        this.add(this.panelMenu);

        btProfil.addActionListener(this);
        btClients.addActionListener(this);
        btMoniteurs.addActionListener(this);
        btCoursPratique.addActionListener(this);
        btCoursTheorique.addActionListener(this);
        btExamens.addActionListener(this);
        btMonMoniteur.addActionListener(this);
        btMesEleves.addActionListener(this);
        btMesCours.addActionListener(this);
        btStats.addActionListener(this);
        btQuitter.addActionListener(this);

        // Ajout de tous les panneaux (masqués par défaut)
        this.add(unPanelProfil);
        this.add(unPanelClients);
        this.add(unPanelMoniteurs);
        this.add(unPanelCoursPratiqueAdmin);
        this.add(unPanelCoursTheoriqueAdmin);
        this.add(unPanelCoursPratiqueClient);
        this.add(unPanelCoursTheoriqueClient);
        this.add(unPanelExamensClient);
        this.add(unPanelMonMoniteurClient);
        this.add(unPanelMesEleves);
        this.add(unPanelMesCours);
        this.add(unPanelStats);

        this.affichePanel(P_PROFIL);
        this.setVisible(true);
    }

    public void affichePanel(int choix) {
        unPanelProfil.setVisible(false);
        unPanelClients.setVisible(false);
        unPanelMoniteurs.setVisible(false);
        unPanelCoursPratiqueAdmin.setVisible(false);
        unPanelCoursTheoriqueAdmin.setVisible(false);
        unPanelCoursPratiqueClient.setVisible(false);
        unPanelCoursTheoriqueClient.setVisible(false);
        unPanelExamensClient.setVisible(false);
        unPanelMonMoniteurClient.setVisible(false);
        unPanelMesEleves.setVisible(false);
        unPanelMesCours.setVisible(false);
        unPanelStats.setVisible(false);

        switch (choix) {
            case P_PROFIL: unPanelProfil.setVisible(true); break;
            case P_CLIENTS_ADMIN: unPanelClients.setVisible(true); break;
            case P_MONITEURS_ADMIN: unPanelMoniteurs.setVisible(true); break;
            case P_CP_ADMIN: unPanelCoursPratiqueAdmin.setVisible(true); break;
            case P_CT_ADMIN: unPanelCoursTheoriqueAdmin.setVisible(true); break;
            case P_CP_CLIENT: unPanelCoursPratiqueClient.setVisible(true); unPanelCoursPratiqueClient.actualiser(); break;
            case P_CT_CLIENT: unPanelCoursTheoriqueClient.setVisible(true); unPanelCoursTheoriqueClient.actualiser(); break;
            case P_EXAMENS_CLIENT: unPanelExamensClient.setVisible(true); unPanelExamensClient.actualiser(); break;
            case P_MON_MONITEUR_CLIENT: unPanelMonMoniteurClient.setVisible(true); unPanelMonMoniteurClient.actualiser(); break;
            case P_ELEVES_MONITEUR: unPanelMesEleves.setVisible(true); unPanelMesEleves.actualiser(); break;
            case P_COURS_MONITEUR: unPanelMesCours.setVisible(true); unPanelMesCours.actualiser(); break;
            case P_STATS_MONITEUR: unPanelStats.setVisible(true); unPanelStats.actualiser(); break;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btQuitter) {
            int retour = JOptionPane.showConfirmDialog(this, "Voulez-vous quitter l'application", "Quitter", JOptionPane.YES_NO_OPTION);
            if (retour == 0) {
                AutoEcole.creerDetruireVueGenerale(false);
                AutoEcole.rendrevisibleVueConnexion(true);
            }
        } else if (e.getSource() == btProfil) {
            this.affichePanel(P_PROFIL);
        } else if (e.getSource() == btClients) {
            this.affichePanel(P_CLIENTS_ADMIN);
        } else if (e.getSource() == btMoniteurs) {
            this.affichePanel(P_MONITEURS_ADMIN);
        } else if (e.getSource() == btCoursPratique) {
            if ("client".equals(role)) this.affichePanel(P_CP_CLIENT);
            else this.affichePanel(P_CP_ADMIN);
        } else if (e.getSource() == btCoursTheorique) {
            if ("client".equals(role)) this.affichePanel(P_CT_CLIENT);
            else this.affichePanel(P_CT_ADMIN);
        } else if (e.getSource() == btExamens) {
            this.affichePanel(P_EXAMENS_CLIENT);
        } else if (e.getSource() == btMonMoniteur) {
            this.affichePanel(P_MON_MONITEUR_CLIENT);
        } else if (e.getSource() == btMesEleves) {
            this.affichePanel(P_ELEVES_MONITEUR);
        } else if (e.getSource() == btMesCours) {
            this.affichePanel(P_COURS_MONITEUR);
        } else if (e.getSource() == btStats) {
            this.affichePanel(P_STATS_MONITEUR);
        }
    }
}