import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChoixRadioDirect {

    JFrame f = new JFrame("choix");
    JRadioButton rbVoir = new JRadioButton("Voir Users");
    JRadioButton rbAjouter = new JRadioButton("Ajouter activity");

    public ChoixRadioDirect() {
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        ButtonGroup group = new ButtonGroup();
        group.add(rbVoir);
        group.add(rbAjouter);

        f.add(rbVoir);
        f.add(rbAjouter);

        rbVoir.addActionListener(e -> JOptionPane.showMessageDialog(f, "Vous avez choisi : Voir Users"));
        rbAjouter.addActionListener(e -> JOptionPane.showMessageDialog(f, "Vous avez choisi : Ajouter User"));

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new ChoixRadioDirect();
    }
}
