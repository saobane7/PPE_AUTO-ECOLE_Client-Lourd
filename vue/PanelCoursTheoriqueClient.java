package vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controleur.AutoEcole;
import controleur.CoursTheorique;
import controleur.Controleur;
import controleur.InscriptionTheorique;
import controleur.Tableau;
import controleur.User;

public class PanelCoursTheoriqueClient extends PanelPrincipal implements ActionListener {

    private JTable table;
    private JScrollPane scroll;
    private Tableau unTableau;
    private JButton btInscrire = new JButton("S'inscrire");
    private JButton btRafraichir = new JButton("Rafraîchir");
    private JLabel lbInfo = new JLabel();

    public PanelCoursTheoriqueClient(String titre) {
        super(titre);

        String[] entetes = {"ID", "Titre", "Date", "Début", "Fin", "Salle", "Places", "Inscrit"};
        unTableau = new Tableau(new Object[0][8], entetes);
        table = new JTable(unTableau);
        scroll = new JScrollPane(table);
        scroll.setBounds(50, 80, 850, 250);
        this.add(scroll);

        btInscrire.setBounds(50, 340, 150, 30);
        btRafraichir.setBounds(220, 340, 150, 30);
        this.add(btInscrire);
        this.add(btRafraichir);

        lbInfo.setBounds(400, 345, 500, 20);
        this.add(lbInfo);

        btInscrire.addActionListener(this);
        btRafraichir.addActionListener(this);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdClient() == 0) return;

        ArrayList<InscriptionTheorique> mesInscriptions = Controleur.selectInscriptionsByClient(u.getIdClient());
        Set<Integer> inscritSet = new HashSet<>();
        for (InscriptionTheorique ins : mesInscriptions) {
            inscritSet.add(ins.getIdCours());
        }

        ArrayList<CoursTheorique> tousLesCours = Controleur.selectAllCoursTheoriques("");
        ArrayList<CoursTheorique> aAfficher = new ArrayList<>();
        for (CoursTheorique c : tousLesCours) {
            boolean inscrit = inscritSet.contains(c.getIdCours());
            boolean disponible = "planifie".equals(c.getStatut());
            if (inscrit || disponible) {
                aAfficher.add(c);
            }
        }

        if (aAfficher.isEmpty()) {
            unTableau.setDonnees(new Object[0][8]);
            lbInfo.setText("Aucun cours théorique.");
            return;
        }

        Object[][] mat = new Object[aAfficher.size()][8];
        for (int i = 0; i < aAfficher.size(); i++) {
            CoursTheorique c = aAfficher.get(i);
            mat[i][0] = c.getIdCours();
            mat[i][1] = c.getTitre();
            mat[i][2] = c.getDateCours();
            mat[i][3] = c.getHeureDebut();
            mat[i][4] = c.getHeureFin();
            mat[i][5] = c.getSalle();
            mat[i][6] = c.getPlacesMax();
            mat[i][7] = inscritSet.contains(c.getIdCours()) ? "Oui" : "Non";
        }
        unTableau.setDonnees(mat);
        lbInfo.setText("Nombre de cours : " + mat.length);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btRafraichir) {
            actualiser();
        } else if (e.getSource() == btInscrire) {
            User u = AutoEcole.getUserConnecte();
            if (u == null) return;

            int ligne = table.getSelectedRow();
            if (ligne == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un cours.");
                return;
            }
            if ("Oui".equals(unTableau.getValueAt(ligne, 7).toString())) {
                JOptionPane.showMessageDialog(this, "Vous êtes déjà inscrit à ce cours.");
                return;
            }
            int idCours = Integer.parseInt(unTableau.getValueAt(ligne, 0).toString());
            InscriptionTheorique ins = new InscriptionTheorique(idCours, u.getIdClient(), false);
            Controleur.insertInscriptionTheorique(ins);
            JOptionPane.showMessageDialog(this, "Inscription réussie.");
            actualiser();
        }
    }
}