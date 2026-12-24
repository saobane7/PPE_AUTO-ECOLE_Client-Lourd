package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import controleur.Moniteur;
import controleur.Controleur;
import controleur.Tableau;

public class PanelMoniteurs extends PanelPrincipal implements ActionListener
{
    private JPanel panelForm = new JPanel (); 

    private JTextField txtNom = new JTextField(); 
    private JTextField txtPrenom = new JTextField(); 
    private JTextField txtEmail = new JTextField();
    private JTextField txtTelephone = new JTextField();
    private JTextField txtDateEmbauche = new JTextField();
    private JTextField txtAgrement = new JTextField();

    private JButton btAnnuler = new JButton("Annuler"); 
    private JButton btValider= new JButton("Valider");
    private JButton btModifier = new JButton("Modifier");
    private JButton btSupprimer = new JButton("Supprimer");

    private JTable tableMoniteurs ; 
    private JScrollPane scrollMoniteurs;
    private Tableau unTableau ; 

    private JPanel panelFiltre = new JPanel(); 
    private JTextField txtFiltre = new JTextField(); 
    private JButton btFiltrer = new JButton("Filtrer"); 

    private JLabel lbNbMoniteurs = new JLabel(); 

    public PanelMoniteurs(String titre) {
        super(titre);

        /* PANEL FILTRE */
        this.panelFiltre.setBounds(450, 80, 450, 30);
        this.panelFiltre.setBackground(Color.gray);
        this.panelFiltre.setLayout(new GridLayout(1, 3, 10,10));
        this.panelFiltre.add(new JLabel("Filtrer par :")); 
        this.panelFiltre.add(this.txtFiltre);
        this.panelFiltre.add(this.btFiltrer); 
        this.add(this.panelFiltre);

        /* PANEL FORMULAIRE */
        this.panelForm.setBounds(40, 80, 340, 320);
        this.panelForm.setBackground(Color.gray);
        this.panelForm.setLayout(new GridLayout(8, 2, 10,10));

        this.panelForm.add(new JLabel("Nom :")); 
        this.panelForm.add(this.txtNom); 

        this.panelForm.add(new JLabel("Prénom :")); 
        this.panelForm.add(this.txtPrenom);

        this.panelForm.add(new JLabel("Email :")); 
        this.panelForm.add(this.txtEmail);

        this.panelForm.add(new JLabel("Téléphone :")); 
        this.panelForm.add(this.txtTelephone);

        this.panelForm.add(new JLabel("Date embauche :")); 
        this.panelForm.add(this.txtDateEmbauche);

        this.panelForm.add(new JLabel("N° agrément :")); 
        this.panelForm.add(this.txtAgrement);

        this.panelForm.add(this.btAnnuler); 
        this.panelForm.add(this.btValider);

        this.panelForm.add(this.btModifier); 
        this.panelForm.add(this.btSupprimer);

        this.add(this.panelForm);

        this.btModifier.setEnabled(false);
        this.btSupprimer.setEnabled(false);

        /* ECOUTEURS */
        this.btAnnuler.addActionListener(this);
        this.btValider.addActionListener(this);
        this.btModifier.addActionListener(this);
        this.btSupprimer.addActionListener(this);
        this.btFiltrer.addActionListener(this);
        this.txtFiltre.addActionListener(this);

        /* TABLEAU */
        String [] entetes = {
            "ID", "Nom", "Prénom", "Email", 
            "Téléphone", "Date embauche", "Agrément"
        }; 

        this.unTableau = new Tableau(this.obtenirDonnees(""), entetes);
        this.tableMoniteurs = new JTable(this.unTableau);

        this.scrollMoniteurs = new JScrollPane(this.tableMoniteurs); 
        this.scrollMoniteurs.setBackground(Color.gray);
        this.scrollMoniteurs.setBounds(420, 120, 520, 230);
        this.add(this.scrollMoniteurs);

        /* CLIC SOURIS */
        this.tableMoniteurs.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int numLigne = tableMoniteurs.getSelectedRow(); 

                txtNom.setText(unTableau.getValueAt(numLigne, 1).toString());
                txtPrenom.setText(unTableau.getValueAt(numLigne, 2).toString());
                txtEmail.setText(unTableau.getValueAt(numLigne, 3).toString());
                txtTelephone.setText(unTableau.getValueAt(numLigne, 4).toString());
                txtDateEmbauche.setText(unTableau.getValueAt(numLigne, 5).toString());
                txtAgrement.setText(unTableau.getValueAt(numLigne, 6).toString());

                btSupprimer.setEnabled(true);
                btModifier.setEnabled(true);
            }
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
        });

        /* LABEL */
        this.lbNbMoniteurs.setBounds(500, 360, 400, 20);
        this.lbNbMoniteurs.setText(
            "Le nombre de moniteurs est de : " + this.unTableau.getRowCount()
        );
        this.add(this.lbNbMoniteurs);
    }

    public Object[][] obtenirDonnees (String filtre){
        ArrayList<Moniteur> lesMoniteurs = Controleur.selectAllMoniteurs(filtre); 
        Object [][] matrice = new Object[lesMoniteurs.size()][7]; 
        int i = 0; 

        for (Moniteur m : lesMoniteurs) {
            matrice[i][0] = m.getIdMoniteur(); 
            matrice[i][1] = m.getNom(); 
            matrice[i][2] = m.getPrenom(); 
            matrice[i][3] = m.getEmail();
            matrice[i][4] = m.getTelephone();
            matrice[i][5] = m.getDateEmbauche();
            matrice[i][6] = m.getNumeroAgrement();
            i++;
        }
        return matrice ;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btAnnuler) {
            this.viderChamps(); 
        }
        else if (e.getSource() == this.btValider) {
            this.insertMoniteur(); 
        }
        else if (e.getSource() == this.btModifier) {
            this.updateMoniteur(); 
        }
        else if (e.getSource() == this.btSupprimer) {
            this.deleteMoniteur(); 
        }
        else if (e.getSource() == this.btFiltrer || e.getSource() == this.txtFiltre) {
            String filtre = this.txtFiltre.getText();
            this.unTableau.setDonnees(this.obtenirDonnees(filtre));
        }
    }

    public void viderChamps () {
        txtNom.setText("");
        txtPrenom.setText("");
        txtEmail.setText("");
        txtTelephone.setText("");
        txtDateEmbauche.setText("");
        txtAgrement.setText("");

        btSupprimer.setEnabled(false);
        btModifier.setEnabled(false);
    }

    public void insertMoniteur() {
        if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty()
            || txtEmail.getText().isEmpty() || txtTelephone.getText().isEmpty()
            || txtDateEmbauche.getText().isEmpty() || txtAgrement.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
            return;
        }
        if (!txtDateEmbauche.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Date d'embauche au format AAAA-MM-JJ.");
            return;
        }

        Moniteur m = new Moniteur(txtNom.getText(), txtPrenom.getText(), txtEmail.getText(),
                                  "pass", txtTelephone.getText(), txtDateEmbauche.getText(),
                                  txtAgrement.getText());
        Controleur.insertMoniteur(m);

        this.unTableau.setDonnees(this.obtenirDonnees(""));
        this.lbNbMoniteurs.setText("Le nombre de moniteurs est de : " + this.unTableau.getRowCount());
        this.viderChamps();
        JOptionPane.showMessageDialog(this, "Moniteur ajouté");
    }

    public void updateMoniteur() {
        int numLigne = tableMoniteurs.getSelectedRow();
        if (numLigne == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un moniteur."); return; }
        int id = Integer.parseInt(unTableau.getValueAt(numLigne, 0).toString());

        String mdpActuel = "pass";
        for (Moniteur m : Controleur.selectAllMoniteurs("")) {
            if (m.getIdMoniteur() == id) { mdpActuel = m.getMotDePasse(); break; }
        }

        Moniteur m = new Moniteur(id, txtNom.getText(), txtPrenom.getText(), txtEmail.getText(),
                                  mdpActuel, txtTelephone.getText(), txtDateEmbauche.getText(),
                                  txtAgrement.getText());
        Controleur.updateMoniteur(m);

        this.unTableau.setDonnees(this.obtenirDonnees(""));
        this.viderChamps();
        JOptionPane.showMessageDialog(this, "Moniteur modifié");
    }

    public void deleteMoniteur () {
        int numLigne = tableMoniteurs.getSelectedRow(); 
        int id = Integer.parseInt(unTableau.getValueAt(numLigne, 0).toString()); 

        int retour = JOptionPane.showConfirmDialog(
            this,
            "Voulez-vous supprimer ce moniteur ?",
            "Suppression",
            JOptionPane.YES_NO_OPTION
        );

        if (retour == 0) {
            Controleur.deleteMoniteur(id);
            this.unTableau.setDonnees(this.obtenirDonnees(""));
            this.lbNbMoniteurs.setText(
                "Le nombre de moniteurs est de : " + this.unTableau.getRowCount()
            );
            this.viderChamps();
        }
    }
}
