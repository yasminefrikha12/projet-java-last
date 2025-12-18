import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Inscription extends JFrame {

    JTextField nom = new JTextField(15);
    JTextField prenom = new JTextField(15);
    JTextField email = new JTextField(15);
    JPasswordField password = new JPasswordField(15);
    JPasswordField confirm_password = new JPasswordField(15);
    JComboBox<String> club = new JComboBox<>(new String[]{
            "Choisir un club",
            "Scratch",
            "Robotique",
            "Échec",
            "Peinture",
            "Mathématiques",
            "Design"
    });

    JButton ok = new JButton("OK");
    JButton annuler = new JButton("Annuler");

    private Connection connexion;

    public Inscription() {
        super("Inscription");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        try {
            connexion = DriverManager.getConnection("jdbc:sqlite:club.db");
            System.out.println("Connexion à la base OK !");
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion : " + e1.getMessage());
            e1.printStackTrace();
        }
        JPanel champs = new JPanel(new GridLayout(6, 2, 8, 8));
        champs.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        champs.add(new JLabel("Nom :"));
        champs.add(nom);
        champs.add(new JLabel("Prénom :"));
        champs.add(prenom);
        champs.add(new JLabel("Email :"));
        champs.add(email);
        champs.add(new JLabel("Password :"));
        champs.add(password);
        champs.add(new JLabel("Confirm password :"));
        champs.add(confirm_password);
        champs.add(new JLabel("Club :"));
        champs.add(club);
        JPanel boutons = new JPanel();
        boutons.add(ok);
        boutons.add(annuler);

        add(champs, BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);
        ok.addActionListener(e -> {
            if (connexion == null) {
                JOptionPane.showMessageDialog(this, "Impossible de se connecter à la base de données !");
                return;
            }

            String password1 = String.valueOf(password.getPassword());
            String password2 = String.valueOf(confirm_password.getPassword());

            if (nom.getText().isEmpty() || prenom.getText().isEmpty()
                    || email.getText().isEmpty() || club.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Champs manquants !");
                return;
            } else if (!email.getText().matches("^[\\w.-]+@[\\w.-]+\\.com$")) {
                JOptionPane.showMessageDialog(this, "Email invalide ! Veuillez utiliser xxxx@xxxx.com");
                return;
            } else if (!password1.equals(password2)) {
                JOptionPane.showMessageDialog(this, "Veuillez confirmer correctement le mot de passe.");
                return;
            } else if (password1.length() > 8) {
                JOptionPane.showMessageDialog(this, "Le mot de passe doit contenir au maximum 8 caractères !",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                String sql = "INSERT INTO utilisateurs (nom, prenom, email, password, club) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement pst = connexion.prepareStatement(sql)) {
                    pst.setString(1, nom.getText());
                    pst.setString(2, prenom.getText());
                    pst.setString(3, email.getText());
                    pst.setString(4, password1);
                    pst.setString(5, (String) club.getSelectedItem());
                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Inscription réussie !");
                    dispose();
                    new Calendrier((String) club.getSelectedItem()).setVisible(true);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        annuler.addActionListener(e -> dispose());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Inscription().setVisible(true));
    }
}
