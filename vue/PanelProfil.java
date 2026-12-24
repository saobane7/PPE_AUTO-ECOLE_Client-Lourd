package vue;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import controleur.AutoEcole;
import controleur.Controleur;
import controleur.User;

public class PanelProfil extends PanelPrincipal implements ActionListener {

    private static User unUser;
    private static JTextArea txtInfos = new JTextArea();

    private JButton btModifier = new JButton("Modifier");
    private JButton btAnnuler = new JButton("Annuler");
    private JButton btValider = new JButton("Valider");

    private JPanel panelForm = new JPanel();

    private JTextField txtNom = new JTextField();
    private JTextField txtPrenom = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtTelephone = new JTextField();
    private JPasswordField txtMdp = new JPasswordField();

    public PanelProfil(String titre) {
        super(titre);

        this.txtInfos.setBounds(60, 100, 250, 220);
        this.txtInfos.setBackground(Color.gray);
        this.add(this.txtInfos);

        actualiserInfosUser();

        this.btModifier.setBounds(140, 340, 100, 30);
        this.add(this.btModifier);

        this.panelForm.setBounds(420, 100, 280, 220);
        this.panelForm.setBackground(Color.gray);
        this.panelForm.setLayout(new GridLayout(6, 2, 10, 10));

        this.panelForm.add(new JLabel("Nom : "));
        this.panelForm.add(this.txtNom);
        this.panelForm.add(new JLabel("Prénom : "));
        this.panelForm.add(this.txtPrenom);
        this.panelForm.add(new JLabel("Email : "));
        this.panelForm.add(this.txtEmail);
        this.panelForm.add(new JLabel("Téléphone : "));
        this.panelForm.add(this.txtTelephone);
        this.panelForm.add(new JLabel("Mot de passe : "));
        this.panelForm.add(this.txtMdp);
        this.panelForm.add(this.btAnnuler);
        this.panelForm.add(this.btValider);

        this.add(this.panelForm);
        this.panelForm.setVisible(false);

        this.btAnnuler.addActionListener(this);
        this.btModifier.addActionListener(this);
        this.btValider.addActionListener(this);
    }

    public static void actualiserInfosUser() {
        unUser = AutoEcole.getUserConnecte();
        if (unUser != null) {
            txtInfos.setText("\n--------- Infos du profil -----------\n"
                    + "\n\n Nom : " + unUser.getNom()
                    + "\n\n Prénom : " + unUser.getPrenom()
                    + "\n\n Email : " + unUser.getEmail()
                    + "\n\n Téléphone : " + (unUser.getTelephone() == null ? "" : unUser.getTelephone())
                    + "\n\n Rôle : " + unUser.getDroits()
                    + "\n\n_____________________________");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btModifier) {
            this.panelForm.setVisible(true);
            if (unUser != null) {
                this.txtNom.setText(unUser.getNom());
                this.txtPrenom.setText(unUser.getPrenom());
                this.txtEmail.setText(unUser.getEmail());
                this.txtTelephone.setText(unUser.getTelephone() == null ? "" : unUser.getTelephone());
                this.txtMdp.setText(unUser.getMdp());
            }
        } else if (e.getSource() == this.btAnnuler) {
            viderChamps();
        } else if (e.getSource() == this.btValider) {
            updateUser();
        }
    }

    public void viderChamps() {
        this.txtNom.setText("");
        this.txtPrenom.setText("");
        this.txtEmail.setText("");
        this.txtTelephone.setText("");
        this.txtMdp.setText("");
    }

    public void updateUser() {
        unUser.setNom(this.txtNom.getText());
        unUser.setPrenom(this.txtPrenom.getText());
        unUser.setEmail(this.txtEmail.getText());
        unUser.setTelephone(this.txtTelephone.getText());
        unUser.setMdp(new String(this.txtMdp.getPassword()));

        Controleur.updateUser(unUser);
        AutoEcole.setUserConnecte(unUser);

        JOptionPane.showMessageDialog(this, "Profil modifié.");
        this.panelForm.setVisible(false);
        actualiserInfosUser();
    }
}