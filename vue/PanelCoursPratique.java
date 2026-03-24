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
	private JTextField txtNote= new JTextField();

	private JComboBox<String> cbMoniteur = new JComboBox<>();
	private JComboBox<String> cbClient = new JComboBox<>();

	private JButton btAnnuler = new JButton("Annuler");
	private JButton btValider = new JButton("Valider");
	private JButton btModifier = new JButton("Modifier");
	private JButton btSupprimer = new JButton("Supprimer");

	private JTable table;
	private JScrollPane scroll;
	private Tableau unTableau;

	private JPanel panelFiltre = new JPanel();
	private JTextField txtFiltre = new JTextField();
	private JButton btFiltrer = new JButton("Filtrer");

	private JLabel lbNb = new JLabel();

	public PanelCoursPratique(String titre) {
		super(titre);

		/* FILTRE */
		panelFiltre.setBounds(450, 80, 450, 30);
		panelFiltre.setLayout(new GridLayout(1,3,10,10));
		panelFiltre.setBackground(Color.gray);
		panelFiltre.add(new JLabel("Filtrer :"));
		panelFiltre.add(txtFiltre);
		panelFiltre.add(btFiltrer);
		add(panelFiltre);

		/* FORMULAIRE */
		panelForm.setBounds(50,80,320,350);
		panelForm.setLayout(new GridLayout(10,2,10,10));
		panelForm.setBackground(Color.gray);

		panelForm.add(new JLabel("Date :"));
		panelForm.add(txtDate);

		panelForm.add(new JLabel("Heure début :"));
		panelForm.add(txtDebut);

		panelForm.add(new JLabel("Heure fin :"));
		panelForm.add(txtFin);

		panelForm.add(new JLabel("Moniteur :"));
		panelForm.add(cbMoniteur);

		panelForm.add(new JLabel("Client :"));
		panelForm.add(cbClient);

		panelForm.add(new JLabel("Véhicule :"));
		panelForm.add(txtVehicule);

		panelForm.add(new JLabel("Statut :"));
		panelForm.add(txtStatut);

		panelForm.add(new JLabel("Note :"));
		panelForm.add(txtNote);

		panelForm.add(btAnnuler);
		panelForm.add(btValider);

		panelForm.add(btModifier);
		panelForm.add(btSupprimer);

		add(panelForm);

		btModifier.setEnabled(false);
		btSupprimer.setEnabled(false);

		btAnnuler.addActionListener(this);
		btValider.addActionListener(this);
		btModifier.addActionListener(this);
		btSupprimer.addActionListener(this);
		btFiltrer.addActionListener(this);
		txtFiltre.addActionListener(this);

		/* TABLE */
		String[] entetes = {"ID","Date","Début","Fin","Moniteur","Client","Véhicule","Statut", "Note"};

		unTableau = new Tableau(obtenirDonnees(""), entetes);
		table = new JTable(unTableau);

		scroll = new JScrollPane(table);
		scroll.setBounds(450,120,500,250);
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
			}
		});

		lbNb.setBounds(500,380,300,20);
		add(lbNb);

		remplirCombo();
	}

	/* ================= COMBO ================= */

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

	/* ================= DONNEES ================= */

	public Object[][] obtenirDonnees(String filtre){
		ArrayList<CoursPratique> lesCours = Controleur.selectAllCoursPratiques(filtre);

		Object[][] mat = new Object[lesCours.size()][9];
		int i=0;

		for(CoursPratique c : lesCours){
			mat[i][0]=c.getIdSeance();
			mat[i][1]=c.getDateSeance();
			mat[i][2]=c.getHeureDebut();
			mat[i][3]=c.getHeureFin();
			mat[i][4]=c.getIdMoniteur();
			mat[i][5]=c.getIdClient();
			mat[i][6]=c.getVehicule();
			mat[i][7]=c.getStatut();
			mat[i][8]=c.getNotes();
			i++;
		}
		return mat;
	}

	/* ================= ACTIONS ================= */

	public void actionPerformed(ActionEvent e) {

		if(e.getSource()==btAnnuler) vider();

		else if(e.getSource()==btValider) insert();

		else if(e.getSource()==btModifier) update();

		else if(e.getSource()==btSupprimer) delete();

		else if(e.getSource()==btFiltrer || e.getSource()==txtFiltre){
			unTableau.setDonnees(obtenirDonnees(txtFiltre.getText()));
		}
	}

	public void vider(){
		txtDate.setText("");
		txtDebut.setText("");
		txtFin.setText("");
		txtVehicule.setText("");
		txtStatut.setText("");
		txtNote.setText("");
		btModifier.setEnabled(false);
		btSupprimer.setEnabled(false);
	}

	public void insert(){

		int idMoniteur=Integer.parseInt(cbMoniteur.getSelectedItem().toString().split("-")[0]);
		int idClient=Integer.parseInt(cbClient.getSelectedItem().toString().split("-")[0]);

		CoursPratique c = new CoursPratique(
				txtDate.getText(),
				txtDebut.getText(),
				txtFin.getText(),
				idMoniteur,
				idClient,
				txtVehicule.getText(),
				txtStatut.getText(), 
				txtNote.getText()
		);

		Controleur.insertCoursPratique(c);
		unTableau.setDonnees(obtenirDonnees(""));
		vider();
	}

	public void update(){

		int ligne=table.getSelectedRow();
		int id=Integer.parseInt(unTableau.getValueAt(ligne,0).toString());

		int idMoniteur=Integer.parseInt(cbMoniteur.getSelectedItem().toString().split("-")[0]);
		int idClient=Integer.parseInt(cbClient.getSelectedItem().toString().split("-")[0]);

		CoursPratique c = new CoursPratique(id,
				txtDate.getText(),
				txtDebut.getText(),
				txtFin.getText(),
				idMoniteur,
				idClient,
				txtVehicule.getText(),
				txtStatut.getText(), 
				txtNote.getText()
		);

		Controleur.updateCoursPratique(c);
		unTableau.setDonnees(obtenirDonnees(""));
		vider();
	}

	public void delete(){

		int ligne=table.getSelectedRow();
		int id=Integer.parseInt(unTableau.getValueAt(ligne,0).toString());

		if(JOptionPane.showConfirmDialog(this,"Supprimer ?")==0){
			Controleur.deleteCoursPratique(id);
			unTableau.setDonnees(obtenirDonnees(""));
			vider();
		}
	}
}
