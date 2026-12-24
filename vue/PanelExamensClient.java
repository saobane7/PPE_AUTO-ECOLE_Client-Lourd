package vue;

import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controleur.AutoEcole;
import controleur.Controleur;
import controleur.Examen;
import controleur.Tableau;
import controleur.User;

public class PanelExamensClient extends PanelPrincipal {

    private JTable table;
    private Tableau unTableau;
    private JLabel lbInfo = new JLabel();

    public PanelExamensClient(String titre) {
        super(titre);

        String[] entetes = {"ID", "Type", "Date", "Heure", "Lieu", "Résultat", "Notes"};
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
        if (u == null || u.getIdClient() == 0) return;

        ArrayList<Examen> lesExamens = Controleur.selectExamensByClient(u.getIdClient());
        if (lesExamens.isEmpty()) {
            unTableau.setDonnees(new Object[0][7]);
            lbInfo.setText("Aucun examen.");
            return;
        }

        Object[][] mat = new Object[lesExamens.size()][7];
        for (int i = 0; i < lesExamens.size(); i++) {
            Examen ex = lesExamens.get(i);
            mat[i][0] = ex.getIdExamen();
            mat[i][1] = ex.getType();
            mat[i][2] = ex.getDateExamen();
            mat[i][3] = ex.getHeure();
            mat[i][4] = ex.getLieu();
            mat[i][5] = ex.getResultat();
            mat[i][6] = ex.getNotes();
        }
        unTableau.setDonnees(mat);
        lbInfo.setText("Nombre d'examens : " + mat.length);
    }
}