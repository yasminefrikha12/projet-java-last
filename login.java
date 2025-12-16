import javax.swing.*;
import java.awt.*;

public class login {
    JFrame f = new JFrame("Login");
    JLabel l1 = new JLabel("Nom d'utilisateur :");
    JLabel l2 = new JLabel("Mot de passe :");
    JTextField txt1 = new JTextField(15);
    JPasswordField txt2 = new JPasswordField(15);
    JButton bOk = new JButton("OK");
    JButton bAnnuler = new JButton("Annuler");

    public login() {
        f.setSize(350, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());
        JPanel panelChamps = new JPanel(new GridLayout(2, 2, 5, 2)); 
        panelChamps.add(l1);
        panelChamps.add(txt1);
        panelChamps.add(l2);
        panelChamps.add(txt2);
        panelChamps.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panelBoutons.add(bOk);
        panelBoutons.add(bAnnuler);

        f.add(panelChamps, BorderLayout.CENTER);
        f.add(panelBoutons, BorderLayout.SOUTH);
        bOk.addActionListener(e -> {
            String username = txt1.getText();
            String password = new String(txt2.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.WARNING_MESSAGE);
            } 
            else 
            {
                f.dispose();
                new ChoixRadioDirect();
            }

        });
        bAnnuler.addActionListener(e -> f.dispose());
        f.setVisible(true);
    }

    public static void main(String[] args) {
        new login();
    }
}
