package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;

import controleur.CoursTheorique;
import controleur.Controleur;
import controleur.Tableau;

public class PanelCoursTheorique extends PanelPrincipal implements ActionListener {

    private JPanel panelForm = new JPanel();

    private JTextField txtTitre = new JTextField();
    private JTextField txtDate = new JTextField();
    private JTextField txtDebut = new JTextField();
    private JTextField txtFin = new JTextField();
    private JTextField txtSalle = new JTextField();
    private JTextField txtPlacesMax = new JTextField();
    private JTextField txtStatut = new JTextField();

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

    public PanelCoursTheorique(String titreFenetre) {
        super(titreFenetre);

        panelFiltre.setBounds(450, 80, 450, 30);
        panelFiltre.setBackground(Color.gray);
        panelFiltre.setLayout(new GridLayout(1,3,10,10));
        panelFiltre.add(new JLabel("Filtrer :"));
        panelFiltre.add(txtFiltre);
        panelFiltre.add(btFiltrer);
        add(panelFiltre);

        panelForm.setBounds(30,80,350,300);
        panelForm.setBackground(Color.gray);
        panelForm.setLayout(new GridLayout(9,2,10,10));

        panelForm.add(new JLabel("Titre :")); panelForm.add(txtTitre);
        panelForm.add(new JLabel("Date :")); panelForm.add(txtDate);
        panelForm.add(new JLabel("Heure début :")); panelForm.add(txtDebut);
        panelForm.add(new JLabel("Heure fin :")); panelForm.add(txtFin);
        panelForm.add(new JLabel("Salle :")); panelForm.add(txtSalle);
        panelForm.add(new JLabel("Places max :")); panelForm.add(txtPlacesMax);
        panelForm.add(new JLabel("Statut :")); panelForm.add(txtStatut);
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

        String[] entetes = {"ID","Titre","Date","Début","Fin","Salle","Places max","Statut"};
        unTableau = new Tableau(obtenirDonnees(""), entetes);
        table = new JTable(unTableau);
        scroll = new JScrollPane(table);
        scroll.setBounds(450,120,500,220);
        add(scroll);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int i = table.getSelectedRow();
                txtTitre.setText(unTableau.getValueAt(i,1).toString());
                txtDate.setText(unTableau.getValueAt(i,2).toString());
                txtDebut.setText(unTableau.getValueAt(i,3).toString());
                txtFin.setText(unTableau.getValueAt(i,4).toString());
                txtSalle.setText(unTableau.getValueAt(i,5).toString());
                txtPlacesMax.setText(unTableau.getValueAt(i,6).toString());
                txtStatut.setText(unTableau.getValueAt(i,7).toString());

                btModifier.setEnabled(true);
                btSupprimer.setEnabled(true);
                btTerminer.setEnabled(true);
                btAnnulerCours.setEnabled(true);
            }
        });

        panelActions.setBounds(450, 350, 500, 30);
        panelActions.setBackground(Color.gray);
        panelActions.setLayout(new GridLayout(1, 2, 10, 10));
        panelActions.add(btTerminer);
        panelActions.add(btAnnulerCours);
        add(panelActions);

        lbNb.setBounds(450,385,400,20);
        add(lbNb);
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
    }

    public Object[][] obtenirDonnees(String filtre){
        ArrayList<CoursTheorique> lesCours = Controleur.selectAllCoursTheoriques(filtre);
        Object[][] mat = new Object[lesCours.size()][8];
        int i=0;
        for(CoursTheorique c : lesCours){
            mat[i][0] = c.getIdCours();
            mat[i][1] = c.getTitre();
            mat[i][2] = c.getDateCours();
            mat[i][3] = c.getHeureDebut();
            mat[i][4] = c.getHeureFin();
            mat[i][5] = c.getSalle();
            mat[i][6] = c.getPlacesMax();
            mat[i][7] = c.getStatut();
            i++;
        }
        return mat;
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==btAnnuler) vider();
        else if(e.getSource()==btValider) insert();
        else if(e.getSource()==btModifier) update();
        else if(e.getSource()==btSupprimer) delete();
        else if(e.getSource()==btTerminer) changerStatut("termine");
        else if(e.getSource()==btAnnulerCours) changerStatut("annule");
        else if(e.getSource()==btFiltrer || e.getSource()==txtFiltre){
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
        Controleur.updateStatutCoursTheorique(id, statut);
        unTableau.setDonnees(obtenirDonnees(""));
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
        vider();
    }

    public void vider(){
        txtTitre.setText(""); txtDate.setText(""); txtDebut.setText("");
        txtFin.setText(""); txtSalle.setText(""); txtPlacesMax.setText("");
        txtStatut.setText("");
        btModifier.setEnabled(false); btSupprimer.setEnabled(false);
        btTerminer.setEnabled(false); btAnnulerCours.setEnabled(false);
    }

    public void insert(){
        if (txtTitre.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Titre vide."); return; }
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
        int places;
        try { places = Integer.parseInt(txtPlacesMax.getText()); }
        catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Places max doit être un nombre."); return;
        }

        CoursTheorique c = new CoursTheorique(
            txtTitre.getText(), txtDate.getText(), txtDebut.getText(), txtFin.getText(),
            txtSalle.getText(), places, txtStatut.getText()
        );
        Controleur.insertCoursTheorique(c);
        unTableau.setDonnees(obtenirDonnees(""));
        lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
        vider();
        JOptionPane.showMessageDialog(this, "Cours ajouté");
    }

    public void update(){
        int i = table.getSelectedRow();
        if (i == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un cours."); return; }
        int id = Integer.parseInt(unTableau.getValueAt(i, 0).toString());

        if (!txtStatut.getText().matches("planifie|termine|annule")) {
            JOptionPane.showMessageDialog(this, "Statut = planifie, termine ou annule."); return;
        }
        int places;
        try { places = Integer.parseInt(txtPlacesMax.getText()); }
        catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Places max doit être un nombre."); return;
        }

        CoursTheorique c = new CoursTheorique(id,
            txtTitre.getText(), txtDate.getText(), txtDebut.getText(), txtFin.getText(),
            txtSalle.getText(), places, txtStatut.getText()
        );
        Controleur.updateCoursTheorique(c);
        unTableau.setDonnees(obtenirDonnees(""));
        vider();
        JOptionPane.showMessageDialog(this, "Cours modifié");
    }

    public void delete(){
        int i=table.getSelectedRow();
        int id=Integer.parseInt(unTableau.getValueAt(i,0).toString());
        if(JOptionPane.showConfirmDialog(this,"Supprimer ce cours ?")==0){
            Controleur.deleteCoursTheorique(id);
            unTableau.setDonnees(obtenirDonnees(""));
            lbNb.setText("Nombre de cours : " + unTableau.getRowCount());
            vider();
        }
    }
}