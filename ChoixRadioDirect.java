import javax.swing.*;
import java.awt.*;

public class ChoixRadioDirect extends JFrame {

    JRadioButton rbVoir = new JRadioButton("Voir Users");
    JRadioButton rbAjouter = new JRadioButton("Ajouter activity");
    private String clubUtilisateur;

    public ChoixRadioDirect(String clubUtilisateur) {
        super("Choix");
        this.clubUtilisateur = clubUtilisateur;

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        ButtonGroup group = new ButtonGroup();
        group.add(rbVoir);
        group.add(rbAjouter);

        add(rbVoir);
        add(rbAjouter);

        rbVoir.addActionListener(e -> {
            this.setVisible(false);
            new User(clubUtilisateur).setVisible(true); // si tu as une classe User
        });

        rbAjouter.addActionListener(e -> {
            this.setVisible(false);
            new AddAct(clubUtilisateur).setVisible(true);
        });
    }
}
