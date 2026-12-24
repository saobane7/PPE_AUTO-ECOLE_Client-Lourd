package vue;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JTextArea;

import controleur.AutoEcole;
import controleur.Controleur;
import controleur.User;

public class PanelStatsMoniteur extends PanelPrincipal {

    private JTextArea txtStats = new JTextArea();

    public PanelStatsMoniteur(String titre) {
        super(titre);

        txtStats.setBounds(50, 80, 800, 250);
        txtStats.setBackground(Color.LIGHT_GRAY);
        txtStats.setEditable(false);
        txtStats.setFont(new Font("Monospaced", Font.PLAIN, 14));
        this.add(txtStats);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdMoniteur() == 0) return;

        int[] s = Controleur.getStatsMoniteur(u.getIdMoniteur());

        txtStats.setText(
            "===== STATISTIQUES =====\n\n" +
            "Nombre total de cours      : " + s[0] + "\n" +
            "Cours terminés             : " + s[1] + "\n" +
            "Cours planifiés            : " + s[2] + "\n" +
            "Nombre d'élèves distincts  : " + s[3] + "\n" +
            "Heures effectuées          : " + s[4] + "h\n" +
            "Heures programmées         : " + s[5] + "h\n"
        );
    }
}