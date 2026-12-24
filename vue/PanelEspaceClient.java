package vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import controleur.AutoEcole;
import controleur.CoursPratique;
import controleur.CoursTheorique;
import controleur.Controleur;
import controleur.Examen;
import controleur.InscriptionTheorique;
import controleur.Moniteur;
import controleur.Tableau;
import controleur.User;

public class PanelEspaceClient extends PanelPrincipal implements ActionListener {

    private User unUser;
    private JTabbedPane tabs = new JTabbedPane();

    // Profil
    private JTextField txtNom = new JTextField();
    private JTextField txtPrenom = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtTelephone = new JTextField();
    private JPasswordField txtMdp = new JPasswordField();
    private JButton btEnregistrerProfil = new JButton("Enregistrer");

    // Cours pratiques
    private JTable tableCoursPratiques;
    private Tableau modeleCoursPratiques;

    // Cours théoriques
    private JTable tableCoursTheoriques;
    private Tableau modeleCoursTheoriques;
    private JButton btInscrire = new JButton("S'inscrire au cours sélectionné");
    private ArrayList<CoursTheorique> listeCoursTheoriques = new ArrayList<>();
    private ArrayList<InscriptionTheorique> listeInscriptions = new ArrayList<>();

    // Examens
    private JTable tableExamens;
    private Tableau modeleExamens;

    // Mon moniteur
    private JLabel lbMoniteurInfos = new JLabel();

    public PanelEspaceClient(String titre) {
        super(titre);

        tabs.setBounds(10, 40, 940, 350);
        this.add(tabs);

        // Onglet Profil
        JPanel panelProfil = new JPanel(new GridLayout(6, 2, 10, 10));
        panelProfil.setBackground(Color.LIGHT_GRAY);
        panelProfil.add(new JLabel("Nom :")); panelProfil.add(txtNom);
        panelProfil.add(new JLabel("Prénom :")); panelProfil.add(txtPrenom);
        panelProfil.add(new JLabel("Email :")); panelProfil.add(txtEmail);
        panelProfil.add(new JLabel("Téléphone :")); panelProfil.add(txtTelephone);
        panelProfil.add(new JLabel("Mot de passe :")); panelProfil.add(txtMdp);
        panelProfil.add(new JLabel("")); panelProfil.add(btEnregistrerProfil);
        tabs.addTab("Mon profil", panelProfil);
        btEnregistrerProfil.addActionListener(this);

        // Onglet Cours pratiques
        String[] entetesCP = {"ID", "Date", "Début", "Fin", "Moniteur", "Statut", "Notes"};
        modeleCoursPratiques = new Tableau(new Object[0][7], entetesCP);
        tableCoursPratiques = new JTable(modeleCoursPratiques);
        tabs.addTab("Mes cours pratiques", new JScrollPane(tableCoursPratiques));

        // Onglet Cours théoriques
        JPanel panelCT = new JPanel(new BorderLayout());
        String[] entetesCT = {"ID", "Titre", "Date", "Début", "Fin", "Salle", "Places", "Inscrit"};
        modeleCoursTheoriques = new Tableau(new Object[0][8], entetesCT);
        tableCoursTheoriques = new JTable(modeleCoursTheoriques);
        panelCT.add(new JScrollPane(tableCoursTheoriques), BorderLayout.CENTER);
        panelCT.add(btInscrire, BorderLayout.SOUTH);
        tabs.addTab("Cours théoriques", panelCT);
        btInscrire.addActionListener(this);

        // Onglet Examens
        String[] entetesEx = {"ID", "Type", "Date", "Heure", "Lieu", "Résultat", "Notes"};
        modeleExamens = new Tableau(new Object[0][7], entetesEx);
        tableExamens = new JTable(modeleExamens);
        tabs.addTab("Mes examens", new JScrollPane(tableExamens));

        // Onglet Mon moniteur
        JPanel panelMoniteur = new JPanel();
        panelMoniteur.setBackground(Color.LIGHT_GRAY);
        panelMoniteur.add(lbMoniteurInfos);
        tabs.addTab("Mon moniteur", panelMoniteur);
    }

