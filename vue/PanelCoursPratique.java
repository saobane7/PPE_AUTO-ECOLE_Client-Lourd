package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;

import controleur.Client;
import controleur.Moniteur;
import controleur.CoursPratique;
import controleur.Controleur;
import controleur.Tableau;

public class PanelCoursPratique extends PanelPrincipal implements ActionListener {

    private JPanel panelForm = new JPanel();

    private JTextField txtDate = new JTextField();
    private JTextField txtDebut = new JTextField();
    private JTextField txtFin = new JTextField();
    private JTextField txtVehicule = new JTextField();
    private JTextField txtStatut = new JTextField();
    private JTextField txtNote = new JTextField();

    private JComboBox<String> cbMoniteur = new JComboBox<>();
    private JComboBox<String> cbClient = new JComboBox<>();

    private JButton btAnnuler = new JButton("Annuler");
    private JButton btValider = new JButton("Valider");
    private JButton btModifier = new JButton("Modifier");
    private JButton btSupprimer = new JButton("Supprimer");

    private JPanel panelActions = new JPanel();
    private JButton btTerminer = new JButton("Terminer le cours");
    private JButton btAnnulerCours = new JButton("Annuler le cours");

    private JTable table;
    private JScrollPane scroll;
    private Tableau unTableau;

    private JPanel panelFiltre = new JPanel();
    private JTextField txtFiltre = new JTextField();
    private JButton btFiltrer = new JButton("Filtrer");

    private JLabel lbNb = new JLabel();

