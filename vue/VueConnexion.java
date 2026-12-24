package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import controleur.AutoEcole;
import controleur.Controleur;
import controleur.CoursPratique;
import controleur.User;

public class VueConnexion extends JFrame implements ActionListener {

    private JPanel panelForm = new JPanel();
    private JTextField txtEmail = new JTextField("a@gmail.com");
    private JPasswordField txtMdp = new JPasswordField("123");
    private JButton btAnnuler = new JButton("Annuler");
    private JButton btValider = new JButton("Valider");

    public VueConnexion() {
        this.setTitle("CL Scolarite Iris");
        this.setBounds(200, 10, 300, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.getContentPane().setBackground(Color.white);
        this.setLayout(null);

        ImageIcon uneImage = new ImageIcon("src/images/logo.png");
        JLabel lbLogo = new JLabel(uneImage);
        lbLogo.setBounds(30, 30, 240, 200);
        this.add(lbLogo);

        this.panelForm.setBounds(30, 280, 240, 140);
        this.panelForm.setBackground(Color.white);
        this.panelForm.setLayout(new GridLayout(3, 2));

        this.panelForm.add(new JLabel("Email : "));
        this.panelForm.add(this.txtEmail);
        this.panelForm.add(new JLabel("MDP : "));
        this.panelForm.add(this.txtMdp);
        this.panelForm.add(this.btAnnuler);
        this.panelForm.add(this.btValider);

        this.add(this.panelForm);

        this.btAnnuler.addActionListener(this);
        this.btValider.addActionListener(this);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btAnnuler) {
            this.viderChamps();
        } else if (e.getSource() == this.btValider) {
            this.traitement();
        }
    }

    public void viderChamps() {
        this.txtEmail.setText("");
        this.txtMdp.setText("");
    }

    public void traitement() {
        String email = this.txtEmail.getText();
        String mdp = new String(this.txtMdp.getPassword());

        if (email.equals("") || mdp.equals("")) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs");
        } else {
            User unUser = Controleur.selectWhereUser(email, mdp);

            if (unUser == null) {
                JOptionPane.showMessageDialog(this, "Veuillez vérifier vos identifiants.");
            } else {
                JOptionPane.showMessageDialog(this, "Bienvenue " + unUser.getNom() + " " + unUser.getPrenom());

                // 1) ENREGISTRER L'UTILISATEUR EN PREMIER (important !)
                AutoEcole.setUserConnecte(unUser);

                // 2) Préparer la notification pour les clients
                String message = "";
                if ("client".equals(unUser.getDroits())) {
                    int idClient = unUser.getIdClient();
                    CoursPratique coursDuJour = Controleur.selectCoursPratiqueDuJour(idClient);
                    CoursPratique prochainCours = Controleur.selectProchainCoursPratique(idClient);

                    if (coursDuJour != null) {
                        message += "⚠️ Vous avez un cours aujourd'hui à " + coursDuJour.getHeureDebut() + " !\n\n";
                    }
                    if (prochainCours != null) {
                        message += "📅 Votre prochain cours aura lieu le " + prochainCours.getDateSeance()
                                + " à " + prochainCours.getHeureDebut() + ".";
                    } else if (coursDuJour == null) {
                        message = "Aucun cours programmé pour le moment.";
                    }
                }

                // 3) Afficher la notification (bloque jusqu'au clic sur OK)
                if (!message.isEmpty()) {
                    JOptionPane.showMessageDialog(this, message, "Information cours", JOptionPane.INFORMATION_MESSAGE);
                }

                // 4) ENSUITE on ouvre la vue générale (qui affichera le dashboard)
                AutoEcole.rendrevisibleVueConnexion(false);
                AutoEcole.creerDetruireVueGenerale(true);
                PanelProfil.actualiserInfosUser();
            }
        }
    }
}