package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;

import controleur.Client;
import controleur.Controleur;
import controleur.Tableau;

public class PanelClients extends PanelPrincipal implements ActionListener {

    private JPanel panelForm = new JPanel();

    private JTextField txtNom = new JTextField();
    private JTextField txtPrenom = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtTelephone = new JTextField();
    private JTextField txtNaissance = new JTextField();
    private JTextField txtType = new JTextField();

    private JButton btAnnuler = new JButton("Annuler");
    private JButton btValider = new JButton("Valider");
    private JButton btModifier = new JButton("Modifier");
    private JButton btSupprimer = new JButton("Supprimer");

    private JTable tableClients;
    private JScrollPane scrollClients;
    private Tableau unTableau;

    private JPanel panelFiltre = new JPanel();
    private JTextField txtFiltre = new JTextField();
    private JButton btFiltrer = new JButton("Filtrer");

    private JLabel lbNbClients = new JLabel();

    public PanelClients(String titre) {
        super(titre);

        // FILTRE
        this.panelFiltre.setBounds(450, 80, 450, 30);
        this.panelFiltre.setBackground(Color.gray);
        this.panelFiltre.setLayout(new GridLayout(1,3,10,10));
        this.panelFiltre.add(new JLabel("Filtrer :"));
        this.panelFiltre.add(this.txtFiltre);
        this.panelFiltre.add(this.btFiltrer);
        this.add(this.panelFiltre);

        // FORMULAIRE
        this.panelForm.setBounds(30,80,350,300);
        this.panelForm.setBackground(Color.gray);
        this.panelForm.setLayout(new GridLayout(8,2,10,10));

        panelForm.add(new JLabel("Nom :")); panelForm.add(txtNom);
        panelForm.add(new JLabel("Prénom :")); panelForm.add(txtPrenom);
        panelForm.add(new JLabel("Email :")); panelForm.add(txtEmail);
        panelForm.add(new JLabel("Téléphone :")); panelForm.add(txtTelephone);
        panelForm.add(new JLabel("Naissance :")); panelForm.add(txtNaissance);
        panelForm.add(new JLabel("Type :")); panelForm.add(txtType);

        panelForm.add(btAnnuler); panelForm.add(btValider);
        panelForm.add(btModifier); panelForm.add(btSupprimer);

        this.add(panelForm);

        btModifier.setEnabled(false);
        btSupprimer.setEnabled(false);

        btAnnuler.addActionListener(this);
        btValider.addActionListener(this);
        btModifier.addActionListener(this);
        btSupprimer.addActionListener(this);
        btFiltrer.addActionListener(this);
        txtFiltre.addActionListener(this);

        String[] entetes={"ID","Nom","Prénom","Email","Téléphone","Naissance","Type"};

        this.unTableau=new Tableau(this.obtenirDonnees(""),entetes);
        this.tableClients=new JTable(unTableau);
        this.scrollClients=new JScrollPane(tableClients);
        this.scrollClients.setBounds(420,120,500,250);
        this.add(scrollClients);

        tableClients.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int i=tableClients.getSelectedRow();

                txtNom.setText(unTableau.getValueAt(i,1).toString());
                txtPrenom.setText(unTableau.getValueAt(i,2).toString());
                txtEmail.setText(unTableau.getValueAt(i,3).toString());
                txtTelephone.setText(unTableau.getValueAt(i,4).toString());
                txtNaissance.setText(unTableau.getValueAt(i,5).toString());
                txtType.setText(unTableau.getValueAt(i,6).toString());

                btModifier.setEnabled(true);
                btSupprimer.setEnabled(true);
            }
        });

        lbNbClients.setBounds(450,380,400,20);
        lbNbClients.setText("Nombre de clients : "+unTableau.getRowCount());
        this.add(lbNbClients);
    }

    public Object[][] obtenirDonnees(String filtre){
        ArrayList<Client> lesClients=Controleur.selectAllClients(filtre);
        Object[][] mat=new Object[lesClients.size()][7];

        int i=0;
        for(Client c:lesClients){
            mat[i][0]=c.getIdClient();
            mat[i][1]=c.getNom();
            mat[i][2]=c.getPrenom();
            mat[i][3]=c.getEmail();
            mat[i][4]=c.getTelephone();
            mat[i][5]=c.getDateNaissance();
            mat[i][6]=c.getType();
            i++;
        }
        return mat;
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==btAnnuler) vider();
        else if(e.getSource()==btValider) insertClient();
        else if(e.getSource()==btModifier) updateClient();
        else if(e.getSource()==btSupprimer) deleteClient();
        else{
            unTableau.setDonnees(obtenirDonnees(txtFiltre.getText()));
        }
    }

    public void vider(){
        txtNom.setText(""); txtPrenom.setText(""); txtEmail.setText("");
        txtTelephone.setText(""); txtNaissance.setText(""); txtType.setText("");
        btModifier.setEnabled(false); btSupprimer.setEnabled(false);
    }

    public void insertClient(){
        // Validation
        if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty()
            || txtEmail.getText().isEmpty() || txtTelephone.getText().isEmpty()
            || txtNaissance.getText().isEmpty() || txtType.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
            return;
        }
        if (!txtNaissance.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Date de naissance au format AAAA-MM-JJ.");
            return;
        }
        if (!txtType.getText().matches("etudiant|particulier|professionnel")) {
            JOptionPane.showMessageDialog(this, "Type = etudiant, particulier ou professionnel.");
            return;
        }

        Client c = new Client(txtNom.getText(), txtPrenom.getText(), txtEmail.getText(),
                              "pass", txtTelephone.getText(), txtNaissance.getText(), txtType.getText());
        Controleur.insertClient(c);

        unTableau.setDonnees(obtenirDonnees(""));
        lbNbClients.setText("Nombre de clients : " + unTableau.getRowCount());
        vider();
        JOptionPane.showMessageDialog(this, "Client ajouté");
    }

    public void updateClient(){
        int i = tableClients.getSelectedRow();
        if (i == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un client."); return; }
        int id = Integer.parseInt(unTableau.getValueAt(i, 0).toString());

        // Conserver le mot de passe actuel
        String mdpActuel = "pass";
        for (Client c : Controleur.selectAllClients("")) {
            if (c.getIdClient() == id) { mdpActuel = c.getMotDePasse(); break; }
        }

        Client c = new Client(id, txtNom.getText(), txtPrenom.getText(), txtEmail.getText(),
                              mdpActuel, txtTelephone.getText(), txtNaissance.getText(), txtType.getText());
        Controleur.updateClient(c);

        unTableau.setDonnees(obtenirDonnees(""));
        vider();
        JOptionPane.showMessageDialog(this, "Client modifié");
    }

    public void deleteClient(){
        int i=tableClients.getSelectedRow();
        int id=Integer.parseInt(unTableau.getValueAt(i,0).toString());

        if(JOptionPane.showConfirmDialog(this,"Supprimer ce client ?")==0){
            Controleur.deleteClient(id);
            unTableau.setDonnees(obtenirDonnees(""));
            lbNbClients.setText("Nombre de clients : "+unTableau.getRowCount());
            vider();
        }
    }
}
