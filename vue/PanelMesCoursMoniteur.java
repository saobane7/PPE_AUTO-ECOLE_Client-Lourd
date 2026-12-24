package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controleur.AutoEcole;
import controleur.Client;
import controleur.Controleur;
import controleur.CoursPratique;
import controleur.Tableau;
import controleur.User;

public class PanelMesCoursMoniteur extends PanelPrincipal implements ActionListener {

    private JPanel panelFiltre = new JPanel();
    private JButton btTous = new JButton("Tous");
    private JButton btPasses = new JButton("Passés");
    private JButton btAVenir = new JButton("À venir");

    private JPanel panelActions = new JPanel();
    private JButton btTerminer = new JButton("Terminer le cours");
    private JButton btAnnulerCours = new JButton("Annuler le cours");

    private JTable table;
    private Tableau unTableau;
    private JLabel lbInfo = new JLabel();
    private String filtreActif = "tous";

    public PanelMesCoursMoniteur(String titre) {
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

        String[] entetes = {"ID", "Date", "Début", "Fin", "Élève", "Véhicule", "Statut", "Notes"};
        unTableau = new Tableau(new Object[0][8], entetes);
        table = new JTable(unTableau);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 100, 850, 230);
        this.add(scroll);

        panelActions.setBounds(50, 340, 450, 30);
        panelActions.setLayout(new GridLayout(1, 2, 10, 10));
        panelActions.setBackground(Color.gray);
        panelActions.add(btTerminer);
        panelActions.add(btAnnulerCours);
        this.add(panelActions);

        btTerminer.addActionListener(this);
        btAnnulerCours.addActionListener(this);

        lbInfo.setBounds(520, 345, 400, 20);
        this.add(lbInfo);
    }

    public void actualiser() {
        User u = AutoEcole.getUserConnecte();
        if (u == null || u.getIdMoniteur() == 0) return;

        ArrayList<CoursPratique> tous = Controleur.selectCoursPratiquesByMoniteur(u.getIdMoniteur());
        ArrayList<CoursPratique> affiches = new ArrayList<>();

        for (CoursPratique c : tous) {
            boolean termine = "termine".equals(c.getStatut());
            boolean planifie = "planifie".equals(c.getStatut());
            if ("tous".equals(filtreActif)) affiches.add(c);
            else if ("passes".equals(filtreActif) && termine) affiches.add(c);
            else if ("avenir".equals(filtreActif) && planifie) affiches.add(c);
        }

        if (affiches.isEmpty()) {
            unTableau.setDonnees(new Object[0][8]);
            if ("passes".equals(filtreActif)) lbInfo.setText("Aucun cours terminé.");
            else if ("avenir".equals(filtreActif)) lbInfo.setText("Aucun cours à venir.");
            else lbInfo.setText("Aucun cours.");
            return;
        }

        ArrayList<Client> clients = Controleur.selectAllClients("");
        Object[][] mat = new Object[affiches.size()][8];
        for (int i = 0; i < affiches.size(); i++) {
            CoursPratique c = affiches.get(i);
            String nomEleve = "";
            for (Client cl : clients) {
                if (cl.getIdClient() == c.getIdClient()) {
                    nomEleve = cl.getPrenom() + " " + cl.getNom();
                    break;
                }
            }
            mat[i][0] = c.getIdSeance();
            mat[i][1] = c.getDateSeance();
            mat[i][2] = c.getHeureDebut();
            mat[i][3] = c.getHeureFin();
            mat[i][4] = nomEleve;
            mat[i][5] = c.getVehicule();
            mat[i][6] = c.getStatut();
            mat[i][7] = c.getNotes();
        }
        unTableau.setDonnees(mat);
        lbInfo.setText("Nombre de cours : " + mat.length);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btTous) { filtreActif = "tous"; actualiser(); }
        else if (e.getSource() == btPasses) { filtreActif = "passes"; actualiser(); }
        else if (e.getSource() == btAVenir) { filtreActif = "avenir"; actualiser(); }
        else if (e.getSource() == btTerminer) changerStatut("termine");
        else if (e.getSource() == btAnnulerCours) changerStatut("annule");
    }

    private void changerStatut(String statut) {
        int ligne = table.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un cours.");
            return;
        }
        int id = Integer.parseInt(unTableau.getValueAt(ligne, 0).toString());
        Controleur.updateStatutCoursPratique(id, statut);
        actualiser();
    }
}