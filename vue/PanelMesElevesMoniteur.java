package vue;

import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controleur.AutoEcole;
import controleur.Client;
import controleur.Controleur;
import controleur.Tableau;
import controleur.User;

public class PanelMesElevesMoniteur extends PanelPrincipal {

    private JTable table;
    private Tableau unTableau;
    private JLabel lbInfo = new JLabel();

    public PanelMesElevesMoniteur(String titre) {
        super(titre);

        String[] entetes = {"ID", "Nom", "Prénom", "Email", "Téléphone", "Naissance", "Type"};
        unTableau = new Tableau(new Object[0][7], entetes);
        table = new JTable(unTableau);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 80, 850, 250);
        this.add(scroll);

        lbInfo.setBounds(50, 340, 500, 20);
        this.add(lbInfo);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdMoniteur() == 0) return;

        ArrayList<Client> eleves = Controleur.selectElevesByMoniteur(u.getIdMoniteur());
        if (eleves.isEmpty()) {
            unTableau.setDonnees(new Object[0][7]);
            lbInfo.setText("Aucun élève pour le moment.");
            return;
        }

        Object[][] mat = new Object[eleves.size()][7];
        for (int i = 0; i < eleves.size(); i++) {
            Client c = eleves.get(i);
            mat[i][0] = c.getIdClient();
            mat[i][1] = c.getNom();
            mat[i][2] = c.getPrenom();
            mat[i][3] = c.getEmail();
            mat[i][4] = c.getTelephone();
            mat[i][5] = c.getDateNaissance();
            mat[i][6] = c.getType();
        }
        unTableau.setDonnees(mat);
        lbInfo.setText("Nombre d'élèves : " + mat.length);
    }
}