    public PanelCoursPratique(String titre) {
        super(titre);

        panelFiltre.setBounds(450, 80, 450, 30);
        panelFiltre.setLayout(new GridLayout(1, 3, 10, 10));
        panelFiltre.setBackground(Color.gray);
        panelFiltre.add(new JLabel("Filtrer :"));
        panelFiltre.add(txtFiltre);
        panelFiltre.add(btFiltrer);
        add(panelFiltre);

        panelForm.setBounds(50, 80, 320, 350);
        panelForm.setLayout(new GridLayout(10, 2, 10, 10));
        panelForm.setBackground(Color.gray);

        panelForm.add(new JLabel("Date :")); panelForm.add(txtDate);
        panelForm.add(new JLabel("Heure début :")); panelForm.add(txtDebut);
        panelForm.add(new JLabel("Heure fin :")); panelForm.add(txtFin);
        panelForm.add(new JLabel("Moniteur :")); panelForm.add(cbMoniteur);
        panelForm.add(new JLabel("Client :")); panelForm.add(cbClient);
        panelForm.add(new JLabel("Véhicule :")); panelForm.add(txtVehicule);
        panelForm.add(new JLabel("Statut :")); panelForm.add(txtStatut);
        panelForm.add(new JLabel("Note :")); panelForm.add(txtNote);
        panelForm.add(btAnnuler); panelForm.add(btValider);
        panelForm.add(btModifier); panelForm.add(btSupprimer);

        add(panelForm);

        btModifier.setEnabled(false);
        btSupprimer.setEnabled(false);
        btTerminer.setEnabled(false);
        btAnnulerCours.setEnabled(false);

        btAnnuler.addActionListener(this);
        btValider.addActionListener(this);
        btModifier.addActionListener(this);
        btSupprimer.addActionListener(this);
        btFiltrer.addActionListener(this);
        txtFiltre.addActionListener(this);
        btTerminer.addActionListener(this);
        btAnnulerCours.addActionListener(this);

        String[] entetes = {"ID","Date","Début","Fin","Moniteur","Client","Véhicule","Statut", "Note"};
        unTableau = new Tableau(obtenirDonnees(""), entetes);
        table = new JTable(unTableau);
        scroll = new JScrollPane(table);
        scroll.setBounds(450, 120, 500, 220);
        add(scroll);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();
                txtDate.setText(unTableau.getValueAt(i,1).toString());
                txtDebut.setText(unTableau.getValueAt(i,2).toString());
                txtFin.setText(unTableau.getValueAt(i,3).toString());
                txtVehicule.setText(unTableau.getValueAt(i,6).toString());
                txtStatut.setText(unTableau.getValueAt(i,7).toString());
                txtNote.setText(unTableau.getValueAt(i,8).toString());

                btModifier.setEnabled(true);
                btSupprimer.setEnabled(true);
                btTerminer.setEnabled(true);
                btAnnulerCours.setEnabled(true);
            }
        });

        // Panneau d'actions sous la table
        panelActions.setBounds(450, 350, 500, 30);
        panelActions.setBackground(Color.gray);
        panelActions.setLayout(new GridLayout(1, 2, 10, 10));
        panelActions.add(btTerminer);
        panelActions.add(btAnnulerCours);
        add(panelActions);

        lbNb.setBounds(450, 385, 400, 20);
        add(lbNb);
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());

        remplirCombo();
    }

    public void remplirCombo() {
        cbMoniteur.removeAllItems();
        for (Moniteur m : Controleur.selectAllMoniteurs("")) {
            cbMoniteur.addItem(m.getIdMoniteur()+"-"+m.getNom());
        }
        cbClient.removeAllItems();
        for (Client c : Controleur.selectAllClients("")) {
            cbClient.addItem(c.getIdClient()+"-"+c.getNom());
        }
    }

    public Object[][] obtenirDonnees(String filtre) {
        ArrayList<CoursPratique> lesCours = Controleur.selectAllCoursPratiques(filtre);
        Object[][] mat = new Object[lesCours.size()][9];
        int i = 0;
        for (CoursPratique c : lesCours) {
            mat[i][0] = c.getIdSeance();
            mat[i][1] = c.getDateSeance();
            mat[i][2] = c.getHeureDebut();
            mat[i][3] = c.getHeureFin();
            mat[i][4] = c.getIdMoniteur();
            mat[i][5] = c.getIdClient();
            mat[i][6] = c.getVehicule();
            mat[i][7] = c.getStatut();
            mat[i][8] = c.getNotes();
            i++;
        }
        return mat;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btAnnuler) vider();
        else if (e.getSource() == btValider) insert();
        else if (e.getSource() == btModifier) update();
        else if (e.getSource() == btSupprimer) delete();
        else if (e.getSource() == btTerminer) changerStatut("termine");
        else if (e.getSource() == btAnnulerCours) changerStatut("annule");
        else if (e.getSource() == btFiltrer || e.getSource() == txtFiltre) {
            unTableau.setDonnees(obtenirDonnees(txtFiltre.getText()));
        }
    }

    public void changerStatut(String statut) {
        int ligne = table.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un cours.");
            return;
        }
        int id = Integer.parseInt(unTableau.getValueAt(ligne, 0).toString());
        Controleur.updateStatutCoursPratique(id, statut);
        unTableau.setDonnees(obtenirDonnees(""));
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
        vider();
    }

    public void vider() {
        txtDate.setText(""); txtDebut.setText(""); txtFin.setText("");
        txtVehicule.setText(""); txtStatut.setText(""); txtNote.setText("");
        btModifier.setEnabled(false); btSupprimer.setEnabled(false);
        btTerminer.setEnabled(false); btAnnulerCours.setEnabled(false);
    }

    public void insert() {
        if (!txtDate.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Date au format AAAA-MM-JJ."); return;
        }
        if (!txtDebut.getText().matches("\\d{2}:\\d{2}(:\\d{2})?")
            || !txtFin.getText().matches("\\d{2}:\\d{2}(:\\d{2})?")) {
            JOptionPane.showMessageDialog(this, "Heures au format HH:MM ou HH:MM:SS."); return;
        }
        if (!txtStatut.getText().matches("planifie|termine|annule")) {
            JOptionPane.showMessageDialog(this, "Statut = planifie, termine ou annule."); return;
        }
        if (cbMoniteur.getSelectedItem() == null || cbClient.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Sélectionne un moniteur et un client."); return;
        }

        int idMoniteur = Integer.parseInt(cbMoniteur.getSelectedItem().toString().split("-")[0]);
        int idClient   = Integer.parseInt(cbClient.getSelectedItem().toString().split("-")[0]);

        CoursPratique c = new CoursPratique(
            txtDate.getText(), txtDebut.getText(), txtFin.getText(),
            idMoniteur, idClient,
            txtStatut.getText(), txtNote.getText(), txtVehicule.getText()
        );
        Controleur.insertCoursPratique(c);
        unTableau.setDonnees(obtenirDonnees(""));
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
        vider();
        JOptionPane.showMessageDialog(this, "Cours ajouté");
    }

    public void update() {
        int ligne = table.getSelectedRow();
        if (ligne == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un cours."); return; }
        int id = Integer.parseInt(unTableau.getValueAt(ligne, 0).toString());

        if (!txtStatut.getText().matches("planifie|termine|annule")) {
            JOptionPane.showMessageDialog(this, "Statut = planifie, termine ou annule."); return;
        }

        int idMoniteur = Integer.parseInt(cbMoniteur.getSelectedItem().toString().split("-")[0]);
        int idClient   = Integer.parseInt(cbClient.getSelectedItem().toString().split("-")[0]);

        CoursPratique c = new CoursPratique(id,
            txtDate.getText(), txtDebut.getText(), txtFin.getText(),
            idMoniteur, idClient,
            txtStatut.getText(), txtNote.getText(), txtVehicule.getText()
        );
        Controleur.updateCoursPratique(c);
        unTableau.setDonnees(obtenirDonnees(""));
        vider();
        JOptionPane.showMessageDialog(this, "Cours modifié");
    }

    public void delete() {
        int ligne = table.getSelectedRow();
        int id = Integer.parseInt(unTableau.getValueAt(ligne, 0).toString());
        if (JOptionPane.showConfirmDialog(this, "Supprimer ?") == 0) {
            Controleur.deleteCoursPratique(id);
            unTableau.setDonnees(obtenirDonnees(""));
            lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
            vider();
        }
    }
}