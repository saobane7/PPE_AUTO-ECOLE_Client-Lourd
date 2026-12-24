package vue;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JTextArea;

import controleur.AutoEcole;
import controleur.CoursPratique;
import controleur.Controleur;
import controleur.Moniteur;
import controleur.User;

public class PanelMonMoniteurClient extends PanelPrincipal {

    private JTextArea txtInfos = new JTextArea();

    public PanelMonMoniteurClient(String titre) {
        super(titre);

        txtInfos.setBounds(50, 80, 800, 250);
        txtInfos.setBackground(Color.LIGHT_GRAY);
        txtInfos.setEditable(false);
        txtInfos.setFont(new Font("Monospaced", Font.PLAIN, 14));
        this.add(txtInfos);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdClient() == 0) return;

        CoursPratique prochain = Controleur.selectProchainCoursPratique(u.getIdClient());
        if (prochain == null) {
            txtInfos.setText("Aucun cours programmé, donc pas de moniteur à afficher.");
            return;
        }

        Moniteur m = Controleur.selectMoniteurById(prochain.getIdMoniteur());
        if (m == null) {
            txtInfos.setText("Moniteur non trouvé.");
            return;
        }

        txtInfos.setText(
            "===== MON MONITEUR =====\n\n" +
            "Nom : " + m.getNom() + "\n" +
            "Prénom : " + m.getPrenom() + "\n" +
            "Email : " + m.getEmail() + "\n" +
            "Téléphone : " + m.getTelephone() + "\n" +
            "Date d'embauche : " + m.getDateEmbauche() + "\n" +
            "Numéro d'agrément : " + m.getNumeroAgrement() + "\n"
        );
    }
}