import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {

    private Connection connexion;

    public Login() {
        super("Login");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField txt1 = new JTextField(15);
        JPasswordField txt2 = new JPasswordField(15);
        JButton bOk = new JButton("OK");
        JButton bAnnuler = new JButton("Annuler");

        JPanel panelChamps = new JPanel(new GridLayout(2, 2, 5, 2));
        panelChamps.add(new JLabel("Saisir votre mail :"));
        panelChamps.add(txt1);
        panelChamps.add(new JLabel("Mot de passe :"));
        panelChamps.add(txt2);

        JPanel panelBoutons = new JPanel();
        panelBoutons.add(bOk);
        panelBoutons.add(bAnnuler);

        add(panelChamps, BorderLayout.CENTER);
        add(panelBoutons, BorderLayout.SOUTH);

        try {
            connexion = DriverManager.getConnection("jdbc:sqlite:club.db");
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion : " + e1.getMessage());
            e1.printStackTrace();
            return;
        }

        bOk.addActionListener(e -> seConnecter(txt1.getText(), new String(txt2.getPassword())));
        bAnnuler.addActionListener(e -> dispose());
    }

    private void seConnecter(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT * FROM utilisateurs WHERE email=? AND password=?";
        try (PreparedStatement pst = connexion.prepareStatement(sql)) {
            pst.setString(1, email);
            pst.setString(2, password);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String clubUtilisateur = rs.getString("club");
                    JOptionPane.showMessageDialog(this, "Connexion réussie ! Club : " + clubUtilisateur);
                    dispose();
                    new ChoixRadioDirect(clubUtilisateur).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect !", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
