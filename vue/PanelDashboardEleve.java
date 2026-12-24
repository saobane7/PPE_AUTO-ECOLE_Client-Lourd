package vue;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JTextArea;

import controleur.CoursPratique;
import controleur.Controleur;
import controleur.User;

public class PanelDashboardEleve extends PanelPrincipal {

    private JLabel lbBienvenue;
    private JTextArea txtStats;
    private JTextArea txtProchainsCours;

    public PanelDashboardEleve(String titre) {
        super(titre);

        lbBienvenue = new JLabel("Bienvenue sur votre espace élève");
        lbBienvenue.setBounds(50, 50, 400, 30);
        lbBienvenue.setFont(new Font("Arial", Font.BOLD, 16));
        this.add(lbBienvenue);

        txtStats = new JTextArea();
        txtStats.setBounds(50, 100, 400, 150);
        txtStats.setBackground(Color.LIGHT_GRAY);
        txtStats.setEditable(false);
        txtStats.setFont(new Font("Monospaced", Font.PLAIN, 12));
        this.add(txtStats);

        txtProchainsCours = new JTextArea();
        txtProchainsCours.setBounds(50, 270, 400, 100);
        txtProchainsCours.setBackground(Color.LIGHT_GRAY);
        txtProchainsCours.setEditable(false);
        txtProchainsCours.setFont(new Font("Monospaced", Font.PLAIN, 12));
        this.add(txtProchainsCours);
    }

    public void actualiserDashboard(User unUser) {
        if (unUser == null || !"client".equals(unUser.getDroits())) return;

        int idClient = unUser.getIdClient();
        lbBienvenue.setText("Bienvenue " + unUser.getPrenom() + " " + unUser.getNom());

        // 1. Statistiques
        int[] stats = Controleur.getStatsHeuresClient(idClient);
        int totalObligatoire = 20;
        int effectuees = stats[0];
        int programmees = stats[1];
        int restant = totalObligatoire - (effectuees + programmees);
        if (restant < 0) restant = 0;

        String statsText = "--- BILAN DES HEURES DE CONDUITE ---\n\n" +
                           "Heures obligatoires : " + totalObligatoire + "h\n" +
                           "Heures effectuées   : " + effectuees + "h\n" +
                           "Heures programmées  : " + programmees + "h\n" +
                           "Heures restantes    : " + restant + "h\n";
        txtStats.setText(statsText);

        // 2. Trois prochains cours
        ArrayList<CoursPratique> prochains = Controleur.selectTroisProchainsCours(idClient);
        String coursText = "--- PROCHAINS COURS (trois cours  au max) ---\n\n";
        if (prochains.isEmpty()) {
            coursText += "Aucun cours programmé.";
        } else {
            for (CoursPratique c : prochains) {
                coursText += "Le " + c.getDateSeance() + " à " + c.getHeureDebut() +
                             " - Moniteur : " + c.getIdMoniteur() + "\n";
            }
        }
        txtProchainsCours.setText(coursText);
    }
}