    public void actualiser(User user) {
        this.unUser = user;

        // Profil
        txtNom.setText(user.getNom());
        txtPrenom.setText(user.getPrenom());
        txtEmail.setText(user.getEmail());
        txtTelephone.setText(user.getTelephone() == null ? "" : user.getTelephone());
        txtMdp.setText(user.getMdp());

        int idClient = user.getIdClient();

        // Cours pratiques
        ArrayList<CoursPratique> lesCP = Controleur.selectCoursPratiquesByClient(idClient);
        ArrayList<Moniteur> lesMoniteurs = Controleur.selectAllMoniteurs("");
        Object[][] matCP = new Object[lesCP.size()][7];
        for (int i = 0; i < lesCP.size(); i++) {
            CoursPratique c = lesCP.get(i);
            String nomMoniteur = "";
            for (Moniteur m : lesMoniteurs) {
                if (m.getIdMoniteur() == c.getIdMoniteur()) {
                    nomMoniteur = m.getPrenom() + " " + m.getNom();
                    break;
                }
            }
            matCP[i][0] = c.getIdSeance();
            matCP[i][1] = c.getDateSeance();
            matCP[i][2] = c.getHeureDebut();
            matCP[i][3] = c.getHeureFin();
            matCP[i][4] = nomMoniteur;
            matCP[i][5] = c.getStatut();
            matCP[i][6] = c.getNotes();
        }
        modeleCoursPratiques.setDonnees(matCP);

        // Cours théoriques
        listeCoursTheoriques = Controleur.selectCoursTheoriquesDisponibles();
        listeInscriptions = Controleur.selectInscriptionsByClient(idClient);
        Object[][] matCT = new Object[listeCoursTheoriques.size()][8];
        for (int i = 0; i < listeCoursTheoriques.size(); i++) {
            CoursTheorique c = listeCoursTheoriques.get(i);
            boolean inscrit = false;
            for (InscriptionTheorique ins : listeInscriptions) {
                if (ins.getIdCours() == c.getIdCours()) { inscrit = true; break; }
            }
            matCT[i][0] = c.getIdCours();
            matCT[i][1] = c.getTitre();
            matCT[i][2] = c.getDateCours();
            matCT[i][3] = c.getHeureDebut();
            matCT[i][4] = c.getHeureFin();
            matCT[i][5] = c.getSalle();
            matCT[i][6] = c.getPlacesMax();
            matCT[i][7] = inscrit ? "Oui" : "Non";
        }
        modeleCoursTheoriques.setDonnees(matCT);

        // Examens
        ArrayList<Examen> lesEx = Controleur.selectExamensByClient(idClient);
        Object[][] matEx = new Object[lesEx.size()][7];
        for (int i = 0; i < lesEx.size(); i++) {
            Examen e = lesEx.get(i);
            matEx[i][0] = e.getIdExamen();
            matEx[i][1] = e.getType();
            matEx[i][2] = e.getDateExamen();
            matEx[i][3] = e.getHeure();
            matEx[i][4] = e.getLieu();
            matEx[i][5] = e.getResultat();
            matEx[i][6] = e.getNotes();
        }
        modeleExamens.setDonnees(matEx);

        // Mon moniteur
        CoursPratique prochain = Controleur.selectProchainCoursPratique(idClient);
        if (prochain != null) {
            Moniteur m = Controleur.selectMoniteurById(prochain.getIdMoniteur());
            if (m != null) {
                lbMoniteurInfos.setText("<html><b>Mon moniteur</b><br/>"
                    + m.getPrenom() + " " + m.getNom() + "<br/>"
                    + "Email : " + m.getEmail() + "<br/>"
                    + "Téléphone : " + m.getTelephone() + "<br/>"
                    + "Agrément : " + m.getNumeroAgrement() + "</html>");
            } else {
                lbMoniteurInfos.setText("Aucun moniteur trouvé.");
            }
        } else {
            lbMoniteurInfos.setText("Aucun cours pratique programmé, donc pas de moniteur à afficher.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btEnregistrerProfil) {
            unUser.setNom(txtNom.getText());
            unUser.setPrenom(txtPrenom.getText());
            unUser.setEmail(txtEmail.getText());
            unUser.setTelephone(txtTelephone.getText());
            unUser.setMdp(new String(txtMdp.getPassword()));
            Controleur.updateUser(unUser);
            AutoEcole.setUserConnecte(unUser);
            JOptionPane.showMessageDialog(this, "Profil mis à jour.");
        } else if (e.getSource() == btInscrire) {
            int ligne = tableCoursTheoriques.getSelectedRow();
            if (ligne == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un cours.");
                return;
            }
            int idCours = (int) modeleCoursTheoriques.getValueAt(ligne, 0);
            for (InscriptionTheorique ins : listeInscriptions) {
                if (ins.getIdCours() == idCours) {
                    JOptionPane.showMessageDialog(this, "Vous êtes déjà inscrit à ce cours.");
                    return;
                }
            }
            InscriptionTheorique nouvelle = new InscriptionTheorique(idCours, unUser.getIdClient(), false);
            Controleur.insertInscriptionTheorique(nouvelle);
            JOptionPane.showMessageDialog(this, "Inscription réussie.");
            actualiser(unUser);
        }
    }
}