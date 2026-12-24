package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controleur.AutoEcole;
import controleur.CoursPratique;
import controleur.Controleur;
import controleur.Moniteur;
import controleur.Tableau;
import controleur.User;

public class PanelCoursPratiqueClient extends PanelPrincipal implements ActionListener {

    private JPanel panelFiltre = new JPanel();
    private JButton btTous = new JButton("Tous");
    private JButton btPasses = new JButton("Passés");
    private JButton btAVenir = new JButton("À venir");

    private JTable table;
    private JScrollPane scroll;
    private Tableau unTableau;
    private JLabel lbInfo = new JLabel();

    private String filtreActif = "tous";

    public PanelCoursPratiqueClient(String titre) {
        super(titre);

        panelFiltre.setBounds(50, 50, 450, 30);
        panelFiltre.setLayout(new GridLayout(1, 3, 10, 10));
        panelFiltre.setBackground(Color.gray);
        panelFiltre.add(btTous);
        panelFiltre.add(btPasses);
        panelFiltre.add(btAVenir);
        this.add(panelFiltre);

        btTous.addActionListener(this);
        btPasses.addActionListener(this);
        btAVenir.addActionListener(this);

        String[] entetes = {"ID", "Date", "Début", "Fin", "Moniteur", "Véhicule", "Statut", "Notes"};
        unTableau = new Tableau(new Object[0][8], entetes);
        table = new JTable(unTableau);
        scroll = new JScrollPane(table);
        scroll.setBounds(50, 100, 850, 250);
        this.add(scroll);

        lbInfo.setBounds(50, 360, 500, 20);
        this.add(lbInfo);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdClient() == 0) return;

        ArrayList<CoursPratique> tous = Controleur.selectCoursPratiquesByClient(u.getIdClient());
        ArrayList<CoursPratique> affiches = new ArrayList<>();

        for (CoursPratique c : tous) {
            boolean termine = "termine".equals(c.getStatut());
            boolean planifie = "planifie".equals(c.getStatut());

            if ("tous".equals(filtreActif)) {
                affiches.add(c);
            } else if ("passes".equals(filtreActif) && termine) {
                affiches.add(c);
            } else if ("avenir".equals(filtreActif) && planifie) {
                affiches.add(c);
            }
        }

        if (affiches.isEmpty()) {
            unTableau.setDonnees(new Object[0][8]);
            if ("passes".equals(filtreActif)) lbInfo.setText("Aucun cours terminé.");
            else if ("avenir".equals(filtreActif)) lbInfo.setText("Aucun cours à venir.");
            else lbInfo.setText("Aucun cours.");
            return;
        }

        ArrayList<Moniteur> moniteurs = Controleur.selectAllMoniteurs("");
        Object[][] mat = new Object[affiches.size()][8];
        for (int i = 0; i < affiches.size(); i++) {
            CoursPratique c = affiches.get(i);
            String nomMoniteur = "";
            for (Moniteur m : moniteurs) {
                if (m.getIdMoniteur() == c.getIdMoniteur()) {
                    nomMoniteur = m.getPrenom() + " " + m.getNom();
                    break;
                }
            }
            mat[i][0] = c.getIdSeance();
            mat[i][1] = c.getDateSeance();
            mat[i][2] = c.getHeureDebut();
            mat[i][3] = c.getHeureFin();
            mat[i][4] = nomMoniteur;
            mat[i][5] = c.getVehicule();
            mat[i][6] = c.getStatut();
            mat[i][7] = c.getNotes();
        }
        unTableau.setDonnees(mat);
        lbInfo.setText("Nombre de cours : " + mat.length);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btTous) filtreActif = "tous";
        else if (e.getSource() == btPasses) filtreActif = "passes";
        else if (e.getSource() == btAVenir) filtreActif = "avenir";
        actualiser();
    }
}